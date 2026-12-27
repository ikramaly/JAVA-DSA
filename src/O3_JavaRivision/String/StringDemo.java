package O3_JavaRivision.String;

public class StringDemo {
    public static void main(String[] args) {
        // there is two-way of creating the string in java.
        StringBuffer sb = new StringBuffer("Ikram");
        System.out.println(sb);
        sb.append("Ali");
        System.out.println(sb);
        System.out.println(sb.reverse());
        System.out.println(sb.replace(0,1,"E"));

        StringBuilder stringBuilder = new StringBuilder("java");
        System.out.println(stringBuilder);
        stringBuilder.append(" Programming");
        System.out.println(stringBuilder);
        System.out.println(stringBuilder.delete(0,5));
        System.out.println(stringBuilder.replace(0,stringBuilder.length(),"Python"));







    }
}
