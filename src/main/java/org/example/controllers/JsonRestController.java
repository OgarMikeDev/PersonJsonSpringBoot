package org.example.controllers;

import org.example.services.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class JsonRestController {
    private final PersonService personService;

    public JsonRestController(PersonService personService) {
        this.personService = personService;
    }

    //TODO http://localhost:8080/save_person
    @PostMapping("/save_person")
    public ResponseEntity.BodyBuilder savePerson(@RequestBody Map<String, String> mapPerson) {
        try {
            personService.addInListPerson(mapPerson);
            return ResponseEntity.status(HttpStatus.OK);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST);
        }
    }
}
