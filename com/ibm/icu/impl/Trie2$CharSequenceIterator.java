package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Trie2$CharSequenceIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Trie2$CharSequenceIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private java.lang.CharSequence text;
    private int textLength;
    private int index;
    private com.ibm.icu.impl.Trie2$CharSequenceValues fResults;
    final com.ibm.icu.impl.Trie2 this$0;

    // ========== МЕТОДЫ ==========

    Trie2$CharSequenceIterator(com.ibm.icu.impl.Trie2 arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.Trie2$CharSequenceValues.<init>, java.lang.CharSequence.length, com.ibm.icu.impl.Trie2$CharSequenceIterator.set
        // Доступ к полям: com.ibm.icu.impl.Trie2$CharSequenceIterator.this$0, com.ibm.icu.impl.Trie2$CharSequenceIterator.fResults, com.ibm.icu.impl.Trie2$CharSequenceIterator.text, com.ibm.icu.impl.Trie2$CharSequenceIterator.textLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.ibm.icu.impl.Trie2$CharSequenceIterator.textLength, com.ibm.icu.impl.Trie2$CharSequenceIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.Trie2$CharSequenceIterator.index, com.ibm.icu.impl.Trie2$CharSequenceIterator.textLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.Trie2$CharSequenceIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.Trie2$CharSequenceValues next() {
        // Байткод инструкций: 43
        // Числовые константы: 65536
        // Вызовы методов: java.lang.Character.codePointAt, com.ibm.icu.impl.Trie2.get
        // Доступ к полям: com.ibm.icu.impl.Trie2$CharSequenceIterator.text, com.ibm.icu.impl.Trie2$CharSequenceIterator.index, com.ibm.icu.impl.Trie2$CharSequenceIterator.this$0, com.ibm.icu.impl.Trie2$CharSequenceIterator.fResults, com.ibm.icu.impl.Trie2$CharSequenceValues.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.Trie2$CharSequenceValues previous() {
        // Байткод инструкций: 43
        // Числовые константы: 65536
        // Вызовы методов: java.lang.Character.codePointBefore, com.ibm.icu.impl.Trie2.get
        // Доступ к полям: com.ibm.icu.impl.Trie2$CharSequenceIterator.text, com.ibm.icu.impl.Trie2$CharSequenceIterator.index, com.ibm.icu.impl.Trie2$CharSequenceIterator.this$0, com.ibm.icu.impl.Trie2$CharSequenceIterator.fResults, com.ibm.icu.impl.Trie2$CharSequenceValues.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 5
        // Строковые константы: "Trie2.CharSequenceIterator doe..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Trie2$CharSequenceIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
