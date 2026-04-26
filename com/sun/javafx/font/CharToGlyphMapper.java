package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/CharToGlyphMapper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class CharToGlyphMapper {

    // ========== ПОЛЯ ==========
    public static final int HI_SURROGATE_SHIFT = 10;
    public static final int HI_SURROGATE_START = 55296;
    public static final int HI_SURROGATE_END = 56319;
    public static final int LO_SURROGATE_START = 56320;
    public static final int LO_SURROGATE_END = 57343;
    public static final int SURROGATES_START = 65536;
    public static final int MISSING_GLYPH = 0;
    public static final int INVISIBLE_GLYPH_ID = 65535;
    protected int missingGlyph;

    // ========== МЕТОДЫ ==========

    public CharToGlyphMapper() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.font.CharToGlyphMapper.missingGlyph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canDisplay(char arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.font.CharToGlyphMapper.charToGlyph
        // Доступ к полям: com.sun.javafx.font.CharToGlyphMapper.missingGlyph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getMissingGlyphCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.CharToGlyphMapper.missingGlyph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int getGlyphCode(int arg0);

    public int charToGlyph(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.CharToGlyphMapper.getGlyphCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int charToGlyph(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.CharToGlyphMapper.getGlyphCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void charsToGlyphs(int arg0, int arg1, char[] arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 79
        // Числовые константы: 55296, 56319, 56320, 57343, 55296 и еще 3
        // Вызовы методов: com.sun.javafx.font.CharToGlyphMapper.getGlyphCode и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void charsToGlyphs(int arg0, int arg1, char[] arg2, int[] arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.CharToGlyphMapper.charsToGlyphs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void charsToGlyphs(int arg0, char[] arg1, int[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.CharToGlyphMapper.charsToGlyphs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
