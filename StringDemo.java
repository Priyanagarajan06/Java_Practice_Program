public class StringDemo {
    public static void main(StringDemo[] args) {
        java.lang.String str1 ="KonguNadu is a goood engineering college";
        System.out.println(str1.substring(5));
        System.out.println(str1.substring(5,11));
        System.out.println(str1.startsWith("kon"));
        System.out.println(str1.endsWith("ege"));
        System.out.println(str1.replace("college","Institution"));
    }
}
