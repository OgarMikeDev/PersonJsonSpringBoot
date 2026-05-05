package org.example;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {
    public static void main(String[] args) throws Exception {
        SpringApplication.run(Main.class, args);
//        //TODO Преобразование человека из формата json в текстовый
//        String personJsonToString = Files.readString(
//                Paths.get("src/main/resources/person.json")
//        );
//
//        //TODO Для преобразования человека(json) как текст в объект Java
//        ObjectMapper objectMapper = new ObjectMapper();
//
//        //TODO Получение объекта person.java
//        Person person = objectMapper.readValue(personJsonToString, Person.class);
//        System.out.println(person);
    }
}
