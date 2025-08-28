package lastdictionarystring;

import java.util.*;

public class LastString {

    public String lastDictionaryString(String str) {
        List<Character> chars = new ArrayList<>();
        for (char c : str.toCharArray()) {
            if (Character.isLowerCase(c)) {
                chars.add(c);
            } else if (Character.isUpperCase(c)) {
                chars.add(Character.toLowerCase(c));
            }
        }
        chars.sort(Collections.reverseOrder());
        StringBuilder sb = new StringBuilder();
        for (char c : chars) {
            sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        LastString ls = new LastString();
        System.out.println(ls.lastDictionaryString("ab5bcc*ccdd"));
        System.out.println(ls.lastDictionaryString("cd2ez-f"));
        System.out.println(ls.lastDictionaryString("Rg^w4io"));
    }
}
