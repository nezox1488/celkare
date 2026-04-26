package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TextTrieMap$Node.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TextTrieMap$Node {

    // ========== ПОЛЯ ==========
    private char[] _text;
    private java.util.List _values;
    private java.util.List _children;
    final com.ibm.icu.impl.TextTrieMap this$0;

    // ========== МЕТОДЫ ==========

    private TextTrieMap$Node(com.ibm.icu.impl.TextTrieMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private TextTrieMap$Node(com.ibm.icu.impl.TextTrieMap arg0, char[] arg1, java.util.List arg2, java.util.List arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node.this$0, com.ibm.icu.impl.TextTrieMap$Node._text, com.ibm.icu.impl.TextTrieMap$Node._values, com.ibm.icu.impl.TextTrieMap$Node._children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int charCount() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node._text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Iterator values() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.iterator
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node._values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(com.ibm.icu.impl.TextTrieMap$CharIterator arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.TextTrieMap$CharIterator.hasNext, com.ibm.icu.impl.TextTrieMap$CharIterator.next, java.lang.StringBuilder.append, com.ibm.icu.impl.TextTrieMap.access$200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.TextTrieMap$Node findMatch(com.ibm.icu.impl.TextTrieMap$CharIterator arg0, com.ibm.icu.impl.TextTrieMap$Output arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$CharIterator.hasNext, com.ibm.icu.impl.TextTrieMap$CharIterator.next, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node._children, com.ibm.icu.impl.TextTrieMap$Output.partialMatch, com.ibm.icu.impl.TextTrieMap$Node._text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putLeadCodePoints(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.lang.UCharacter.isHighSurrogate, com.ibm.icu.text.UnicodeSet.add и другие...
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node._children, com.ibm.icu.impl.TextTrieMap$Node._text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void add(char[] arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 125
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$Node.addValue, java.util.LinkedList.<init>, com.ibm.icu.impl.TextTrieMap.access$300, com.ibm.icu.impl.TextTrieMap$Node.<init>, java.util.List.add и другие...
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node._values, com.ibm.icu.impl.TextTrieMap$Node._children, com.ibm.icu.impl.TextTrieMap$Node.this$0, com.ibm.icu.impl.TextTrieMap$Node._text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean matchFollowing(com.ibm.icu.impl.TextTrieMap$CharIterator arg0, com.ibm.icu.impl.TextTrieMap$Output arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$CharIterator.hasNext, com.ibm.icu.impl.TextTrieMap$CharIterator.next, java.lang.Character.charValue
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node._text, com.ibm.icu.impl.TextTrieMap$Output.partialMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int lenMatches(char[] arg0, int arg1) {
        // Байткод инструкций: 41
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node._text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void split(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.access$300, com.ibm.icu.impl.TextTrieMap.access$400, com.ibm.icu.impl.TextTrieMap$Node.<init>, java.util.LinkedList.<init>, java.util.List.add
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Node._text, com.ibm.icu.impl.TextTrieMap$Node.this$0, com.ibm.icu.impl.TextTrieMap$Node._values, com.ibm.icu.impl.TextTrieMap$Node._children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List addValue(java.util.List arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.LinkedList.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TextTrieMap$Node(com.ibm.icu.impl.TextTrieMap arg0, com.ibm.icu.impl.TextTrieMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$Node.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
