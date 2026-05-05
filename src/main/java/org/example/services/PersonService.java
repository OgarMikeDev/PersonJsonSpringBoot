package org.example.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Person;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class PersonService {
    private static List<Person> personList = new ArrayList<>();

    public void addInListPerson(Map<String, String> mapPerson) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();

        String personJsonToString = objectMapper.writeValueAsString(mapPerson);

        Person personForAdding = objectMapper.readValue(personJsonToString, Person.class);
        personList.add(personForAdding);
        System.out.println("Добавленный в список человек: " + personForAdding);
    }
}
