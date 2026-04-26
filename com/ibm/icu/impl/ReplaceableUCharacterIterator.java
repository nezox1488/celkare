package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ReplaceableUCharacterIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ReplaceableUCharacterIterator extends com.ibm.icu.text.UCharacterIterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.Replaceable replaceable;
    private int currentIndex;

    // ========== МЕТОДЫ ==========

    public ReplaceableUCharacterIterator(com.ibm.icu.text.Replaceable arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.replaceable, com.ibm.icu.impl.ReplaceableUCharacterIterator.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReplaceableUCharacterIterator(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.<init>, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.ReplaceableString.<init>
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.replaceable, com.ibm.icu.impl.ReplaceableUCharacterIterator.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReplaceableUCharacterIterator(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.<init>, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.ReplaceableString.<init>
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.replaceable, com.ibm.icu.impl.ReplaceableUCharacterIterator.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int current() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, com.ibm.icu.text.Replaceable.charAt
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.currentIndex, com.ibm.icu.impl.ReplaceableUCharacterIterator.replaceable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int currentCodePoint() {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.impl.ReplaceableUCharacterIterator.current, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.impl.ReplaceableUCharacterIterator.next, com.ibm.icu.impl.ReplaceableUCharacterIterator.previous, com.ibm.icu.text.UTF16.isTrailSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLength() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.Replaceable.length
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.replaceable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int next() {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, com.ibm.icu.text.Replaceable.charAt
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.currentIndex, com.ibm.icu.impl.ReplaceableUCharacterIterator.replaceable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previous() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.Replaceable.charAt
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.currentIndex, com.ibm.icu.impl.ReplaceableUCharacterIterator.replaceable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIndex(int arg0) throws java.lang.IndexOutOfBoundsException {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.replaceable, com.ibm.icu.impl.ReplaceableUCharacterIterator.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getText(char[] arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, java.lang.Integer.toString, java.lang.IndexOutOfBoundsException.<init>, com.ibm.icu.text.Replaceable.getChars
        // Доступ к полям: com.ibm.icu.impl.ReplaceableUCharacterIterator.replaceable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
