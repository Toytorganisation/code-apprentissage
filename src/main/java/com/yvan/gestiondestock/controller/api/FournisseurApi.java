package com.yvan.gestiondestock.controller.api;

import com.yvan.gestiondestock.dto.FournisseurDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.yvan.gestiondestock.utils.Constants.ENTREPRISE_ENDPOINT;
import static com.yvan.gestiondestock.utils.Constants.FOURNISSEUR_ENDPOINT;

@Tag(name = "Fournisseur", description = "API de gestion des fournisseurs")
@RequestMapping(FOURNISSEUR_ENDPOINT)
public interface FournisseurApi {

    @PostMapping("/create")
    FournisseurDto save(@RequestBody FournisseurDto dto);

    @GetMapping("/{idFournisseur}")
    FournisseurDto findById(@PathVariable("idFournisseur") Integer id);

    @GetMapping("/all")
    List<FournisseurDto> findAll();

    @DeleteMapping("/delete/{idFournisseur}")
    void delete(@PathVariable("idFournisseur") Integer id);

}
