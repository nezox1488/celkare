package com.sun.javafx.font.freetype;

// Декомпилировано с демаппингом из: com/sun/javafx/font/freetype/FTDisposer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FTDisposer implements com.sun.javafx.font.DisposerRecord {

    // ========== ПОЛЯ ==========
    long library;
    long face;

    // ========== МЕТОДЫ ==========

    FTDisposer(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.font.freetype.FTDisposer.library, com.sun.javafx.font.freetype.FTDisposer.face
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void dispose() {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.font.freetype.OSFreetype.FT_Done_Face, java.io.PrintStream.println, com.sun.javafx.font.freetype.OSFreetype.FT_Done_FreeType
        // Доступ к полям: com.sun.javafx.font.freetype.FTDisposer.face, com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err, com.sun.javafx.font.freetype.FTDisposer.library
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
