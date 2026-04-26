package com.sun.javafx.font.coretext;

// Декомпилировано с демаппингом из: com/sun/javafx/font/coretext/CTGlyphLayout.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CTGlyphLayout extends com.sun.javafx.text.GlyphLayout {

    // ========== МЕТОДЫ ==========

    CTGlyphLayout() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.text.GlyphLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long createCTLine(long arg0, char[] arg1, boolean arg2, int arg3, int arg4) {
        // Байткод инструкций: 69
        // Числовые константы: 4
        // Вызовы методов: com.sun.javafx.font.coretext.OS.kCFAllocatorDefault, com.sun.javafx.font.coretext.OS.CFStringCreateWithCharacters, com.sun.javafx.font.coretext.OS.kCFTypeDictionaryKeyCallBacks, com.sun.javafx.font.coretext.OS.kCFTypeDictionaryValueCallBacks, com.sun.javafx.font.coretext.OS.CFDictionaryCreateMutable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int getFontSlot(long arg0, com.sun.javafx.font.CompositeFontResource arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: com.sun.javafx.font.coretext.OS.CTRunGetAttributes, com.sun.javafx.font.coretext.OS.kCTFontAttributeName, com.sun.javafx.font.coretext.OS.CFDictionaryGetValue, com.sun.javafx.font.coretext.OS.CTFontCopyAttributeDisplayName, java.lang.String.equalsIgnoreCase и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void layout(com.sun.javafx.text.TextRun arg0, com.sun.javafx.font.PGFont arg1, com.sun.javafx.font.FontStrike arg2, char[] arg3) {
        // Байткод инструкций: 192
        // Вызовы методов: com.sun.javafx.font.FontStrike.getFontResource, com.sun.javafx.font.coretext.CTGlyphLayout.getInitialSlot, com.sun.javafx.font.CompositeStrike.getStrikeSlot, com.sun.javafx.font.FontStrike.getSize, com.sun.javafx.font.FontResource.getFullName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
