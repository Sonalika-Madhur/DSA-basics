package String;

public class basic {
    public static void main(String[] args) {

        // String name1 = "Love";
        // String name2 = "Love";
        // String name3 = new String("Love");

        // // Reference comparison
        // if (name1 == name2) {
        // System.out.println("name1 == name2 : Same reference");
        // } else {
        // System.out.println("name1 == name2 : Different reference");
        // }

        // if (name1 == name3) {
        // System.out.println("name1 == name3 : Same reference");
        // } else {
        // System.out.println("name1 == name3 : Different reference");
        // }

        // // Value comparison
        // if (name1.equals(name3)) {
        // System.out.println("name1 equals name3 : Same content");
        // } else {
        // System.out.println("name1 equals name3 : Different content");
        // }
        // String str = " Babbar ";

        // System.out.println(str.length());
        // System.out.println(str.charAt(1));
        // System.out.println(str.substring(3, 6));
        // System.out.println(str.contains(str));
        // System.out.println(name1.equalsIgnoreCase(name3));
        // System.out.println(str.toUpperCase());
        // System.out.println(str.toLowerCase());
        // System.out.println(str.trim());
        // System.out.println("Delhi");
        // System.out.println(str.split(name1));
        // System.out.println(name1 + " " + name2);
        // System.out.println(str.startsWith(str));
        // name1 = name1.replace("o", "a");
        // System.out.println(name1);
        String name4 = "Sonalika";
        char[] ch = name4.toCharArray();
        for (char c : ch) {
            System.out.print(c + " ");
        }
        System.out.println();
        String name5 = "   ";
        System.out.println(name5.isEmpty());
        System.out.println(name5.isBlank());

    }
}
