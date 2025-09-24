package com.yvan.gestiondestock.controller.api;

import com.yvan.gestiondestock.dto.EntrepriseDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.yvan.gestiondestock.utils.Constants.ENTREPRISE_ENDPOINT;

@Tag(name = "Entreprise", description = "API de gestion des entreprises")
@RequestMapping(ENTREPRISE_ENDPOINT)
public interface EntrepriseApi {

    @PostMapping("/create")
    EntrepriseDto save(@RequestBody EntrepriseDto dto);

    @GetMapping("/{idEntreprise}")
    EntrepriseDto findById(@PathVariable("idEntreprise") Integer id);

    @GetMapping("/all")
    List<EntrepriseDto> findAll();

    @DeleteMapping("/delete/{idEntreprise}")
    void delete(@PathVariable("idEntreprise") Integer id);
}
