package JavaRivision.String;

public class StringDemo {
    public static void main(String[] args) {
        // there is two-way of creating the string in java.
        String name = "Ikram";
        String name1 = new String("Ikram");
        String name2 = "Python";
        String name3 = new String("Python");
//        System.out.println(name.hashCode());
        System.out.println(name.equals(name1)+" "+name.hashCode());// true
        System.out.println(name1.equals(name2)+" "+name1.hashCode());// false
        System.out.println(name2.equals(name3)+" "+name2.hashCode()+" : "+ name3.hashCode());//true


    }
}
