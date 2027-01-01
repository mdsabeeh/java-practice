public class RDX_14_string_methods{
    public static void main(String[] args) {
        
        String name = "Vision";
        System.out.println(name);

        // All string methods.

        //1. name.length() it returns string length.
        System.out.println(name.length());

        //2. name.toLowerCase()  Returns a new string which has all the lowecase character from the string name.
        System.out.println(name.toLowerCase());

        //3. name.toUpperCase()  Returns a new string which has all the uppercase character from the string name.
        System.out.println(name.toUpperCase());

        //4. name.trim()   Return a new string after removing all the leading and traling spaced from the original string.

        String nontrimstring = "          vision       "; 
        System.out.println(nontrimstring.trim());

        //5. name.substring(int start)    Returns a substring from start to the end substring (3) return "ion".
        // Note: that index start from zero.
        System.out.println(name.substring(3));

        //6. name.substring(int start, int end)    If (1,4) it returns "isi".
        System.out.println(name.substring(1,4));

        //7. name.replace('i','s')  It replace all i into s.
        System.out.println(name.replace('i','s'));

        //8. name.startWith("vi")  If our string start with "vi" it returns true other wise it returns false.
        System.out.println(name.startsWith("Vi"));

        //9. name.endsWith("vi")   If out string end with "vi" it returns true other wise it returns false.
        System.out.println(name.endsWith("Vi"));

        //10. name.charAt(2)       It returns value of given index.
        System.out.println(name.charAt(2));

        //11. name.indexOf("i")      It retuns first substring index.
        System.out.println(name.indexOf("i"));

        //12. name.indexOf("o",3)     It start searching after index 3.
        System.out.println(name.indexOf("o",3));

        //13. name.lastIndexOf("i")   It start searching from last index.
        System.out.println(name.lastIndexOf("ion"));

        //14. name.lastIndexOf("i",3)   It start searching from last index before 3.
        System.out.println(name.lastIndexOf("i",3));

        //15. name.equals("Vision")   It compares the string with the given string.
        System.out.println(name.equals("Vision"));

        //16. name.equalsIgnoreCase("vision")   It compares the string with the given string ignoring case.
        System.out.println(name.equalsIgnoreCase("vision"));

    }
}