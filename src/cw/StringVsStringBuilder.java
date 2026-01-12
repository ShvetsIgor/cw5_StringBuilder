package cw;

import java.util.Arrays;

public class StringVsStringBuilder {
    public static final int COUNT = 1_000;
    public static final String WORD = "Java";

    public static void main(String[] args) {
        String res = "";
        long start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) {
            res += WORD;
        }
        System.out.println("String time: " + (System.nanoTime() - start) / 1000);

        StringBuilder sbRes = new StringBuilder();
        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) {
            sbRes.append(WORD);
        }
        sbRes.toString();
        System.out.println("StringBuilder time: " + (System.nanoTime() - start) / 1000);

        String str = "asv_2fgh_2iop";
        String str1 = "asv2_fgh2_iop_";
        System.out.println(fromSnakeToCamel(str));
        System.out.println(fromSnakeToCamel(str1));
    }


//String str = "asv_fgh_iop"; => "asvFghIop"

    public static String fromSnakeToCamel(String str) {
        if (str == null || str.isEmpty()) {
            return "Error";
        }

        String checkStr = str.trim().toLowerCase();
        StringBuilder strBld = new StringBuilder(checkStr);

        for (int i = 0; i < strBld.length(); i++) {
            // delete '_'
            if (strBld.charAt(i) == '_') {
                strBld.deleteCharAt(i);

                //while in range and if digit -> go to i+1
                while (i < strBld.length() && Character.isDigit(strBld.charAt(i))) {
                    i++;
                }

                //check if there is a symbol after _ and it's not the first symbol of string
                if (i < strBld.length() && i != 0) {
                    //if not letter or digit - delete
                    if (!Character.isLetterOrDigit(strBld.charAt(i))) {
                        strBld.deleteCharAt(i);
                    }
                    char c = strBld.charAt(i);
                    strBld.setCharAt(i, Character.toUpperCase(c));
                }
                i--;
            }
        }
        return strBld.toString();
    }
}
