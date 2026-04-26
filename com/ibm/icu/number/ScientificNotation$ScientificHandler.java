package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/ScientificNotation$ScientificHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ScientificNotation$ScientificHandler implements com.ibm.icu.impl.number.MicroPropsGenerator, com.ibm.icu.impl.number.MultiplierProducer, com.ibm.icu.impl.number.Modifier {

    // ========== ПОЛЯ ==========
    final com.ibm.icu.number.ScientificNotation notation;
    final com.ibm.icu.text.DecimalFormatSymbols symbols;
    final com.ibm.icu.number.ScientificNotation$ScientificModifier[] precomputedMods;
    final com.ibm.icu.impl.number.MicroPropsGenerator parent;
    int exponent;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private ScientificNotation$ScientificHandler(com.ibm.icu.number.ScientificNotation arg0, com.ibm.icu.text.DecimalFormatSymbols arg1, boolean arg2, com.ibm.icu.impl.number.MicroPropsGenerator arg3) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.number.ScientificNotation$ScientificModifier.<init>
        // Доступ к полям: com.ibm.icu.number.ScientificNotation$ScientificHandler.notation, com.ibm.icu.number.ScientificNotation$ScientificHandler.symbols, com.ibm.icu.number.ScientificNotation$ScientificHandler.parent, com.ibm.icu.number.ScientificNotation$ScientificHandler.precomputedMods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.number.MicroProps processQuantity(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 110
        // Вызовы методов: com.ibm.icu.impl.number.MicroPropsGenerator.processQuantity, java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity.isInfinite, com.ibm.icu.impl.number.DecimalQuantity.isNaN, com.ibm.icu.impl.number.DecimalQuantity.isZeroish и другие...
        // Доступ к полям: com.ibm.icu.number.ScientificNotation$ScientificHandler.parent, com.ibm.icu.number.ScientificNotation$ScientificHandler.$assertionsDisabled, com.ibm.icu.impl.number.MicroProps.rounder, com.ibm.icu.impl.number.ConstantAffixModifier.EMPTY, com.ibm.icu.impl.number.MicroProps.modInner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMultiplier(int arg0) {
        // Байткод инструкций: 36
        // Доступ к полям: com.ibm.icu.number.ScientificNotation$ScientificHandler.notation, com.ibm.icu.number.ScientificNotation.engineeringInterval, com.ibm.icu.number.ScientificNotation.requireMinInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPrefixLength() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCodePointCount() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isStrong() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsField(java.text.Format$Field arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.number.ScientificNotation$ScientificHandler.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.number.Modifier$Parameters getParameters() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.number.ScientificNotation$ScientificHandler.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean semanticallyEquivalent(com.ibm.icu.impl.number.Modifier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.number.ScientificNotation$ScientificHandler.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int apply(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.number.ScientificNotation$ScientificHandler.doApply
        // Доступ к полям: com.ibm.icu.number.ScientificNotation$ScientificHandler.exponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int doApply(int arg0, com.ibm.icu.impl.FormattedStringBuilder arg1, int arg2) {
        // Байткод инструкций: 94
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getExponentSeparator, com.ibm.icu.impl.FormattedStringBuilder.insert, com.ibm.icu.text.DecimalFormatSymbols.getMinusSignString, com.ibm.icu.text.DecimalFormatSymbols.getPlusSignString, java.lang.Math.abs и другие...
        // Доступ к полям: com.ibm.icu.number.ScientificNotation$ScientificHandler.symbols, com.ibm.icu.text.NumberFormat$Field.EXPONENT_SYMBOL, com.ibm.icu.number.ScientificNotation$ScientificHandler.notation, com.ibm.icu.number.ScientificNotation.exponentSignDisplay, com.ibm.icu.number.NumberFormatter$SignDisplay.NEVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    ScientificNotation$ScientificHandler(com.ibm.icu.number.ScientificNotation arg0, com.ibm.icu.text.DecimalFormatSymbols arg1, boolean arg2, com.ibm.icu.impl.number.MicroPropsGenerator arg3, com.ibm.icu.number.ScientificNotation$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.number.ScientificNotation$ScientificHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$100(com.ibm.icu.number.ScientificNotation$ScientificHandler arg0, int arg1, com.ibm.icu.impl.FormattedStringBuilder arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.ScientificNotation$ScientificHandler.doApply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
