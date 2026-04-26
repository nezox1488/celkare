package javafx.scene.paint;

// Декомпилировано с демаппингом из: javafx/scene/paint/Color.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Color extends javafx.scene.paint.Paint implements javafx.animation.Interpolatable {

    // ========== ПОЛЯ ==========
    private static final double DARKER_BRIGHTER_FACTOR = 0.7;
    private static final double SATURATE_DESATURATE_FACTOR = 0.7;
    private static final int PARSE_COMPONENT = 0;
    private static final int PARSE_PERCENT = 1;
    private static final int PARSE_ANGLE = 2;
    private static final int PARSE_ALPHA = 3;
    public static final javafx.scene.paint.Color TRANSPARENT;
    public static final javafx.scene.paint.Color ALICEBLUE;
    public static final javafx.scene.paint.Color ANTIQUEWHITE;
    public static final javafx.scene.paint.Color AQUA;
    public static final javafx.scene.paint.Color AQUAMARINE;
    public static final javafx.scene.paint.Color AZURE;
    public static final javafx.scene.paint.Color BEIGE;
    public static final javafx.scene.paint.Color BISQUE;
    public static final javafx.scene.paint.Color BLACK;
    public static final javafx.scene.paint.Color BLANCHEDALMOND;
    public static final javafx.scene.paint.Color BLUE;
    public static final javafx.scene.paint.Color BLUEVIOLET;
    public static final javafx.scene.paint.Color BROWN;
    public static final javafx.scene.paint.Color BURLYWOOD;
    public static final javafx.scene.paint.Color CADETBLUE;
    public static final javafx.scene.paint.Color CHARTREUSE;
    public static final javafx.scene.paint.Color CHOCOLATE;
    public static final javafx.scene.paint.Color CORAL;
    public static final javafx.scene.paint.Color CORNFLOWERBLUE;
    public static final javafx.scene.paint.Color CORNSILK;
    public static final javafx.scene.paint.Color CRIMSON;
    public static final javafx.scene.paint.Color CYAN;
    public static final javafx.scene.paint.Color DARKBLUE;
    public static final javafx.scene.paint.Color DARKCYAN;
    public static final javafx.scene.paint.Color DARKGOLDENROD;
    public static final javafx.scene.paint.Color DARKGRAY;
    public static final javafx.scene.paint.Color DARKGREEN;
    public static final javafx.scene.paint.Color DARKGREY;
    public static final javafx.scene.paint.Color DARKKHAKI;
    public static final javafx.scene.paint.Color DARKMAGENTA;
    public static final javafx.scene.paint.Color DARKOLIVEGREEN;
    public static final javafx.scene.paint.Color DARKORANGE;
    public static final javafx.scene.paint.Color DARKORCHID;
    public static final javafx.scene.paint.Color DARKRED;
    public static final javafx.scene.paint.Color DARKSALMON;
    public static final javafx.scene.paint.Color DARKSEAGREEN;
    public static final javafx.scene.paint.Color DARKSLATEBLUE;
    public static final javafx.scene.paint.Color DARKSLATEGRAY;
    public static final javafx.scene.paint.Color DARKSLATEGREY;
    public static final javafx.scene.paint.Color DARKTURQUOISE;
    public static final javafx.scene.paint.Color DARKVIOLET;
    public static final javafx.scene.paint.Color DEEPPINK;
    public static final javafx.scene.paint.Color DEEPSKYBLUE;
    public static final javafx.scene.paint.Color DIMGRAY;
    public static final javafx.scene.paint.Color DIMGREY;
    public static final javafx.scene.paint.Color DODGERBLUE;
    public static final javafx.scene.paint.Color FIREBRICK;
    public static final javafx.scene.paint.Color FLORALWHITE;
    public static final javafx.scene.paint.Color FORESTGREEN;
    public static final javafx.scene.paint.Color FUCHSIA;
    public static final javafx.scene.paint.Color GAINSBORO;
    public static final javafx.scene.paint.Color GHOSTWHITE;
    public static final javafx.scene.paint.Color GOLD;
    public static final javafx.scene.paint.Color GOLDENROD;
    public static final javafx.scene.paint.Color GRAY;
    public static final javafx.scene.paint.Color GREEN;
    public static final javafx.scene.paint.Color GREENYELLOW;
    public static final javafx.scene.paint.Color GREY;
    public static final javafx.scene.paint.Color HONEYDEW;
    public static final javafx.scene.paint.Color HOTPINK;
    public static final javafx.scene.paint.Color INDIANRED;
    public static final javafx.scene.paint.Color INDIGO;
    public static final javafx.scene.paint.Color IVORY;
    public static final javafx.scene.paint.Color KHAKI;
    public static final javafx.scene.paint.Color LAVENDER;
    public static final javafx.scene.paint.Color LAVENDERBLUSH;
    public static final javafx.scene.paint.Color LAWNGREEN;
    public static final javafx.scene.paint.Color LEMONCHIFFON;
    public static final javafx.scene.paint.Color LIGHTBLUE;
    public static final javafx.scene.paint.Color LIGHTCORAL;
    public static final javafx.scene.paint.Color LIGHTCYAN;
    public static final javafx.scene.paint.Color LIGHTGOLDENRODYELLOW;
    public static final javafx.scene.paint.Color LIGHTGRAY;
    public static final javafx.scene.paint.Color LIGHTGREEN;
    public static final javafx.scene.paint.Color LIGHTGREY;
    public static final javafx.scene.paint.Color LIGHTPINK;
    public static final javafx.scene.paint.Color LIGHTSALMON;
    public static final javafx.scene.paint.Color LIGHTSEAGREEN;
    public static final javafx.scene.paint.Color LIGHTSKYBLUE;
    public static final javafx.scene.paint.Color LIGHTSLATEGRAY;
    public static final javafx.scene.paint.Color LIGHTSLATEGREY;
    public static final javafx.scene.paint.Color LIGHTSTEELBLUE;
    public static final javafx.scene.paint.Color LIGHTYELLOW;
    public static final javafx.scene.paint.Color LIME;
    public static final javafx.scene.paint.Color LIMEGREEN;
    public static final javafx.scene.paint.Color LINEN;
    public static final javafx.scene.paint.Color MAGENTA;
    public static final javafx.scene.paint.Color MAROON;
    public static final javafx.scene.paint.Color MEDIUMAQUAMARINE;
    public static final javafx.scene.paint.Color MEDIUMBLUE;
    public static final javafx.scene.paint.Color MEDIUMORCHID;
    public static final javafx.scene.paint.Color MEDIUMPURPLE;
    public static final javafx.scene.paint.Color MEDIUMSEAGREEN;
    public static final javafx.scene.paint.Color MEDIUMSLATEBLUE;
    public static final javafx.scene.paint.Color MEDIUMSPRINGGREEN;
    public static final javafx.scene.paint.Color MEDIUMTURQUOISE;
    public static final javafx.scene.paint.Color MEDIUMVIOLETRED;
    public static final javafx.scene.paint.Color MIDNIGHTBLUE;
    public static final javafx.scene.paint.Color MINTCREAM;
    public static final javafx.scene.paint.Color MISTYROSE;
    public static final javafx.scene.paint.Color MOCCASIN;
    public static final javafx.scene.paint.Color NAVAJOWHITE;
    public static final javafx.scene.paint.Color NAVY;
    public static final javafx.scene.paint.Color OLDLACE;
    public static final javafx.scene.paint.Color OLIVE;
    public static final javafx.scene.paint.Color OLIVEDRAB;
    public static final javafx.scene.paint.Color ORANGE;
    public static final javafx.scene.paint.Color ORANGERED;
    public static final javafx.scene.paint.Color ORCHID;
    public static final javafx.scene.paint.Color PALEGOLDENROD;
    public static final javafx.scene.paint.Color PALEGREEN;
    public static final javafx.scene.paint.Color PALETURQUOISE;
    public static final javafx.scene.paint.Color PALEVIOLETRED;
    public static final javafx.scene.paint.Color PAPAYAWHIP;
    public static final javafx.scene.paint.Color PEACHPUFF;
    public static final javafx.scene.paint.Color PERU;
    public static final javafx.scene.paint.Color PINK;
    public static final javafx.scene.paint.Color PLUM;
    public static final javafx.scene.paint.Color POWDERBLUE;
    public static final javafx.scene.paint.Color PURPLE;
    public static final javafx.scene.paint.Color RED;
    public static final javafx.scene.paint.Color ROSYBROWN;
    public static final javafx.scene.paint.Color ROYALBLUE;
    public static final javafx.scene.paint.Color SADDLEBROWN;
    public static final javafx.scene.paint.Color SALMON;
    public static final javafx.scene.paint.Color SANDYBROWN;
    public static final javafx.scene.paint.Color SEAGREEN;
    public static final javafx.scene.paint.Color SEASHELL;
    public static final javafx.scene.paint.Color SIENNA;
    public static final javafx.scene.paint.Color SILVER;
    public static final javafx.scene.paint.Color SKYBLUE;
    public static final javafx.scene.paint.Color SLATEBLUE;
    public static final javafx.scene.paint.Color SLATEGRAY;
    public static final javafx.scene.paint.Color SLATEGREY;
    public static final javafx.scene.paint.Color SNOW;
    public static final javafx.scene.paint.Color SPRINGGREEN;
    public static final javafx.scene.paint.Color STEELBLUE;
    public static final javafx.scene.paint.Color TAN;
    public static final javafx.scene.paint.Color TEAL;
    public static final javafx.scene.paint.Color THISTLE;
    public static final javafx.scene.paint.Color TOMATO;
    public static final javafx.scene.paint.Color TURQUOISE;
    public static final javafx.scene.paint.Color VIOLET;
    public static final javafx.scene.paint.Color WHEAT;
    public static final javafx.scene.paint.Color WHITE;
    public static final javafx.scene.paint.Color WHITESMOKE;
    public static final javafx.scene.paint.Color YELLOW;
    public static final javafx.scene.paint.Color YELLOWGREEN;
    private final float red;
    private final float green;
    private final float blue;
    private final float opacity;
    private java.lang.Object platformPaint;

    // ========== МЕТОДЫ ==========

    public static javafx.scene.paint.Color color(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.paint.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color color(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.paint.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color rgb(int arg0, int arg1, int arg2, double arg3) {
        // Байткод инструкций: 21
        // Числовые константы: 255.0, 255.0, 255.0
        // Вызовы методов: javafx.scene.paint.Color.checkRGB, javafx.scene.paint.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color rgb(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Числовые константы: 255.0, 255.0, 255.0
        // Вызовы методов: javafx.scene.paint.Color.checkRGB, javafx.scene.paint.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color grayRgb(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.paint.Color.rgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color grayRgb(int arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.paint.Color.rgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color gray(double arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.paint.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color gray(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.paint.Color.gray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.paint.Color hsb(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.paint.Color.checkSB, com.sun.javafx.util.Utils.HSBtoRGB, javafx.scene.paint.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color hsb(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.paint.Color.hsb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkSB(double arg0, double arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.paint.Color web(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 305
        // Строковые константы: "The color components or name m...", "Invalid color specification", "#" и еще 8
        // Числовые константы: 15.0, 15.0, 15.0, 15.0, 15.0 и еще 3
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>, java.lang.String.toLowerCase, java.lang.String.startsWith и другие...
        // Доступ к полям: java.util.Locale.ROOT, javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.paint.Color parseRGBColor(java.lang.String arg0, int arg1, boolean arg2, double arg3) {
        // Байткод инструкций: 112
        // Строковые константы: "Invalid color specification"
        // Вызовы методов: java.lang.String.indexOf, javafx.scene.paint.Color.parseComponent, javafx.scene.paint.Color.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.paint.Color parseHSLColor(java.lang.String arg0, int arg1, boolean arg2, double arg3) {
        // Байткод инструкций: 110
        // Строковые константы: "Invalid color specification"
        // Вызовы методов: java.lang.String.indexOf, javafx.scene.paint.Color.parseComponent, javafx.scene.paint.Color.hsb, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static double parseComponent(java.lang.String arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 142
        // Строковые константы: "%", "Invalid color specification", "Invalid color specification" и еще 1
        // Числовые константы: 100.0, 100.0, 255.0, 255.0, 360.0 и еще 3
        // Вызовы методов: java.lang.String.substring, java.lang.String.trim, java.lang.String.endsWith, java.lang.IllegalArgumentException.<init>, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static javafx.scene.paint.Color web(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.paint.Color.web
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.paint.Color valueOf(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "color must be specified"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.paint.Color.web
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int to32BitInteger(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 28
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double getHue() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.util.Utils.RGBtoHSB
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getSaturation() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.util.Utils.RGBtoHSB
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getBrightness() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.util.Utils.RGBtoHSB
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public javafx.scene.paint.Color deriveColor(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 72
        // Числовые константы: 0.05, 360.0, 360.0, 360.0
        // Вызовы методов: com.sun.javafx.util.Utils.RGBtoHSB, java.lang.Math.min, java.lang.Math.max, javafx.scene.paint.Color.hsb и другие...
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue, javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.paint.Color brighter() {
        // Байткод инструкций: 7
        // Числовые константы: 1.4285714285714286
        // Вызовы методов: javafx.scene.paint.Color.deriveColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.paint.Color darker() {
        // Байткод инструкций: 7
        // Числовые константы: 0.7
        // Вызовы методов: javafx.scene.paint.Color.deriveColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.paint.Color saturate() {
        // Байткод инструкций: 7
        // Числовые константы: 1.4285714285714286
        // Вызовы методов: javafx.scene.paint.Color.deriveColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.paint.Color desaturate() {
        // Байткод инструкций: 7
        // Числовые константы: 0.7
        // Вызовы методов: javafx.scene.paint.Color.deriveColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.paint.Color grayscale() {
        // Байткод инструкций: 26
        // Числовые константы: 0.21, 0.71, 0.07
        // Вызовы методов: javafx.scene.paint.Color.color
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue, javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.paint.Color invert() {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.paint.Color.color
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue, javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getRed() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.paint.Color.red
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getGreen() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.paint.Color.green
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getBlue() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.paint.Color.blue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getOpacity() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final boolean isOpaque() {
        // Байткод инструкций: 11
        // Доступ к полям: javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public Color(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 83
        // Вызовы методов: javafx.scene.paint.Paint.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue, javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Color(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.paint.Paint.<init>
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue, javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object acc_getPlatformPaint() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPaint
        // Доступ к полям: javafx.scene.paint.Color.platformPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.paint.Color interpolate(javafx.scene.paint.Color arg0, double arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: javafx.scene.paint.Color.<init> и другие...
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue, javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue, javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 38
        // Числовые константы: 255.0, 255.0, 255.0, 255.0
        // Вызовы методов: java.lang.Math.round, javafx.scene.paint.Color.to32BitInteger
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue, javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 57
        // Строковые константы: "0x%02x%02x%02x%02x"
        // Числовые константы: 255.0, 255.0, 255.0, 255.0
        // Вызовы методов: java.lang.Math.round, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // Доступ к полям: javafx.scene.paint.Color.red, javafx.scene.paint.Color.green, javafx.scene.paint.Color.blue, javafx.scene.paint.Color.opacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object interpolate(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.paint.Color.interpolate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
