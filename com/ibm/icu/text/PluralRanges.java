package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralRanges.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class PluralRanges implements com.ibm.icu.util.Freezable, java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private volatile boolean isFrozen;
    private com.ibm.icu.text.PluralRanges$Matrix matrix;
    private boolean[] explicit;

    // ========== МЕТОДЫ ==========

    public PluralRanges() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.PluralRanges$Matrix.<init>
        // Доступ к полям: com.ibm.icu.text.PluralRanges.matrix, com.ibm.icu.impl.StandardPlural.COUNT, com.ibm.icu.text.PluralRanges.explicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(com.ibm.icu.impl.StandardPlural arg0, com.ibm.icu.impl.StandardPlural arg1, com.ibm.icu.impl.StandardPlural arg2) {
        // Байткод инструкций: 131
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, com.ibm.icu.impl.StandardPlural.ordinal, com.ibm.icu.impl.StandardPlural.values, com.ibm.icu.text.PluralRanges$Matrix.setIfNew и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRanges.isFrozen, com.ibm.icu.text.PluralRanges.explicit, com.ibm.icu.text.PluralRanges.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.StandardPlural get(com.ibm.icu.impl.StandardPlural arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.get
        // Доступ к полям: com.ibm.icu.text.PluralRanges.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isExplicit(com.ibm.icu.impl.StandardPlural arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.get
        // Доступ к полям: com.ibm.icu.text.PluralRanges.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isExplicitlySet(com.ibm.icu.impl.StandardPlural arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal
        // Доступ к полям: com.ibm.icu.text.PluralRanges.explicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.equals, java.util.Arrays.equals
        // Доступ к полям: com.ibm.icu.text.PluralRanges.matrix, com.ibm.icu.text.PluralRanges.explicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.hashCode
        // Доступ к полям: com.ibm.icu.text.PluralRanges.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(com.ibm.icu.text.PluralRanges arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.compareTo
        // Доступ к полям: com.ibm.icu.text.PluralRanges.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRanges.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.PluralRanges freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.PluralRanges.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRanges cloneAsThawed() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.PluralRanges.<init>, [Z.clone, com.ibm.icu.text.PluralRanges$Matrix.clone
        // Доступ к полям: com.ibm.icu.text.PluralRanges.explicit, com.ibm.icu.text.PluralRanges.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.PluralRanges$Matrix.toString
        // Доступ к полям: com.ibm.icu.text.PluralRanges.matrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.PluralRanges.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.PluralRanges.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRanges.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
