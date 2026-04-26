package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralRanges$Matrix.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class PluralRanges$Matrix implements java.lang.Comparable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private byte[] data;

    // ========== МЕТОДЫ ==========

    PluralRanges$Matrix() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.COUNT, com.ibm.icu.text.PluralRanges$Matrix.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void set(com.ibm.icu.impl.StandardPlural arg0, com.ibm.icu.impl.StandardPlural arg1, com.ibm.icu.impl.StandardPlural arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal
        // Доступ к полям: com.ibm.icu.text.PluralRanges$Matrix.data, com.ibm.icu.impl.StandardPlural.COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setIfNew(com.ibm.icu.impl.StandardPlural arg0, com.ibm.icu.impl.StandardPlural arg1, com.ibm.icu.impl.StandardPlural arg2) {
        // Байткод инструкций: 58
        // Строковые константы: "Previously set value for <", ", ", ", " и еще 1
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.List.get, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRanges$Matrix.data, com.ibm.icu.impl.StandardPlural.COUNT, com.ibm.icu.impl.StandardPlural.VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.impl.StandardPlural get(com.ibm.icu.impl.StandardPlural arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, java.util.List.get
        // Доступ к полям: com.ibm.icu.text.PluralRanges$Matrix.data, com.ibm.icu.impl.StandardPlural.COUNT, com.ibm.icu.impl.StandardPlural.VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.StandardPlural endSame(com.ibm.icu.impl.StandardPlural arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRanges$Matrix.get
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.StandardPlural startSame(com.ibm.icu.impl.StandardPlural arg0, java.util.EnumSet arg1, com.ibm.icu.util.Output arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Boolean.valueOf, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRanges$Matrix.get и другие...
        // Доступ к полям: com.ibm.icu.util.Output.value, com.ibm.icu.impl.StandardPlural.VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 24
        // Доступ к полям: com.ibm.icu.text.PluralRanges$Matrix.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(com.ibm.icu.text.PluralRanges$Matrix arg0) {
        // Байткод инструкций: 28
        // Доступ к полям: com.ibm.icu.text.PluralRanges$Matrix.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.PluralRanges$Matrix clone() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.<init>, [B.clone
        // Доступ к полям: com.ibm.icu.text.PluralRanges$Matrix.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 70
        // Строковые константы: " & ", " ? ", ";\n"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.StandardPlural.values, com.ibm.icu.text.PluralRanges$Matrix.get, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
