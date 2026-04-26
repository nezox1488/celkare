package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Normalizer2Impl$ReorderingBuffer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Normalizer2Impl$ReorderingBuffer implements java.lang.Appendable {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.impl.Normalizer2Impl impl;
    private final java.lang.Appendable app;
    private final java.lang.StringBuilder str;
    private final boolean appIsStringBuilder;
    private int reorderStart;
    private int lastCC;
    private int codePointStart;
    private int codePointLimit;

    // ========== МЕТОДЫ ==========

    public Normalizer2Impl$ReorderingBuffer(com.ibm.icu.impl.Normalizer2Impl arg0, java.lang.Appendable arg1, int arg2) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.ensureCapacity, java.lang.StringBuilder.length, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.setIterator, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.previousCC и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.impl, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.app, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.appIsStringBuilder, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int length() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLastCC() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.StringBuilder getStringBuilder() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.impl.Normalizer2Impl$UTF16Plus.equal
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void append(int arg0, int arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.StringBuilder.appendCodePoint, java.lang.StringBuilder.length, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.insert
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(java.lang.CharSequence arg0, int arg1, int arg2, boolean arg3, int arg4, int arg5) {
        // Байткод инструкций: 108
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.append, java.lang.Character.codePointAt, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.insert и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer append(char arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void appendZeroCC(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuilder.appendCodePoint, java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer append(java.lang.CharSequence arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.append, java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer append(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flush() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.Appendable.append, java.lang.StringBuilder.setLength, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.appIsStringBuilder, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.app, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer flushAndAppendZeroCC(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.StringBuilder.length, java.lang.Appendable.append, java.lang.StringBuilder.setLength, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.appIsStringBuilder, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.app, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.setLength
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeSuffix(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.delete
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.lastCC, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void insert(int arg0, int arg1) {
        // Байткод инструкций: 52
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.setIterator, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.skipPrevious, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.previousCC, java.lang.StringBuilder.insert, java.lang.Character.toChars и другие...
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.codePointLimit, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setIterator() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.codePointStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void skipPrevious() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.offsetByCodePoints
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.codePointStart, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.codePointLimit, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int previousCC() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.StringBuilder.codePointBefore, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl.getCCFromYesOrMaybeCP
        // Доступ к полям: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.codePointStart, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.codePointLimit, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.reorderStart, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.str, com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Appendable append(char arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable append(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Normalizer2Impl$ReorderingBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
