package ma.rest.spring.controllers;

import ma.rest.spring.entities.Compte;
import ma.rest.spring.repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/banque")
public class CompteController {

    /**
     * REST controller for bank accounts (Compte) providing basic CRUD endpoints.
     * Endpoints produce/consume JSON and XML where applicable.
     * Base path: /banque
     */

    @Autowired
    private CompteRepository compteRepository;

    /**
     * Retrieve all comptes.
     *
     * @return list of all comptes (JSON or XML)
     */
    @GetMapping(value = "/comptes", produces = { "application/json", "application/xml" })
    public List<Compte> getAllComptes() {
        return compteRepository.findAll();
    }

    /**
     * Retrieve a single compte by its id.
     *
     * @param id the compte identifier
     * @return 200 OK with the compte, or 404 Not Found
     */
    @GetMapping(value = "/comptes/{id}", produces = { "application/json", "application/xml" })
    public ResponseEntity<Compte> getCompteById(@PathVariable Long id) {
        return compteRepository.findById(id)
                .map(compte -> ResponseEntity.ok().body(compte))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Create a new compte.
     *
     * @param compte the compte payload (JSON or XML)
     * @return the saved compte with generated id
     */
    @PostMapping(value = "/comptes", consumes = { "application/json", "application/xml" }, produces = {
            "application/json", "application/xml" })
    public Compte createCompte(@RequestBody Compte compte) {
        return compteRepository.save(compte);
    }

    /**
     * Update an existing compte.
     *
     * @param id            the id of the compte to update
     * @param compteDetails the compte payload with updated fields
     * @return 200 OK with updated compte or 404 Not Found
     */
    @PutMapping(value = "/comptes/{id}", consumes = { "application/json", "application/xml" }, produces = {
            "application/json", "application/xml" })
    public ResponseEntity<Compte> updateCompte(@PathVariable Long id, @RequestBody Compte compteDetails) {
        return compteRepository.findById(id)
                .map(compte -> {
                    compte.setSolde(compteDetails.getSolde());
                    compte.setDateCreation(compteDetails.getDateCreation());
                    compte.setType(compteDetails.getType());
                    Compte updatedCompte = compteRepository.save(compte);
                    return ResponseEntity.ok().body(updatedCompte);
                }).orElse(ResponseEntity.notFound().build());
    }

    /**
     * Delete a compte by id.
     *
     * @param id the id of the compte to delete
     * @return 200 OK on success or 404 Not Found
     */
    @DeleteMapping("/comptes/{id}")
    public ResponseEntity<Void> deleteCompte(@PathVariable Long id) {
        return compteRepository.findById(id)
                .map(compte -> {
                    compteRepository.delete(compte);
                    return ResponseEntity.ok().<Void>build();
                }).orElse(ResponseEntity.notFound().build());
    }
}