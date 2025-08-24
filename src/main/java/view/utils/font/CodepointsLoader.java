package main.java.view.utils.font;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class CodepointsLoader {
    private static final Map<String, String> codepointsMap = new HashMap<>();

    static {
        try (InputStream is = CodepointsLoader.class.getResourceAsStream("/main/resources/icons/MaterialIconsRound-Regular.codepoints")) {
            assert is != null;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(" ");
                    if (parts.length == 2) {
                        codepointsMap.put(parts[0], parts[1]);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static String getCodepoint(String iconName) {
        return new String(Character.toChars(Integer.parseInt(codepointsMap.get(iconName), 16)));
    }
}
