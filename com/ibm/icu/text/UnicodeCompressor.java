package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UnicodeCompressor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UnicodeCompressor implements com.ibm.icu.text.SCSU {

    // ========== ПОЛЯ ==========
    private static boolean[] sSingleTagTable;
    private static boolean[] sUnicodeTagTable;
    private int fCurrentWindow;
    private int[] fOffsets;
    private int fMode;
    private int[] fIndexCount;
    private int[] fTimeStamps;
    private int fTimeStamp;

    // ========== МЕТОДЫ ==========

    public UnicodeCompressor() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeCompressor.reset
        // Доступ к полям: com.ibm.icu.text.UnicodeCompressor.fCurrentWindow, com.ibm.icu.text.UnicodeCompressor.fOffsets, com.ibm.icu.text.UnicodeCompressor.fMode, com.ibm.icu.text.UnicodeCompressor.fIndexCount, com.ibm.icu.text.UnicodeCompressor.fTimeStamps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte[] compress(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.toCharArray, java.lang.String.length, com.ibm.icu.text.UnicodeCompressor.compress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] compress(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.UnicodeCompressor.<init>, java.lang.Math.max, com.ibm.icu.text.UnicodeCompressor.compress, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compress(char[] arg0, int arg1, int arg2, int[] arg3, byte[] arg4, int arg5, int arg6) {
        // Байткод инструкций: 919
        // Строковые константы: "byteBuffer.length < 4"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.UnicodeCompressor.inDynamicWindow, com.ibm.icu.text.UnicodeCompressor.isCompressible, com.ibm.icu.text.UnicodeCompressor.findDynamicWindow, com.ibm.icu.text.UnicodeCompressor.findStaticWindow и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeCompressor.fMode, com.ibm.icu.text.UnicodeCompressor.sSingleTagTable, com.ibm.icu.text.UnicodeCompressor.fCurrentWindow, com.ibm.icu.text.UnicodeCompressor.fOffsets, com.ibm.icu.text.UnicodeCompressor.sUnicodeTagTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset() {
        // Байткод инструкций: 78
        // Числовые константы: 65280
        // Доступ к полям: com.ibm.icu.text.UnicodeCompressor.fOffsets, com.ibm.icu.text.UnicodeCompressor.fTimeStamps, com.ibm.icu.text.UnicodeCompressor.fIndexCount, com.ibm.icu.text.UnicodeCompressor.fTimeStamp, com.ibm.icu.text.UnicodeCompressor.fCurrentWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int makeIndex(int arg0) {
        // Байткод инструкций: 93
        // Числовые константы: 65376, 65439, 57344, 65535, 44032
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean inDynamicWindow(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Доступ к полям: com.ibm.icu.text.UnicodeCompressor.fOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean inStaticWindow(int arg0, int arg1) {
        // Байткод инструкций: 18
        // Доступ к полям: com.ibm.icu.text.UnicodeCompressor.sOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isCompressible(int arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 57344
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int findDynamicWindow(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.UnicodeCompressor.inDynamicWindow
        // Доступ к полям: com.ibm.icu.text.UnicodeCompressor.fTimeStamps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int findStaticWindow(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.UnicodeCompressor.inStaticWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getLRDefinedWindow() {
        // Байткод инструкций: 28
        // Числовые константы: 2147483647
        // Доступ к полям: com.ibm.icu.text.UnicodeCompressor.fTimeStamps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
