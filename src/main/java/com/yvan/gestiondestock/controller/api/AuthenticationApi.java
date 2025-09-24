package com.yvan.gestiondestock.controller.api;

import com.yvan.gestiondestock.dto.auth.AuthenticationRequest;
import com.yvan.gestiondestock.dto.auth.AuthenticationResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import static com.yvan.gestiondestock.utils.Constants.AUTHENTICATION_ENDPOINT;


@Tag(name = "Authentication", description = "API de gestion des Authentifiers")
@RequestMapping(AUTHENTICATION_ENDPOINT)
public interface AuthenticationApi {

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request);
}
