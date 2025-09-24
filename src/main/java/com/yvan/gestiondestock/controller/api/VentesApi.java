package com.yvan.gestiondestock.controller.api;

import com.yvan.gestiondestock.dto.VentesDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;


import static com.yvan.gestiondestock.utils.Constants.VENTES_ENDPOINT;

@Tag(name = "Ventes", description = "API de gestion des ventes")
@RequestMapping(VENTES_ENDPOINT)
public interface VentesApi {

    @PostMapping("/create")
    VentesDto save(@RequestBody VentesDto dto);

    @GetMapping("/{idVente}")
    VentesDto findById(@PathVariable("idVente") Integer id);

    @GetMapping("/{codeVente}")
    VentesDto findByCode(@PathVariable("codeVente") String code);

    @GetMapping("/all")
    List<VentesDto> findAll();

    @DeleteMapping("/delete/{idVente}")
    void delete(@PathVariable("idVente") Integer id);
}
