package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CharsetRecognizer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class CharsetRecognizer {

    // ========== МЕТОДЫ ==========

    CharsetRecognizer() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.lang.String getName();

    public java.lang.String getLanguage() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.ibm.icu.text.CharsetMatch match(com.ibm.icu.text.CharsetDetector arg0);

}
