package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/CompactNotation$CompactHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class CompactNotation$CompactHandler implements com.ibm.icu.impl.number.MicroPropsGenerator {

    // ========== ПОЛЯ ==========
    final com.ibm.icu.text.PluralRules rules;
    final com.ibm.icu.impl.number.MicroPropsGenerator parent;
    final java.util.Map precomputedMods;
    final com.ibm.icu.impl.number.CompactData data;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private CompactNotation$CompactHandler(com.ibm.icu.number.CompactNotation arg0, com.ibm.icu.util.ULocale arg1, java.lang.String arg2, com.ibm.icu.impl.number.CompactData$CompactType arg3, com.ibm.icu.text.PluralRules arg4, com.ibm.icu.impl.number.MutablePatternModifier arg5, com.ibm.icu.impl.number.MicroPropsGenerator arg6) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.number.CompactData.<init>, com.ibm.icu.impl.number.CompactData.populate, java.util.HashMap.<init>, com.ibm.icu.number.CompactNotation$CompactHandler.precomputeAllModifiers
        // Доступ к полям: com.ibm.icu.number.CompactNotation$CompactHandler.rules, com.ibm.icu.number.CompactNotation$CompactHandler.parent, com.ibm.icu.number.CompactNotation$CompactHandler.data, com.ibm.icu.number.CompactNotation.compactStyle, com.ibm.icu.number.CompactNotation.compactCustomData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void precomputeAllModifiers(com.ibm.icu.impl.number.MutablePatternModifier arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.HashSet.<init>, com.ibm.icu.impl.number.CompactData.getUniquePatterns, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.number.CompactNotation$CompactHandler.data, com.ibm.icu.text.NumberFormat$Field.COMPACT, com.ibm.icu.number.CompactNotation$CompactHandler.precomputedMods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.number.MicroProps processQuantity(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: com.ibm.icu.impl.number.MicroPropsGenerator.processQuantity, java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity.isZeroish, com.ibm.icu.number.Precision.apply, com.ibm.icu.number.Precision.chooseMultiplierAndApply и другие...
        // Доступ к полям: com.ibm.icu.number.CompactNotation$CompactHandler.parent, com.ibm.icu.number.CompactNotation$CompactHandler.$assertionsDisabled, com.ibm.icu.impl.number.MicroProps.rounder, com.ibm.icu.number.CompactNotation$CompactHandler.data, com.ibm.icu.number.CompactNotation$CompactHandler.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CompactNotation$CompactHandler(com.ibm.icu.number.CompactNotation arg0, com.ibm.icu.util.ULocale arg1, java.lang.String arg2, com.ibm.icu.impl.number.CompactData$CompactType arg3, com.ibm.icu.text.PluralRules arg4, com.ibm.icu.impl.number.MutablePatternModifier arg5, com.ibm.icu.impl.number.MicroPropsGenerator arg6, com.ibm.icu.number.CompactNotation$1 arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.number.CompactNotation$CompactHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
