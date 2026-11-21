package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileOperationsTest {

    @Test
    void readFileTest() {
        FileOperations fileOperations = new FileOperations();
        List<Person> persons = new ArrayList<>();
        List<Person> result=new ArrayList<>();
        Person person1 = new Person("Ion","Popescu", LocalDate.of(2000,5,17));
        Person person2 = new Person("Ana","Albu", LocalDate.of(1999,1,10));
        Person person3 = new Person("Maria","Zaharia", LocalDate.of(2001,3,2));
        Person person4 = new Person("Dan","Albu", LocalDate.of(1998,7,21));
        persons.add(person1);
        persons.add(person2);
        persons.add(person3);
        persons.add(person4);

        result=fileOperations.readFile("src/main/resources/Input");
        assertEquals(result,persons);
    }
    @Test
    void writeFileTest(){
        FileOperations fileOperations = new FileOperations();
        List<Person> persons = new ArrayList<>();
        List<Person> result=new ArrayList<>();
        Person person1 = new Person("Ion","Popescu", LocalDate.of(2000,5,17));
        Person person2 = new Person("Ana","Albu", LocalDate.of(1999,1,10));
        Person person3 = new Person("Maria","Zaharia", LocalDate.of(2001,3,2));
        Person person4 = new Person("Dan","Albu", LocalDate.of(1998,7,21));
        persons.add(person1);
        persons.add(person2);
        persons.add(person3);
        persons.add(person4);

        fileOperations.writeFile(persons,"src/test/OutPutFileTest");
        result=fileOperations.readFile("src/test/OutPutFileTest");
        assertEquals(result,persons);

    }

}