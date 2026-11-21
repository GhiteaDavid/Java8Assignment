package org.example;


import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileOperations {

    public List<Person> readFile(String path){

        try (BufferedReader reader= new BufferedReader(new FileReader(path))) {
            List<Person> persons = new ArrayList<>();
            String line;
            reader.readLine();
            line = reader.readLine();
            while (line != null) {
                String[] parts = line.split(",");
                String firstName = parts[0];
                String lastName = parts[1];
                LocalDate dateOfBirth= LocalDate.parse(parts[2]);
                persons.add(new Person(firstName, lastName, dateOfBirth));
                line = reader.readLine();
            }
            return persons;
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
    public void writeFile(List<Person> persons,String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write("FirstName,LastName,DateOfBirth");
            writer.newLine();
            for (Person person : persons) {
                writer.write(person.getFirstName() + "," + person.getLastName() + "," + person.getDateOfBirth());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
