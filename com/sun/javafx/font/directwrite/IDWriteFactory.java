package com.sun.javafx.font.directwrite;

// Декомпилировано с демаппингом из: com/sun/javafx/font/directwrite/IDWriteFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class IDWriteFactory extends com.sun.javafx.font.directwrite.IUnknown {

    // ========== МЕТОДЫ ==========

    IDWriteFactory(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.directwrite.IUnknown.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.font.directwrite.IDWriteFontCollection GetSystemFontCollection(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.font.directwrite.OS.GetSystemFontCollection, com.sun.javafx.font.directwrite.IDWriteFontCollection.<init>
        // Доступ к полям: com.sun.javafx.font.directwrite.IDWriteFactory.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IDWriteTextAnalyzer CreateTextAnalyzer() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.font.directwrite.OS.CreateTextAnalyzer, com.sun.javafx.font.directwrite.IDWriteTextAnalyzer.<init>
        // Доступ к полям: com.sun.javafx.font.directwrite.IDWriteFactory.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IDWriteTextFormat CreateTextFormat(java.lang.String arg0, com.sun.javafx.font.directwrite.IDWriteFontCollection arg1, int arg2, int arg3, int arg4, float arg5, java.lang.String arg6) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.String.toCharArray, com.sun.javafx.font.directwrite.OS.CreateTextFormat, com.sun.javafx.font.directwrite.IDWriteTextFormat.<init>
        // Доступ к полям: com.sun.javafx.font.directwrite.IDWriteFactory.ptr, com.sun.javafx.font.directwrite.IDWriteFontCollection.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IDWriteTextLayout CreateTextLayout(char[] arg0, int arg1, int arg2, com.sun.javafx.font.directwrite.IDWriteTextFormat arg3, float arg4, float arg5) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.font.directwrite.OS.CreateTextLayout, com.sun.javafx.font.directwrite.IDWriteTextLayout.<init>
        // Доступ к полям: com.sun.javafx.font.directwrite.IDWriteFactory.ptr, com.sun.javafx.font.directwrite.IDWriteTextFormat.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IDWriteGlyphRunAnalysis CreateGlyphRunAnalysis(com.sun.javafx.font.directwrite.DWRITE_GLYPH_RUN arg0, float arg1, com.sun.javafx.font.directwrite.DWRITE_MATRIX arg2, int arg3, int arg4, float arg5, float arg6) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.font.directwrite.OS.CreateGlyphRunAnalysis, com.sun.javafx.font.directwrite.IDWriteGlyphRunAnalysis.<init>
        // Доступ к полям: com.sun.javafx.font.directwrite.IDWriteFactory.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IDWriteFontFile CreateFontFileReference(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.toCharArray, com.sun.javafx.font.directwrite.OS.CreateFontFileReference, com.sun.javafx.font.directwrite.IDWriteFontFile.<init>
        // Доступ к полям: com.sun.javafx.font.directwrite.IDWriteFactory.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.font.directwrite.IDWriteFontFace CreateFontFace(int arg0, com.sun.javafx.font.directwrite.IDWriteFontFile arg1, int arg2, int arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.font.directwrite.OS.CreateFontFace, com.sun.javafx.font.directwrite.IDWriteFontFace.<init>
        // Доступ к полям: com.sun.javafx.font.directwrite.IDWriteFactory.ptr, com.sun.javafx.font.directwrite.IDWriteFontFile.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
