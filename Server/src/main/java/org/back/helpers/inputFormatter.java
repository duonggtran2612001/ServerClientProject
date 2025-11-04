package org.back.helpers;

import java.net.URLEncoder;
import java.text.Normalizer;
import java.util.regex.Pattern;

import static org.back.Main.ANSI_RED;
import static org.back.Main.ANSI_RESET;

public class inputFormatter {
    public inputFormatter() {}

    public String normalizeString(String input) {
        try {
            String temp = Normalizer.normalize(input, Normalizer.Form.NFD);
            Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
            return pattern.matcher(temp).replaceAll("").replaceAll("đ", "d");
        } catch (Exception ex) {
            System.out.println(ANSI_RED + "Error when normalize string" + ANSI_RESET);
            return null;
        }
    }

    public String formatCityName(String input) {
        String normalizedInput = normalizeString(input);
        if (normalizedInput != null) input = normalizedInput;
        String formattedInput = input;
        if (formattedInput.equals("ha noi") || formattedInput.equals("hai phong"))
            formattedInput = formattedInput.replaceAll(" ", "");

        if (formattedInput.equals("vinh"))
            formattedInput = "thanh pho vinh";

        if (formattedInput.equals("thu duc"))
            formattedInput = "thủ đức";

        return URLEncoder.encode(formattedInput);
    }
}
