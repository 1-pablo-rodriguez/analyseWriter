package analyseWriter.baseListesEtudiants;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class idValidator {
	 public static boolean isValidId(String id) {
	        String idPattern = "^[0-9]{8}$";
	        Pattern pattern = Pattern.compile(idPattern);
	        Matcher matcher = pattern.matcher(id);
	        return matcher.matches();
	    }
}
