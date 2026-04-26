package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CanonicalIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CanonicalIterator {

    // ========== ПОЛЯ ==========
    private static boolean PROGRESS;
    private static boolean SKIP_ZEROS;
    private final com.ibm.icu.text.Normalizer2 nfd;
    private final com.ibm.icu.impl.Normalizer2Impl nfcImpl;
    private java.lang.String source;
    private boolean done;
    private java.lang.String[][] pieces;
    private int[] current;
    private transient java.lang.StringBuilder buffer;
    private static final java.util.Set SET_WITH_NULL_STRING;

    // ========== МЕТОДЫ ==========

    public CanonicalIterator(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.Norm2AllModes.getNFCInstance, com.ibm.icu.impl.Normalizer2Impl.ensureCanonIterData, com.ibm.icu.text.CanonicalIterator.setSource
        // Доступ к полям: com.ibm.icu.text.CanonicalIterator.buffer, com.ibm.icu.impl.Norm2AllModes.decomp, com.ibm.icu.text.CanonicalIterator.nfd, com.ibm.icu.impl.Norm2AllModes.impl, com.ibm.icu.text.CanonicalIterator.nfcImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.CanonicalIterator.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reset() {
        // Байткод инструкций: 20
        // Доступ к полям: com.ibm.icu.text.CanonicalIterator.done, com.ibm.icu.text.CanonicalIterator.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String next() {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.StringBuilder.setLength, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.CanonicalIterator.done, com.ibm.icu.text.CanonicalIterator.buffer, com.ibm.icu.text.CanonicalIterator.pieces, com.ibm.icu.text.CanonicalIterator.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSource(java.lang.String arg0) {
        // Байткод инструкций: 123
        // Строковые константы: "", "SEGMENT"
        // Вызовы методов: com.ibm.icu.text.Normalizer2.normalize, java.lang.String.length, java.util.ArrayList.<init>, com.ibm.icu.text.UTF16.findOffsetFromCodePoint, java.lang.String.codePointAt и другие...
        // Доступ к полям: com.ibm.icu.text.CanonicalIterator.nfd, com.ibm.icu.text.CanonicalIterator.source, com.ibm.icu.text.CanonicalIterator.done, com.ibm.icu.text.CanonicalIterator.pieces, com.ibm.icu.text.CanonicalIterator.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void permute(java.lang.String arg0, boolean arg1, java.util.Set arg2) {
        // Байткод инструкций: 97
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.countCodePoint, java.util.Set.add, java.util.HashSet.<init>, com.ibm.icu.text.UTF16.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String[] getEquivalents(java.lang.String arg0) {
        // Байткод инструкций: 93
        // Строковые константы: "Adding Permutation: ", "-Skipping Permutation: "
        // Вызовы методов: java.util.HashSet.<init>, com.ibm.icu.text.CanonicalIterator.getEquivalents2, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.text.CanonicalIterator.SKIP_ZEROS, com.ibm.icu.text.CanonicalIterator.PROGRESS, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Set getEquivalents2(java.lang.String arg0) {
        // Байткод инструкций: 122
        // Строковые константы: "Adding: "
        // Вызовы методов: java.util.HashSet.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.CanonicalIterator.PROGRESS, java.lang.System.out, com.ibm.icu.text.CanonicalIterator.nfcImpl, com.ibm.icu.text.UnicodeSetIterator.codepoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Set extract(int arg0, java.lang.String arg1, int arg2, java.lang.StringBuffer arg3) {
        // Байткод инструкций: 176
        // Строковые константы: " extract: ", ", ", "  matches: " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.UTF16.valueOf, com.ibm.icu.impl.Utility.hex, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.text.CanonicalIterator.PROGRESS, java.lang.System.out, com.ibm.icu.text.CanonicalIterator.nfcImpl, com.ibm.icu.text.CanonicalIterator.SET_WITH_NULL_STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
