
import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String str1 = scanner.nextLine();
        String str2 = scanner.nextLine();

        if (str1.length() == str2.length()) {

            String str3 = str1.concat(str1);

            if (str3.contains(str2)) {
                System.out.println("String rotation is there");
            } else {
                System.out.println("String rotation is absent");
            }

        } else {
            System.out.println("String rotation is absent");
        }

        scanner.close();
    }
}
