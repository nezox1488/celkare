package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UCharacterIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class UCharacterIterator implements java.lang.Cloneable, com.ibm.icu.text.UForwardCharacterIterator {

    // ========== МЕТОДЫ ==========

    protected UCharacterIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final com.ibm.icu.text.UCharacterIterator getInstance(com.ibm.icu.text.Replaceable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ReplaceableUCharacterIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.UCharacterIterator getInstance(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ReplaceableUCharacterIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.UCharacterIterator getInstance(char[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.UCharacterIterator getInstance(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.UCharArrayIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.UCharacterIterator getInstance(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ReplaceableUCharacterIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.UCharacterIterator getInstance(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.CharacterIteratorWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.CharacterIterator getCharacterIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.UCharacterIteratorWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int current();

    public int currentCodePoint() {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.current, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UCharacterIterator.next, com.ibm.icu.text.UCharacterIterator.previous, com.ibm.icu.text.UTF16.isTrailSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int getLength();

    public abstract int getIndex();

    public abstract int next();

    public int nextCodePoint() {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.next, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate, java.lang.Character.toCodePoint, com.ibm.icu.text.UCharacterIterator.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int previous();

    public int previousCodePoint() {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.previous, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.Character.toCodePoint, com.ibm.icu.text.UCharacterIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract void setIndex(int arg0);

    public void setToLimit() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getLength, com.ibm.icu.text.UCharacterIterator.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToStart() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int getText(char[] arg0, int arg1);

    public final int getText(char[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getText() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getLength, com.ibm.icu.text.UCharacterIterator.getText, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int moveIndex(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getIndex, com.ibm.icu.text.UCharacterIterator.getLength, java.lang.Math.min, java.lang.Math.max, com.ibm.icu.text.UCharacterIterator.setIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int moveCodePointIndex(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.nextCodePoint, com.ibm.icu.text.UCharacterIterator.previousCodePoint, java.lang.IndexOutOfBoundsException.<init>, com.ibm.icu.text.UCharacterIterator.getIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
