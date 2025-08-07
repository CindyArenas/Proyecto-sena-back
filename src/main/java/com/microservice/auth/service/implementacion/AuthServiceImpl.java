package com.microservice.auth.service.implementacion;

import com.microservice.auth.dto.AuthResponse;
import com.microservice.auth.dto.LoginRequest;
import com.microservice.auth.dto.RegisterRequest;
import com.microservice.auth.jpa.entity.*;
import com.microservice.auth.jpa.repository.IPermissionRepository;
import com.microservice.auth.jpa.repository.IRoleRepository;
import com.microservice.auth.jpa.repository.IUserRepository;
import com.microservice.auth.service.IAuthService;
import com.microservice.auth.util.Constantes;
import com.microservice.auth.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

    private final JwtUtil jwtUtil;
    private final IUserRepository iUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final IRoleRepository iRoleRepository;
    private final IPermissionRepository iPermissionRepository;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        String token = jwtUtil.getToken(
                iUserRepository.findByEmail(loginRequest.getEmail())
                        .orElseThrow(() -> new UsernameNotFoundException(Constantes.USUARIO_NO_ENCONTRADO))
        );

        return AuthResponse.builder()
                .email(loginRequest.getEmail())
                .status(Boolean.TRUE)
                .token(token)
                .message(Constantes.TOKEN_CREADO)
                .build();
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest registerRequest) {
        // Obtener permiso READ
        PermissionEntity readPermission = iPermissionRepository.findByName(Constantes.PERMISO_READ)
                .orElseGet(() -> iPermissionRepository.save(
                        new PermissionEntity(null, Constantes.PERMISO_READ)
                ));

        // Obtener rol según el nombre recibido (ej: "estudiante", "profesor", "padre")
        RoleEnum roleEnum = RoleEnum.valueOf(registerRequest.getRol().toUpperCase());

        RoleEntity userRole = iRoleRepository.findByRoleEnum(roleEnum)
                .orElseGet(() -> {
                    RoleEntity newRole = RoleEntity.builder()
                            .roleEnum(roleEnum)
                            .permissionList(new HashSet<>(Set.of(readPermission)))
                            .build();
                    return iRoleRepository.save(newRole);
                });

        UserEntity userEntity = UserEntity.builder()
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .fistName(registerRequest.getNombres())
                .lastName(registerRequest.getApellidos())
                .numDocument(registerRequest.getNumeroDocumento())
                .email(registerRequest.getEmail())
                .phone(registerRequest.getTelefono())
                .isEnable(Boolean.TRUE)
                .accountNoExpired(Boolean.TRUE)
                .credentialNoExpired(Boolean.TRUE)
                .accountNoLocked(Boolean.TRUE)
                .roles(Set.of(userRole))
                .build();

        iUserRepository.save(userEntity);

        return AuthResponse.builder()
                .email(registerRequest.getEmail())
                .token(jwtUtil.getToken(userEntity))
                .message(Constantes.USUARIO_CREADO)
                .status(Boolean.TRUE)
                .build();
    }
}
