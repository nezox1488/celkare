package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/FilteredNormalizer2.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FilteredNormalizer2 extends com.ibm.icu.text.Normalizer2 {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.Normalizer2 norm2;
    private com.ibm.icu.text.UnicodeSet set;

    // ========== МЕТОДЫ ==========

    public FilteredNormalizer2(com.ibm.icu.text.Normalizer2 arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.Normalizer2.<init>
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.norm2, com.ibm.icu.text.FilteredNormalizer2.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.StringBuilder normalize(java.lang.CharSequence arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.setLength, com.ibm.icu.text.FilteredNormalizer2.normalize
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.SIMPLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable normalize(java.lang.CharSequence arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.FilteredNormalizer2.normalize
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.SIMPLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuilder normalizeSecondAndAppend(java.lang.StringBuilder arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.FilteredNormalizer2.normalizeSecondAndAppend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuilder append(java.lang.StringBuilder arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.FilteredNormalizer2.normalizeSecondAndAppend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDecomposition(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.Normalizer2.getDecomposition
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRawDecomposition(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.Normalizer2.getRawDecomposition
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int composePair(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.Normalizer2.composePair
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCombiningClass(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.Normalizer2.getCombiningClass
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isNormalized(java.lang.CharSequence arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.text.UnicodeSet.span, java.lang.CharSequence.subSequence, com.ibm.icu.text.Normalizer2.isNormalized
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.SIMPLE, com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.Normalizer$QuickCheckResult quickCheck(java.lang.CharSequence arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.text.UnicodeSet.span, java.lang.CharSequence.subSequence, com.ibm.icu.text.Normalizer2.quickCheck и другие...
        // Доступ к полям: com.ibm.icu.text.Normalizer.YES, com.ibm.icu.text.UnicodeSet$SpanCondition.SIMPLE, com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int spanQuickCheckYes(java.lang.CharSequence arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.text.UnicodeSet.span, java.lang.CharSequence.subSequence, com.ibm.icu.text.Normalizer2.spanQuickCheckYes
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$SpanCondition.SIMPLE, com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasBoundaryBefore(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.Normalizer2.hasBoundaryBefore
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasBoundaryAfter(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.Normalizer2.hasBoundaryAfter
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInert(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.Normalizer2.isInert
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.Appendable normalize(java.lang.CharSequence arg0, java.lang.Appendable arg1, com.ibm.icu.text.UnicodeSet$SpanCondition arg2) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.CharSequence.length, com.ibm.icu.text.UnicodeSet.span, java.lang.Appendable.append, java.lang.CharSequence.subSequence и другие...
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED, com.ibm.icu.text.UnicodeSet$SpanCondition.SIMPLE, com.ibm.icu.text.FilteredNormalizer2.norm2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder normalizeSecondAndAppend(java.lang.StringBuilder arg0, java.lang.CharSequence arg1, boolean arg2) {
        // Байткод инструкций: 126
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.length, com.ibm.icu.text.FilteredNormalizer2.normalize, java.lang.StringBuilder.append, com.ibm.icu.text.UnicodeSet.span и другие...
        // Доступ к полям: com.ibm.icu.text.FilteredNormalizer2.set, com.ibm.icu.text.UnicodeSet$SpanCondition.SIMPLE, com.ibm.icu.text.FilteredNormalizer2.norm2, com.ibm.icu.text.UnicodeSet$SpanCondition.NOT_CONTAINED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
