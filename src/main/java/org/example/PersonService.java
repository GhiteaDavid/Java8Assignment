package org.example;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class PersonService {
    public List<Person> sortedPersons(List<Person> persons) {
        return persons.stream()
                .sorted(new LastNameComparator()
                        .thenComparing(new FirstNameComparator())
                        .thenComparing(new DateOfBirthComparator()))
                .collect(Collectors.toList());
    }
    public List<Person> fillterByMonth(List<Person> persons,int targetMonth) {
        return
                persons.stream()
                        .filter(person -> person.getDateOfBirth().getMonthValue()==targetMonth)
                        .collect(Collectors.toList());
    }
}
