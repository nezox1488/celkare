package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/CMap.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class CMap {

    // ========== ПОЛЯ ==========
    static final char noSuchChar = 65533;
    static final int SHORTMASK = 65535;
    static final int INTMASK = -1;
    private static final int MAX_CODE_POINTS = 1114111;
    public static final com.sun.javafx.font.CMap$NullCMapClass theNullCmap;

    // ========== МЕТОДЫ ==========

    CMap() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.javafx.font.CMap initialize(com.sun.javafx.font.PrismFontFile arg0) {
        // Байткод инструкций: 125
        // Числовые константы: 1668112752
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.readTable, com.sun.javafx.font.FontFileReader$Buffer.getShort, com.sun.javafx.font.FontFileReader$Buffer.position, com.sun.javafx.font.FontFileReader$Buffer.getInt, com.sun.javafx.font.CMap.createCMap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.font.CMap createCMap(com.sun.javafx.font.FontFileReader$Buffer arg0, int arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: com.sun.javafx.font.FontFileReader$Buffer.getChar, com.sun.javafx.font.CMap$CMapFormat0.<init>, com.sun.javafx.font.CMap$CMapFormat2.<init>, com.sun.javafx.font.CMap$CMapFormat4.<init>, com.sun.javafx.font.CMap$CMapFormat6.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract char getGlyph(int arg0);

    final int getControlCodeGlyph(int arg0, boolean arg1) {
        // Байткод инструкций: 44
        // Числовые константы: 65535, 65535, 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
