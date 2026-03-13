import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<String[]> enrollments = Arrays.asList(
                new String[]{"58","Linear Algebra"},
                new String[]{"94", "Art History"},
                new String[]{"94", "Operating System"},
                new String[]{"17", "Software Design"},
                new String[]{"58", "Mechanics"},
                new String[]{"58", "Economics"},
                new String[]{"17", "Linear Algebra"},
                new String[]{"17", "Political Science"},
                new String[]{"94", "Economics"},
                new String[]{"25", "Economics"},
                new String[]{"58", "Software Design"}

        );
        System.out.println(CoursePair.findPairs(enrollments));
        }
    }
