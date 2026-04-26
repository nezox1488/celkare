package com.sun.javafx.font.freetype;

// Декомпилировано с демаппингом из: com/sun/javafx/font/freetype/PangoGlyphLayout.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PangoGlyphLayout extends com.sun.javafx.text.GlyphLayout {

    // ========== ПОЛЯ ==========
    private static final long fontmap;
    private java.util.Map runUtf8;

    // ========== МЕТОДЫ ==========

    PangoGlyphLayout() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.text.GlyphLayout.<init>, java.util.LinkedHashMap.<init>
        // Доступ к полям: com.sun.javafx.font.freetype.PangoGlyphLayout.runUtf8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getSlot(com.sun.javafx.font.PGFont arg0, com.sun.javafx.font.freetype.PangoGlyphString arg1) {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.javafx.font.PGFont.getFontResource, com.sun.javafx.font.freetype.OSPango.pango_font_describe, com.sun.javafx.font.freetype.OSPango.pango_font_description_get_family, com.sun.javafx.font.freetype.OSPango.pango_font_description_get_style, com.sun.javafx.font.freetype.OSPango.pango_font_description_get_weight и другие...
        // Доступ к полям: com.sun.javafx.font.freetype.PangoGlyphString.font, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean check(long arg0, java.lang.String arg1, long arg2, long arg3, long arg4) {
        // Байткод инструкций: 38
        // Вызовы методов: java.io.PrintStream.println, com.sun.javafx.font.freetype.OSPango.pango_attr_list_unref, com.sun.javafx.font.freetype.OSPango.pango_font_description_free, com.sun.javafx.font.freetype.OSPango.g_object_unref
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void layout(com.sun.javafx.text.TextRun arg0, com.sun.javafx.font.PGFont arg1, com.sun.javafx.font.FontStrike arg2, char[] arg3) {
        // Байткод инструкций: 434
        // Строковые константы: "Failed allocating PangoFontMap...", "Failed allocating PangoContext...", "Failed allocating FontDescript..." и еще 3
        // Числовые константы: 1024.0, -1, 16777215, 1024.0
        // Вызовы методов: com.sun.javafx.font.PGFont.getFontResource, com.sun.javafx.font.CompositeFontResource.getSlotResource, com.sun.javafx.font.freetype.PangoGlyphLayout.check, com.sun.javafx.font.freetype.OSPango.pango_font_map_create_context, com.sun.javafx.text.TextRun.getLevel и другие...
        // Доступ к полям: com.sun.javafx.font.freetype.PangoGlyphLayout.fontmap, com.sun.javafx.font.freetype.PangoGlyphLayout.runUtf8, com.sun.javafx.font.freetype.PangoGlyphString.num_glyphs, com.sun.javafx.font.freetype.PangoGlyphString.num_chars, com.sun.javafx.font.freetype.PangoGlyphString.glyphs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.text.GlyphLayout.dispose, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.javafx.font.freetype.PangoGlyphLayout.runUtf8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
