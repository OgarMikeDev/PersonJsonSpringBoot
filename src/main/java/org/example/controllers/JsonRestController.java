package org.example.controllers;

import org.example.services.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    //TODO http://localhost:8080/get_person_list
    @GetMapping("/get_person_list")
    public String getPersonList() {
        return personService.getPersonList().toString();
    }

    /*
    TODO
     Задание:
     Создать метод удаления человека по его name.
     Подсказка
     (использовать Delete в Mapping и RequestParams в параметрах).
     */
    @DeleteMapping("/delete/{name}")
    public ResponseEntity.BodyBuilder deletePerson(@RequestParam Map<String, String> map) {
        try {
            personService.deletePerson(map);
            return ResponseEntity.status(HttpStatus.OK);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST);
        }
    }
}
