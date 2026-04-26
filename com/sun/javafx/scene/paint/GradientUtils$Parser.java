package com.sun.javafx.scene.paint;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/paint/GradientUtils$Parser.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GradientUtils$Parser {

    // ========== ПОЛЯ ==========
    private int index;
    private java.lang.String[] tokens;
    private boolean proportional;
    private boolean proportionalSet;

    // ========== МЕТОДЫ ==========

    private java.lang.String[] splitString(java.lang.String arg0, com.sun.javafx.scene.paint.GradientUtils$Parser$Delimiter arg1, boolean arg2) {
        // Байткод инструкций: 96
        // Вызовы методов: java.util.LinkedList.<init>, java.lang.StringBuilder.<init>, java.lang.String.toCharArray, com.sun.javafx.scene.paint.GradientUtils$Parser$Delimiter.isDelimiter, java.lang.StringBuilder.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public GradientUtils$Parser(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.scene.paint.GradientUtils$Parser.splitString
        // Доступ к полям: com.sun.javafx.scene.paint.GradientUtils$Parser.proportionalSet, com.sun.javafx.scene.paint.GradientUtils$Parser.tokens, com.sun.javafx.scene.paint.GradientUtils$Parser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSize() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.scene.paint.GradientUtils$Parser.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void shift() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.scene.paint.GradientUtils$Parser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getCurrentToken() {
        // Байткод инструкций: 18
        // Строковые константы: "Invalid gradient specification..."
        // Вызовы методов: java.lang.String.trim, java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.javafx.scene.paint.GradientUtils$Parser.tokens, com.sun.javafx.scene.paint.GradientUtils$Parser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] splitCurrentToken() {
        // Байткод инструкций: 5
        // Строковые константы: "\s"
        // Вызовы методов: com.sun.javafx.scene.paint.GradientUtils$Parser.getCurrentToken, java.lang.String.split
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void checkNumberOfArguments(java.lang.String[] arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static double parseAngle(java.lang.String arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "deg", "grad", "rad" и еще 2
        // Числовые константы: 9.0, 10.0, 180.0, 3.141592653589793, 360.0
        // Вызовы методов: java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.lang.Double.parseDouble, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double parsePercentage(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "%", "Invalid gradient specification..."
        // Числовые константы: 100.0
        // Вызовы методов: java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.lang.Double.parseDouble, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.sun.javafx.scene.paint.GradientUtils$Point parsePoint(java.lang.String arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "%", "px", "Invalid gradient specification..."
        // Числовые константы: 100.0
        // Вызовы методов: com.sun.javafx.scene.paint.GradientUtils$Point.<init>, java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.lang.Double.parseDouble и другие...
        // Доступ к полям: com.sun.javafx.scene.paint.GradientUtils$Point.proportional, com.sun.javafx.scene.paint.GradientUtils$Point.value, com.sun.javafx.scene.paint.GradientUtils$Parser.proportionalSet, com.sun.javafx.scene.paint.GradientUtils$Parser.proportional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.paint.Stop[] parseStops(boolean arg0, double arg1) {
        // Байткод инструкций: 307
        // Строковые константы: "Invalid gradient specification...", "%", "px"
        // Числовые константы: -1.0, 100.0
        // Вызовы методов: java.lang.String.trim, com.sun.javafx.scene.paint.GradientUtils$Parser.splitString, java.lang.IllegalArgumentException.<init>, javafx.scene.paint.Color.web, java.lang.String.endsWith и другие...
        // Доступ к полям: com.sun.javafx.scene.paint.GradientUtils$Parser.tokens, com.sun.javafx.scene.paint.GradientUtils$Parser.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$parseStops$1(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Character.isWhitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$0(char arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
