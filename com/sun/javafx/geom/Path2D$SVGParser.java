package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/Path2D$SVGParser.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Path2D$SVGParser {

    // ========== ПОЛЯ ==========
    final java.lang.String svgpath;
    final int len;
    int pos;
    boolean allowcomma;

    // ========== МЕТОДЫ ==========

    public Path2D$SVGParser(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.length
        // Доступ к полям: com.sun.javafx.geom.Path2D$SVGParser.svgpath, com.sun.javafx.geom.Path2D$SVGParser.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDone() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.Path2D$SVGParser.toNextNonWsp
        // Доступ к полям: com.sun.javafx.geom.Path2D$SVGParser.len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char getChar() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.sun.javafx.geom.Path2D$SVGParser.svgpath, com.sun.javafx.geom.Path2D$SVGParser.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean nextIsNumber() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.Path2D$SVGParser.toNextNonWsp, java.lang.String.charAt
        // Доступ к полям: com.sun.javafx.geom.Path2D$SVGParser.len, com.sun.javafx.geom.Path2D$SVGParser.svgpath, com.sun.javafx.geom.Path2D$SVGParser.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float method20() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.Path2D$SVGParser.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float init21() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Path2D$SVGParser.getFloat, java.lang.Math.toRadians
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getFloat() {
        // Байткод инструкций: 38
        // Строковые константы: "end of path looking for float"
        // Вызовы методов: com.sun.javafx.geom.Path2D$SVGParser.toNextNonWsp, com.sun.javafx.geom.Path2D$SVGParser.toNumberEnd, java.lang.String.substring, java.lang.Float.parseFloat, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.javafx.geom.Path2D$SVGParser.allowcomma, com.sun.javafx.geom.Path2D$SVGParser.svgpath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean update22() {
        // Байткод инструкций: 52
        // Строковые константы: "end of path looking for boolea..."
        // Вызовы методов: com.sun.javafx.geom.Path2D$SVGParser.toNextNonWsp, java.lang.String.charAt, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D$SVGParser.allowcomma, com.sun.javafx.geom.Path2D$SVGParser.pos, com.sun.javafx.geom.Path2D$SVGParser.len, com.sun.javafx.geom.Path2D$SVGParser.svgpath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int toNextNonWsp() {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.sun.javafx.geom.Path2D$SVGParser.allowcomma, com.sun.javafx.geom.Path2D$SVGParser.pos, com.sun.javafx.geom.Path2D$SVGParser.len, com.sun.javafx.geom.Path2D$SVGParser.svgpath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int toNumberEnd() {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.String.charAt и другие...
        // Доступ к полям: com.sun.javafx.geom.Path2D$SVGParser.pos, com.sun.javafx.geom.Path2D$SVGParser.len, com.sun.javafx.geom.Path2D$SVGParser.svgpath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
