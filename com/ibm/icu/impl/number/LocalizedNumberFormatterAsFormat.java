package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/LocalizedNumberFormatterAsFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LocalizedNumberFormatterAsFormat extends java.text.Format {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final transient com.ibm.icu.number.LocalizedNumberFormatter formatter;
    private final transient com.ibm.icu.util.ULocale locale;

    // ========== МЕТОДЫ ==========

    public LocalizedNumberFormatterAsFormat(com.ibm.icu.number.LocalizedNumberFormatter arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.text.Format.<init>
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.formatter, com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.number.LocalizedNumberFormatter.format, java.text.FieldPosition.setBeginIndex, java.text.FieldPosition.setEndIndex, com.ibm.icu.number.FormattedNumber.nextFieldPosition
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.AttributedCharacterIterator formatToCharacterIterator(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.number.LocalizedNumberFormatter.format, com.ibm.icu.number.FormattedNumber.toCharacterIterator
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.LocalizedNumberFormatter getNumberFormatter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.hashCode
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.getNumberFormatter, com.ibm.icu.number.LocalizedNumberFormatter.equals
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat$Proxy.<init>, com.ibm.icu.util.ULocale.toLanguageTag, com.ibm.icu.number.LocalizedNumberFormatter.toSkeleton
        // Доступ к полям: com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.locale, com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat$Proxy.languageTag, com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.formatter, com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat$Proxy.skeleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
