package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/DFontDecoder.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class DFontDecoder extends com.sun.javafx.font.FontFileWriter {

    // ========== МЕТОДЫ ==========

    private static native long createCTFont(java.lang.String arg0);

    private static native void releaseCTFont(long arg0);

    private static native int getCTFontFormat(long arg0);

    private static native int[] getCTFontTags(long arg0);

    private static native byte[] getCTFontTable(long arg0, int arg1);

    public DFontDecoder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FontFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void decode(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 169
        // Строковые константы: "Invalid font name", "Failure creating CTFont", "Unsupported Dfont"
        // Числовые константы: 1953658213, 65536, 1330926671
        // Вызовы методов: java.io.IOException.<init>, com.sun.javafx.font.DFontDecoder.createCTFont, com.sun.javafx.font.DFontDecoder.getCTFontFormat, com.sun.javafx.font.DFontDecoder.getCTFontTags, com.sun.javafx.font.DFontDecoder.getCTFontTable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx_font"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
