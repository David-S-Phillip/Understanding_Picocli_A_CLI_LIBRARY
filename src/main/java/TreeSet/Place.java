package TreeSet;

import java.util.Collections;

// custom class must implement Comparable<Place> so TreeSet knows how to sort it
public class Place implements Comparable<Place>{
    private final String name;
    private final String province;

    public Place(String name, String province){
        this.name = name;
        this.province = province;
    }

    @Override
    public int compareTo(Place other){
        // sort alphabeticall by town name first
        int nameResult = this.name.compareTo(other.name);
        if (nameResult != 0){
            return nameResult;
        }
        // Tie-breaker: if names match, compare province so we dont drop valid towns
        return this.province.compareTo(other.province);
    }

    @Override
    public String toString(){
        return name + " (" + province + ") ";
    }

    public String getName(){
        return this.name;
    }

    public String getProvince(){
        return this.province;
    }



}
