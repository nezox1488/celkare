package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/OpenTypeGlyphMapper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class OpenTypeGlyphMapper extends com.sun.javafx.font.CharToGlyphMapper {

    // ========== ПОЛЯ ==========
    com.sun.javafx.font.PrismFontFile font;
    com.sun.javafx.font.CMap cmap;

    // ========== МЕТОДЫ ==========

    public OpenTypeGlyphMapper(com.sun.javafx.font.PrismFontFile arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.font.CharToGlyphMapper.<init>, com.sun.javafx.font.CMap.initialize, com.sun.javafx.font.OpenTypeGlyphMapper.handleBadCMAP
        // Доступ к полям: com.sun.javafx.font.OpenTypeGlyphMapper.font, com.sun.javafx.font.OpenTypeGlyphMapper.cmap, com.sun.javafx.font.OpenTypeGlyphMapper.missingGlyph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getGlyphCode(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.font.CMap.getGlyph, com.sun.javafx.font.OpenTypeGlyphMapper.handleBadCMAP
        // Доступ к полям: com.sun.javafx.font.OpenTypeGlyphMapper.cmap, com.sun.javafx.font.OpenTypeGlyphMapper.missingGlyph
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void handleBadCMAP() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.font.CMap.theNullCmap, com.sun.javafx.font.OpenTypeGlyphMapper.cmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean hasSupplementaryChars() {
        // Байткод инструкций: 19
        // Доступ к полям: com.sun.javafx.font.OpenTypeGlyphMapper.cmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
