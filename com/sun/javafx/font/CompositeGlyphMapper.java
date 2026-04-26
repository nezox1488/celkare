package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/CompositeGlyphMapper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CompositeGlyphMapper extends com.sun.javafx.font.CharToGlyphMapper {

    // ========== ПОЛЯ ==========
    public static final int SLOTMASK = -16777216;
    public static final int GLYPHMASK = 16777215;
    public static final int NBLOCKS = 216;
    public static final int BLOCKSZ = 256;
    public static final int MAXUNICODE = 55296;
    private static final int SIMPLE_ASCII_MASK_START = 32;
    private static final int SIMPLE_ASCII_MASK_END = 126;
    private static final int ASCII_COUNT = 95;
    private boolean asciiCacheOK;
    private char[] charToGlyph;
    com.sun.javafx.font.CompositeFontResource font;
    com.sun.javafx.font.CharToGlyphMapper[] slotMappers;
    java.util.HashMap glyphMap;

    // ========== МЕТОДЫ ==========

    public CompositeGlyphMapper(com.sun.javafx.font.CompositeFontResource arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.font.CharToGlyphMapper.<init>, java.util.HashMap.<init>, com.sun.javafx.font.CompositeFontResource.getNumSlots
        // Доступ к полям: com.sun.javafx.font.CompositeGlyphMapper.font, com.sun.javafx.font.CompositeGlyphMapper.missingGlyph, com.sun.javafx.font.CompositeGlyphMapper.glyphMap, com.sun.javafx.font.CompositeGlyphMapper.slotMappers, com.sun.javafx.font.CompositeGlyphMapper.asciiCacheOK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final com.sun.javafx.font.CharToGlyphMapper getSlotMapper(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.javafx.font.CompositeFontResource.getNumSlots, java.lang.System.arraycopy, com.sun.javafx.font.CompositeFontResource.getSlotResource, com.sun.javafx.font.FontResource.getGlyphMapper
        // Доступ к полям: com.sun.javafx.font.CompositeGlyphMapper.slotMappers, com.sun.javafx.font.CompositeGlyphMapper.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMissingGlyphCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.CompositeGlyphMapper.missingGlyph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int compositeGlyphCode(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Числовые константы: 16777215
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int convertToGlyph(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.font.CompositeFontResource.getNumSlots, com.sun.javafx.font.CompositeGlyphMapper.getSlotMapper, com.sun.javafx.font.CharToGlyphMapper.charToGlyph, com.sun.javafx.font.CharToGlyphMapper.getMissingGlyphCode, com.sun.javafx.font.CompositeGlyphMapper.compositeGlyphCode
        // Доступ к полям: com.sun.javafx.font.CompositeGlyphMapper.font, com.sun.javafx.font.CompositeGlyphMapper.missingGlyph, com.sun.javafx.font.CompositeGlyphMapper.glyphMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getAsciiGlyphCode(int arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: com.sun.javafx.font.CompositeGlyphMapper.getSlotMapper, com.sun.javafx.font.CharToGlyphMapper.getMissingGlyphCode, com.sun.javafx.font.CharToGlyphMapper.charToGlyph и другие...
        // Доступ к полям: com.sun.javafx.font.CompositeGlyphMapper.asciiCacheOK, com.sun.javafx.font.CompositeGlyphMapper.charToGlyph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getGlyphCode(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.javafx.font.CompositeGlyphMapper.getAsciiGlyphCode, java.lang.Integer.valueOf, java.util.HashMap.get, java.lang.Integer.intValue, com.sun.javafx.font.CompositeGlyphMapper.convertToGlyph
        // Доступ к полям: com.sun.javafx.font.CompositeGlyphMapper.glyphMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
