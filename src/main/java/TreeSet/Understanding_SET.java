package TreeSet;

import java.util.Collection;
import java.util.Set;
import java.util.TreeSet;

import  java.util.stream.Collectors;
import static java.util.stream.Collectors.toSet;

public class Understanding_SET {
    public static void main(String[] args) {
        Set<Place> places = new TreeSet<>();

        // Adding out of alphabetical order
        places.add(new Place("Oudtshoorn", "Western Cape"));
        places.add(new Place("George", "Western Cape"));
        places.add(new Place("Bloemfontein", "Free State"));

        // Exact duplicate -> compareTo returns 0 -> TreeSet ignores it
        places.add(new Place("George", "Western Cape"));

        // Same town name, DIFFERENT province -> tie-breaker returns non-zero -> kept
        places.add(new Place("Heidelberg", "Western Cape"));
        places.add(new Place("Heidelberg", "Gauteng"));

        System.out.println("Total stored: " + places.size());
        for (Place p : places) {
            System.out.println(" - " + p);
        }


        System.out.println(uniqueProvinces(places));

        System.out.println("Places in the Western Cape: " + placesIn(places, "Western Cape"));
    }

    private static Collection<String> uniqueProvinces(Set<Place> setOfPlaces) {
        return setOfPlaces.stream()
                .map(place -> place.getProvince())
                .collect(Collectors.toSet());
    }

    private static Collection<Place> placesIn(Set<Place> setOfPlaces, String aProvince){
        return setOfPlaces.stream()
                .filter(place -> place.getProvince().equals(aProvince))
                .collect(Collectors.toSet());
    }
}
