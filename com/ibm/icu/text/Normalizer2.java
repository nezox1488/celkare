package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Normalizer2.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Normalizer2 {

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.Normalizer2 getNFCInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.getNFCInstance
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.comp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer2 getNFDInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.getNFCInstance
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.decomp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer2 getNFKCInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.getNFKCInstance
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.comp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer2 getNFKDInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.getNFKCInstance
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.decomp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer2 getNFKCCasefoldInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.getNFKC_CFInstance
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.comp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer2 getInstance(java.io.InputStream arg0, java.lang.String arg1, com.ibm.icu.text.Normalizer2$Mode arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getByteBufferFromInputStreamAndCloseStream, com.ibm.icu.util.ICUUncheckedIOException.<init>, com.ibm.icu.impl.Norm2AllModes.getInstance, com.ibm.icu.text.Normalizer2$Mode.ordinal
        // Доступ к полям: com.ibm.icu.text.Normalizer2$1.$SwitchMap$com$ibm$icu$text$Normalizer2$Mode, com.ibm.icu.impl.Norm2AllModes.comp, com.ibm.icu.impl.Norm2AllModes.decomp, com.ibm.icu.impl.Norm2AllModes.fcd, com.ibm.icu.impl.Norm2AllModes.fcc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String normalize(java.lang.CharSequence arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.text.Normalizer2.spanQuickCheckYes, java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.CharSequence.subSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.StringBuilder normalize(java.lang.CharSequence arg0, java.lang.StringBuilder arg1);

    public abstract java.lang.Appendable normalize(java.lang.CharSequence arg0, java.lang.Appendable arg1);

    public abstract java.lang.StringBuilder normalizeSecondAndAppend(java.lang.StringBuilder arg0, java.lang.CharSequence arg1);

    public abstract java.lang.StringBuilder append(java.lang.StringBuilder arg0, java.lang.CharSequence arg1);

    public abstract java.lang.String getDecomposition(int arg0);

    public java.lang.String getRawDecomposition(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int composePair(int arg0, int arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCombiningClass(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract boolean isNormalized(java.lang.CharSequence arg0);

    public abstract com.ibm.icu.text.Normalizer$QuickCheckResult quickCheck(java.lang.CharSequence arg0);

    public abstract int spanQuickCheckYes(java.lang.CharSequence arg0);

    public abstract boolean hasBoundaryBefore(int arg0);

    public abstract boolean hasBoundaryAfter(int arg0);

    public abstract boolean isInert(int arg0);

    protected Normalizer2() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
