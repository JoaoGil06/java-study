package shop;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Newsletter {

    // Step 1
    public static List<String> uniqueEmails(List<String> emails) {
        if(emails == null) {
            throw new IllegalArgumentException("Emails are required");
        }
        List<String> listOfUniqueEmails = new ArrayList<>();
        HashSet<String> setOfUniqueEmails = new HashSet<>();

        for(String email : emails) {
            if(setOfUniqueEmails.add(email)) {
                listOfUniqueEmails.add(email);
            }
        }

        return listOfUniqueEmails;
    }
}
