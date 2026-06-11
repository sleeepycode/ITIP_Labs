package com.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        Person person = new Person("Иван", 30);
        String json = mapper.writeValueAsString(person);
        log.info("Сериализация объекта в JSON: {}", json);
        Person restored = mapper.readValue(json, Person.class);
        log.info("Десериализация JSON обратно в объект: {}", restored);
    }
}
