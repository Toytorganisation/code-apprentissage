package com.yvan.gestiondestock.controller.api;

import com.yvan.gestiondestock.dto.ClientDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.yvan.gestiondestock.utils.Constants.APP_ROOT;

@Tag(name = "Clients", description = "API de gestion des Clients")
@RequestMapping(APP_ROOT + "/clients")
public interface ClientApi {

    @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Enregistrer un client", description = "Cette méthode permet d'enregistrer ou modifier un client")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "L'objet client créé / modifié"),
            @ApiResponse(responseCode = "400", description = "L'objet client n'est pas valide")
    })
    ClientDto save(@RequestBody ClientDto dto);


    @GetMapping(value = "/{idClient}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Rechercher un client par ID", description = "Cette méthode permet de chercher un client par son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Le client a été trouvé dans la BDD"),
            @ApiResponse(responseCode = "404", description = "Aucun client n'existe dans la BDD avec l'ID fourni")
    })
    ClientDto findById(@PathVariable("idClient") Integer id);


    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Renvoie la liste des clients", description = "Cette méthode permet de chercher et renvoyer la liste des clients existants")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "La liste des clients / Une liste vide")
    })
    List<ClientDto> findAll();


    @DeleteMapping(value = "/delete/{idClient}")
    @Operation(summary = "Supprimer un client", description = "Cette methode permet de supprimer un client par ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Le client a ete supprime")
    })
    void delete(@PathVariable("idClient") Integer id);

}
