package solution2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NonEmptyStrinsClassic {
    static void main() {
        List<String> list = Arrays.asList("abc","","bc","efg","abcd","","jkl");

        List<String> nonEmpty = new ArrayList<>();

        for (String s : list) {
            if (s != null && !s.isEmpty()) {
                nonEmpty.add(s);
            }
        }
        System.out.println("Non-empty strings: " + nonEmpty);
    }
}
