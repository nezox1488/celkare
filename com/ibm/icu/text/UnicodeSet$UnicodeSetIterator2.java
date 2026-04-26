package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UnicodeSet$UnicodeSetIterator2.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class UnicodeSet$UnicodeSetIterator2 implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private int[] sourceList;
    private int len;
    private int item;
    private int current;
    private int limit;
    private java.util.SortedSet sourceStrings;
    private java.util.Iterator stringIterator;
    private char[] buffer;

    // ========== МЕТОДЫ ==========

    UnicodeSet$UnicodeSetIterator2(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSet.access$400, com.ibm.icu.text.UnicodeSet.access$500, java.util.SortedSet.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.len, com.ibm.icu.text.UnicodeSet.strings, com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.sourceStrings, com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.sourceList, com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.item
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Iterator.hasNext
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.sourceList, com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.stringIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String next() {
        // Байткод инструкций: 106
        // Числовые константы: 65535, 65536, 55296, 56320
        // Вызовы методов: java.util.Iterator.next, java.util.SortedSet.iterator, java.lang.String.valueOf и другие...
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.sourceList, com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.stringIterator, com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.current, com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.limit, com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.item
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.UnicodeSet$UnicodeSetIterator2.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
