package pl.edu.atar.clinic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static pl.edu.atar.clinic.Sex.*;

public class Dataset {

    public Dataset() {
    }

    public List<Patient> getPatients() {

        return new ArrayList<Patient>(Arrays.asList(
                new Patient(1L, "Anna", "Kowalewska", FEMALE, 39.5),
                new Patient(2L, "Jacek", "Nowak", MALE, 37.0),
                new Patient(3L, "Ewa", "Wiśniowa", FEMALE, 37.4),
                new Patient(4L, "Karol", "Gruszka", MALE, 36.9),
                new Patient(5L, "Ewelina", "Jabłoń", FEMALE, 36.6)
        ));
    }
}