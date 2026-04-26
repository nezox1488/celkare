package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BidiWriter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class BidiWriter {

    // ========== ПОЛЯ ==========
    static final char LRM_CHAR = 8206;
    static final char RLM_CHAR = 8207;
    static final int MASK_R_AL = 8194;

    // ========== МЕТОДЫ ==========

    BidiWriter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean IsCombining(int arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String doWriteForward(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: java.lang.String.length, java.lang.StringBuffer.<init>, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.lang.UCharacter.getMirror и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String doWriteForward(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.<init>, com.ibm.icu.text.BidiWriter.doWriteForward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String writeReverse(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.String.length, java.lang.StringBuffer.<init>, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UTF16.getCharCount, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String doWriteReverse(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.<init>, com.ibm.icu.text.BidiWriter.writeReverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String writeReordered(com.ibm.icu.text.Bidi arg0, int arg1) {
        // Байткод инструкций: 480
        // Вызовы методов: com.ibm.icu.text.Bidi.countRuns, java.lang.StringBuilder.<init>, com.ibm.icu.text.Bidi.getVisualRun, com.ibm.icu.text.BidiRun.isEvenRun, com.ibm.icu.text.BidiWriter.doWriteForward и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.text, com.ibm.icu.text.Bidi.reorderingOptions, com.ibm.icu.text.Bidi.reorderingMode, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.BidiRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
