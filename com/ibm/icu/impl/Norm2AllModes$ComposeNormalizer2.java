package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Norm2AllModes$ComposeNormalizer2.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Norm2AllModes$ComposeNormalizer2 extends com.ibm.icu.impl.Norm2AllModes$Normalizer2WithImpl {

    // ========== ПОЛЯ ==========
    private final boolean onlyContiguous;

    // ========== МЕТОДЫ ==========

    public Norm2AllModes$ComposeNormalizer2(com.ibm.icu.impl.Normalizer2Impl arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes$Normalizer2WithImpl.<init>
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.onlyContiguous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void normalize(java.lang.CharSequence arg0, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.Normalizer2Impl.compose
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.impl, com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.onlyContiguous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void normalizeAndAppend(java.lang.CharSequence arg0, boolean arg1, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.composeAndAppend
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.impl, com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.onlyContiguous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isNormalized(java.lang.CharSequence arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.<init>, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.<init>, com.ibm.icu.impl.Normalizer2Impl.compose
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.impl, com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.onlyContiguous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.Normalizer$QuickCheckResult quickCheck(java.lang.CharSequence arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.Normalizer2Impl.composeQuickCheck
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.impl, com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.onlyContiguous, com.ibm.icu.text.Normalizer.MAYBE, com.ibm.icu.text.Normalizer.YES, com.ibm.icu.text.Normalizer.NO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int spanQuickCheckYes(java.lang.CharSequence arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.Normalizer2Impl.composeQuickCheck
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.impl, com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.onlyContiguous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getQuickCheck(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.getNorm16, com.ibm.icu.impl.Normalizer2Impl.getCompQuickCheck
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasBoundaryBefore(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.hasCompBoundaryBefore
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasBoundaryAfter(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.hasCompBoundaryAfter
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.impl, com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.onlyContiguous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInert(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl.isCompInert
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.impl, com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.onlyContiguous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
