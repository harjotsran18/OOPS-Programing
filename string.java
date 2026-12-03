public class string {
    public static void main(String[] args) {

        String s1 = " Java Programming ";
        String s2 = "java programming";
        String s3 = "";

        System.out.println("length(): " + s1.length());
        System.out.println("charAt(): " + s1.charAt(2));
        System.out.println("toUpperCase(): " + s1.toUpperCase());
        System.out.println("toLowerCase(): " + s1.toLowerCase());
        System.out.println("substring(): " + s1.substring(6, 17));
        System.out.println("concat(): " + s1.concat(" Language"));
        System.out.println("equals(): " + s1.equals(s2));
        System.out.println("equalsIgnoreCase(): " + s1.trim().equalsIgnoreCase(s2));
        System.out.println("compareTo(): " + s1.trim().compareTo(s2));
        System.out.println("contains(): " + s1.contains("Program"));
        System.out.println("startsWith(): " + s1.trim().startsWith("Java"));
        System.out.println("endsWith(): " + s1.trim().endsWith("ming"));
        System.out.println("indexOf(): " + s1.indexOf("a"));
        System.out.println("lastIndexOf(): " + s1.lastIndexOf("a"));
        System.out.println("replace(): " + s1.replace("Java", "Python"));
        System.out.println("trim(): " + s1.trim());
        System.out.println("isEmpty(): " + s3.isEmpty());
        System.out.println("isBlank(): " + "   ".isBlank());
        System.out.println("repeat(): " + "Hi ".repeat(3));

        String[] words = s1.trim().split(" ");
        System.out.println("split():");
        for (String word : words) {
            System.out.println(word);
        }

        char[] ch = s1.trim().toCharArray();
        System.out.print("toCharArray(): ");
        for (char c : ch) {
            System.out.print(c + " ");
        }
        System.out.println();

        String s4 = new String("Java");
        String s5 = s4.intern();
        System.out.println("intern(): " + s5);

        System.out.println("join(): " + String.join("-", "Java", "Python", "C++"));
        System.out.println("valueOf(): " + String.valueOf(12345));
    }
}