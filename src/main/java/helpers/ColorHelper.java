package helpers;

import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class ColorHelper {
    public static final String TEXT_RESET = "\u001B[0m";
    public static final String TEXT_BLACK = "\u001B[30m";
    public static final String TEXT_RED = "\u001B[31m";
    public static final String TEXT_GREEN = "\u001B[32m";
    public static final String TEXT_YELLOW = "\u001B[33m";
    public static final String TEXT_BLUE = "\u001B[34m";
    public static final String TEXT_PURPLE = "\u001B[35m";
    public static final String TEXT_CYAN = "\u001B[36m";
    public static final String TEXT_WHITE = "\u001B[37m";
    public static final String BACKGROUND_BLACK = "\u001b[40m";
    public static final String BACKGROUND_RED = "\u001b[41m";
    public static final String BACKGROUND_GREEN = "\u001b[42m";
    public static final String BACKGROUND_YELLOW = "\u001b[43m";
    public static final String BACKGROUND_BLUE = "\u001b[44m";

    private ColorHelper() {
        throw new IllegalStateException("Utility class");
    }

    public static String mapRgbaToHex(Color color) {
        String alpha = pad(Integer.toHexString(color.getAlpha()));
        String red = pad(Integer.toHexString(color.getRed()));
        String green = pad(Integer.toHexString(color.getGreen()));
        String blue = pad(Integer.toHexString(color.getBlue()));
        return color.getAlpha() == 255
                ? "#" + red + green + blue
                : "#" + red + green + blue + alpha;
    }

    public static Color mapStringToColor(String color) {
        List<String> values = Arrays.stream(color.split("[\\s,rgba(),]")).collect(Collectors.toList());
        values.removeAll(Arrays.asList("", null));
        if(values.size() == 3 || (values.size() == 4 && Float.parseFloat(values.get(3)) == 1.0)) {
            return new Color(Integer.parseInt(values.get(0)), Integer.parseInt(values.get(1)), Integer.parseInt(values.get(2)));
        }
        else {
            return new Color(Integer.parseInt(values.get(0)), Integer.parseInt(values.get(1)), Integer.parseInt(values.get(2)), Float.parseFloat(values.get(3)));
        }
    }

    private static String pad(String s) {
        return (s.length() == 1) ? "0" + s : s;
    }
}
