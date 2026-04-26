package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CharsetRecog_mbcs.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class CharsetRecog_mbcs extends com.ibm.icu.text.CharsetRecognizer {

    // ========== МЕТОДЫ ==========

    CharsetRecog_mbcs() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.CharsetRecognizer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.String getName();

    int match(com.ibm.icu.text.CharsetDetector arg0, int[] arg1) {
        // Байткод инструкций: 137
        // Числовые константы: 4294967295, 255, 4.0, 90.0, 10.0
        // Вызовы методов: com.ibm.icu.text.CharsetRecog_mbcs$iteratedChar.<init>, com.ibm.icu.text.CharsetRecog_mbcs$iteratedChar.reset, com.ibm.icu.text.CharsetRecog_mbcs.nextChar, java.util.Arrays.binarySearch, java.lang.Math.log и другие...
        // Доступ к полям: com.ibm.icu.text.CharsetRecog_mbcs$iteratedChar.error, com.ibm.icu.text.CharsetRecog_mbcs$iteratedChar.charValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    abstract boolean nextChar(com.ibm.icu.text.CharsetRecog_mbcs$iteratedChar arg0, com.ibm.icu.text.CharsetDetector arg1);

}
