package com.mbemnova.demo.controller;

import com.mbemnova.demo.entity.Etudiant;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class EtudiantController {

    @GetMapping("/etudiants")
    public List<Etudiant> getEtudiant(){
        return List.of(
                new Etudiant(1L, "miguel", "informatique"),
                new Etudiant(2L, "donovan", "IIA"),
                new Etudiant(3L, "wilfried", "infografie")
        );
    }

}
