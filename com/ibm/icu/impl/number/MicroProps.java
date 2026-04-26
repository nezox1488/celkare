package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/MicroProps.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MicroProps implements java.lang.Cloneable, com.ibm.icu.impl.number.MicroPropsGenerator {

    // ========== ПОЛЯ ==========
    public com.ibm.icu.number.NumberFormatter$SignDisplay sign;
    public com.ibm.icu.text.DecimalFormatSymbols symbols;
    public java.lang.String nsName;
    public com.ibm.icu.impl.number.Padder padding;
    public com.ibm.icu.number.NumberFormatter$DecimalSeparatorDisplay decimal;
    public com.ibm.icu.number.IntegerWidth integerWidth;
    public com.ibm.icu.impl.number.Modifier modOuter;
    public com.ibm.icu.impl.number.Modifier modMiddle;
    public com.ibm.icu.impl.number.Modifier modInner;
    public com.ibm.icu.number.Precision rounder;
    public com.ibm.icu.impl.number.Grouper grouping;
    public boolean useCurrency;
    private final boolean immutable;
    private volatile boolean exhausted;

    // ========== МЕТОДЫ ==========

    public MicroProps(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MicroProps.immutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.number.MicroProps processQuantity(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Cannot re-use a mutable MicroP..."
        // Вызовы методов: com.ibm.icu.impl.number.MicroProps.clone, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MicroProps.immutable, com.ibm.icu.impl.number.MicroProps.exhausted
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

}
