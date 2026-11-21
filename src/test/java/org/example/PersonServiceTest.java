package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PersonServiceTest {
    @Test
    void sortedPersonsTestHappyPath(){
        PersonService personService = new PersonService();
        List<Person> persons=new ArrayList<>();
        List<Person> result=new ArrayList<>();
        Person person1 = new Person("Andrei","Cornel", LocalDate.of(2002,1,1));
        Person person2 = new Person("Cristian","Andrei", LocalDate.of(2007,4,25));
        Person person3 = new Person("Bogdan","Mutu", LocalDate.of(2007,4,25));

        persons.add(person1);
        persons.add(person2);
        persons.add(person3);
        persons=personService.sortedPersons(persons);

        result.add(person2);
        result.add(person1);
        result.add(person3);

        assertEquals(result,persons);
    }

    @Test
    void PersonsHaveSameNameTest(){
        PersonService personService = new PersonService();
        List<Person> persons=new ArrayList<>();
        List<Person> result=new ArrayList<>();
        Person person1 = new Person("Andrei","Cornel", LocalDate.of(2002,1,1));
        Person person2 = new Person("Andrei","Cornel", LocalDate.of(2007,4,25));
        Person person3 = new Person("Bogdan","Mutu", LocalDate.of(2003,9,22));
        persons.add(person1);
        persons.add(person2);
        persons.add(person3);
        persons=personService.sortedPersons(persons);
        result.add(person1);
        result.add(person2);
        result.add(person3);
        assertEquals(result,persons);
    }

    @Test
    void filterByMonthTest(){
        PersonService personService = new PersonService();
        List<Person> persons=new ArrayList<>();
        List<Person> result=new ArrayList<>();
        Person person1 = new Person("Andrei","Cornel", LocalDate.of(2002,1,1));
        Person person2 = new Person("Andrei","Cornel", LocalDate.of(2007,4,25));
        Person person3 = new Person("Bogdan","Mutu", LocalDate.of(2003,4,22));
        persons.add(person1);
        persons.add(person2);
        persons.add(person3);

        persons=personService.fillterByMonth(persons,4);
        result.add(person2);
        result.add(person3);
        assertEquals(result,persons);
    }

}