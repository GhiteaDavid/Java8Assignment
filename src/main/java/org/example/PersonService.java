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
}
