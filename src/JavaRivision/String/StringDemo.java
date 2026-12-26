package JavaRivision.String;

public class StringDemo {
    public static void main(String[] args) {
        // there is two-way of creating the string in java.
        String name = "Ikram"; // SCP memory
//        name.concat(" Ali");
       String name2 = name.concat("Ali");// here new object created successfully. it means name obj will be replaced with name2 and name go to garbage collection. // heap and SCP Both
        System.out.println("name : "+name);
        System.out.println("name2 : "+name2);




    }
}
