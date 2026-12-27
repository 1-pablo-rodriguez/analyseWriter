package analyseWriter.baseListesEtudiants;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class nameStudentValidator {
	public static boolean isValidName(String name) {
        String namePattern = "^[a-zA-Z -]+?$";
        Pattern pattern = Pattern.compile(namePattern);
        Matcher matcher = pattern.matcher(name);
        return matcher.matches();
    }
}
