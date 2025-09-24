package com.yvan.gestiondestock.controller.api;

import com.yvan.gestiondestock.dto.UtilisateurDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;


import static com.yvan.gestiondestock.utils.Constants.UTILISATEUR_ENDPOINT;

@Tag(name = "Utilisateur", description = "API de gestion des utilisateurs")
@RequestMapping(UTILISATEUR_ENDPOINT)
public interface UtilisateurApi {

    @PostMapping("/create")
    UtilisateurDto save(@RequestBody UtilisateurDto dto);

//    @PostMapping("/update/password")
//    UtilisateurDto changerMotDePasse(@RequestBody ChangerMotDePasseUtilisateurDto dto);

    @GetMapping("/{idUtilisateur}")
    UtilisateurDto findById(@PathVariable("idUtilisateur") Integer id);

    @GetMapping("/find/{email}")
    UtilisateurDto findByEmail(@PathVariable("email") String email);

    @GetMapping("/all")
    List<UtilisateurDto> findAll();

    @DeleteMapping("/delete/{idUtilisateur}")
    void delete(@PathVariable("idUtilisateur") Integer id);
}
