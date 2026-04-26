package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/Precision$SignificantRounderImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class Precision$SignificantRounderImpl extends com.ibm.icu.number.Precision {

    // ========== ПОЛЯ ==========
    final int minSig;
    final int maxSig;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Precision$SignificantRounderImpl(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.number.Precision.<init>
        // Доступ к полям: com.ibm.icu.number.Precision$SignificantRounderImpl.minSig, com.ibm.icu.number.Precision$SignificantRounderImpl.maxSig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void apply(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.number.Precision.access$200, com.ibm.icu.impl.number.DecimalQuantity.roundToMagnitude, com.ibm.icu.number.Precision.access$300, java.lang.Math.max, com.ibm.icu.impl.number.DecimalQuantity.setMinFraction
        // Доступ к полям: com.ibm.icu.number.Precision$SignificantRounderImpl.maxSig, com.ibm.icu.number.Precision$SignificantRounderImpl.mathContext, com.ibm.icu.number.Precision$SignificantRounderImpl.minSig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void apply(com.ibm.icu.impl.number.DecimalQuantity arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity.isZeroish, java.lang.AssertionError.<init>, com.ibm.icu.impl.number.DecimalQuantity.setMinFraction
        // Доступ к полям: com.ibm.icu.number.Precision$SignificantRounderImpl.$assertionsDisabled, com.ibm.icu.number.Precision$SignificantRounderImpl.minSig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
