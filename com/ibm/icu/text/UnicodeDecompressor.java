package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UnicodeDecompressor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UnicodeDecompressor implements com.ibm.icu.text.SCSU {

    // ========== ПОЛЯ ==========
    private int fCurrentWindow;
    private int[] fOffsets;
    private int fMode;
    private static final int BUFSIZE = 3;
    private byte[] fBuffer;
    private int fBufferLength;

    // ========== МЕТОДЫ ==========

    public UnicodeDecompressor() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeDecompressor.reset
        // Доступ к полям: com.ibm.icu.text.UnicodeDecompressor.fCurrentWindow, com.ibm.icu.text.UnicodeDecompressor.fOffsets, com.ibm.icu.text.UnicodeDecompressor.fMode, com.ibm.icu.text.UnicodeDecompressor.fBuffer, com.ibm.icu.text.UnicodeDecompressor.fBufferLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String decompress(byte[] arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.UnicodeDecompressor.decompress, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] decompress(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.text.UnicodeDecompressor.<init>, java.lang.Math.max, com.ibm.icu.text.UnicodeDecompressor.decompress, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int decompress(byte[] arg0, int arg1, int arg2, int[] arg3, char[] arg4, int arg5, int arg6) {
        // Байткод инструкций: 681
        // Строковые константы: "charBuffer.length < 2"
        // Числовые константы: 65535, 65536, 55296, 56320, 65536 и еще 1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy, com.ibm.icu.text.UnicodeDecompressor.decompress и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeDecompressor.fBufferLength, com.ibm.icu.text.UnicodeDecompressor.fBuffer, com.ibm.icu.text.UnicodeDecompressor.fMode, com.ibm.icu.text.UnicodeDecompressor.fOffsets, com.ibm.icu.text.UnicodeDecompressor.fCurrentWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset() {
        // Байткод инструкций: 50
        // Числовые константы: 65280
        // Доступ к полям: com.ibm.icu.text.UnicodeDecompressor.fOffsets, com.ibm.icu.text.UnicodeDecompressor.fCurrentWindow, com.ibm.icu.text.UnicodeDecompressor.fMode, com.ibm.icu.text.UnicodeDecompressor.fBufferLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
