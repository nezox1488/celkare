package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TextTrieMap$CharIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TextTrieMap$CharIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private boolean _ignoreCase;
    private java.lang.CharSequence _text;
    private int _nextIdx;
    private int _startIdx;
    private java.lang.Character _remainingChar;

    // ========== МЕТОДЫ ==========

    TextTrieMap$CharIterator(java.lang.CharSequence arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$CharIterator._text, com.ibm.icu.impl.TextTrieMap$CharIterator._startIdx, com.ibm.icu.impl.TextTrieMap$CharIterator._nextIdx, com.ibm.icu.impl.TextTrieMap$CharIterator._ignoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$CharIterator._nextIdx, com.ibm.icu.impl.TextTrieMap$CharIterator._text, com.ibm.icu.impl.TextTrieMap$CharIterator._remainingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Character next() {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointAt, com.ibm.icu.lang.UCharacter.foldCase, java.lang.Character.charCount, java.lang.Character.toChars и другие...
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$CharIterator._nextIdx, com.ibm.icu.impl.TextTrieMap$CharIterator._text, com.ibm.icu.impl.TextTrieMap$CharIterator._remainingChar, com.ibm.icu.impl.TextTrieMap$CharIterator._ignoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 5
        // Строковые константы: "remove() not supproted"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$CharIterator._nextIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int processedLength() {
        // Байткод инструкций: 15
        // Строковые константы: "In the middle of surrogate pai..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$CharIterator._remainingChar, com.ibm.icu.impl.TextTrieMap$CharIterator._nextIdx, com.ibm.icu.impl.TextTrieMap$CharIterator._startIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$CharIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
