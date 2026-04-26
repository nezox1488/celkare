package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/ScientificNotation.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ScientificNotation extends com.ibm.icu.number.Notation implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    int engineeringInterval;
    boolean requireMinInt;
    int minExponentDigits;
    com.ibm.icu.number.NumberFormatter$SignDisplay exponentSignDisplay;

    // ========== МЕТОДЫ ==========

    ScientificNotation(int arg0, boolean arg1, int arg2, com.ibm.icu.number.NumberFormatter$SignDisplay arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.number.Notation.<init>
        // Доступ к полям: com.ibm.icu.number.ScientificNotation.engineeringInterval, com.ibm.icu.number.ScientificNotation.requireMinInt, com.ibm.icu.number.ScientificNotation.minExponentDigits, com.ibm.icu.number.ScientificNotation.exponentSignDisplay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.number.ScientificNotation withMinExponentDigits(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Integer digits must be between..."
        // Вызовы методов: com.ibm.icu.number.ScientificNotation.clone, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.number.ScientificNotation.minExponentDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.ScientificNotation withExponentSignDisplay(com.ibm.icu.number.NumberFormatter$SignDisplay arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.number.ScientificNotation.clone
        // Доступ к полям: com.ibm.icu.number.ScientificNotation.exponentSignDisplay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.clone, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.number.MicroPropsGenerator withLocaleData(com.ibm.icu.text.DecimalFormatSymbols arg0, boolean arg1, com.ibm.icu.impl.number.MicroPropsGenerator arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.number.ScientificNotation$ScientificHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
