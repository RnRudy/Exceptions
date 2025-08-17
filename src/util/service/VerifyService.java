package util.service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class VerifyService {
    public static boolean verificationProcess(String enteredWord) {
        Pattern pattern = Pattern.compile("^[a-zA-Z0-9_]{1,20}$");
        Matcher matcher = pattern.matcher(enteredWord);
        return !matcher.find();
    }

}

