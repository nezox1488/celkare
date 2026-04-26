package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/FormattedNumber.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FormattedNumber implements com.ibm.icu.text.FormattedValue {

    // ========== ПОЛЯ ==========
    final com.ibm.icu.impl.FormattedStringBuilder string;
    final com.ibm.icu.impl.number.DecimalQuantity field69;

    // ========== МЕТОДЫ ==========

    FormattedNumber(com.ibm.icu.impl.FormattedStringBuilder arg0, com.ibm.icu.impl.number.DecimalQuantity arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string, com.ibm.icu.number.FormattedNumber.fq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.toString
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int length() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.length
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.charAt
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.subString
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable appendTo(java.lang.Appendable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.Utility.appendTo
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean nextPosition(com.ibm.icu.text.ConstrainedFieldPosition arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.FormattedValueStringBuilderImpl.nextPosition
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.text.AttributedCharacterIterator toCharacterIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.FormattedValueStringBuilderImpl.toCharacterIterator
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean nextFieldPosition(java.text.FieldPosition arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.populateUFieldPosition, com.ibm.icu.impl.FormattedValueStringBuilderImpl.nextFieldPosition
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.fq, com.ibm.icu.number.FormattedNumber.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.math.BigDecimal toBigDecimal() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.toBigDecimal
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.fq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRules$IFixedDecimal getFixedDecimal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.fq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.toCharArray, java.util.Arrays.hashCode, com.ibm.icu.impl.FormattedStringBuilder.toFieldArray, com.ibm.icu.impl.number.DecimalQuantity.toBigDecimal, java.math.BigDecimal.hashCode
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string, com.ibm.icu.number.FormattedNumber.fq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.toCharArray, java.util.Arrays.equals, com.ibm.icu.impl.FormattedStringBuilder.toFieldArray, com.ibm.icu.impl.number.DecimalQuantity.toBigDecimal, java.math.BigDecimal.equals
        // Доступ к полям: com.ibm.icu.number.FormattedNumber.string, com.ibm.icu.number.FormattedNumber.fq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
