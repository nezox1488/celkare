package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TextTrieMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TextTrieMap {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.TextTrieMap$Node _root;
    boolean _ignoreCase;

    // ========== МЕТОДЫ ==========

    public TextTrieMap(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.TextTrieMap$Node.<init>
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap._root, com.ibm.icu.impl.TextTrieMap._ignoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.TextTrieMap put(java.lang.CharSequence arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$CharIterator.<init>, com.ibm.icu.impl.TextTrieMap$Node.add
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap._ignoreCase, com.ibm.icu.impl.TextTrieMap._root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator get(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator get(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator get(java.lang.CharSequence arg0, int arg1, com.ibm.icu.impl.TextTrieMap$Output arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$LongestMatchHandler.<init>, com.ibm.icu.impl.TextTrieMap.find, com.ibm.icu.impl.TextTrieMap$LongestMatchHandler.getMatchLength, com.ibm.icu.impl.TextTrieMap$LongestMatchHandler.getMatches
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap$Output.matchLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void find(java.lang.CharSequence arg0, com.ibm.icu.impl.TextTrieMap$ResultHandler arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.find
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void find(java.lang.CharSequence arg0, int arg1, com.ibm.icu.impl.TextTrieMap$ResultHandler arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.find
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void find(java.lang.CharSequence arg0, int arg1, com.ibm.icu.impl.TextTrieMap$ResultHandler arg2, com.ibm.icu.impl.TextTrieMap$Output arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$CharIterator.<init>, com.ibm.icu.impl.TextTrieMap.find
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap._ignoreCase, com.ibm.icu.impl.TextTrieMap._root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void find(com.ibm.icu.impl.TextTrieMap$Node arg0, com.ibm.icu.impl.TextTrieMap$CharIterator arg1, com.ibm.icu.impl.TextTrieMap$ResultHandler arg2, com.ibm.icu.impl.TextTrieMap$Output arg3) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$Node.values, com.ibm.icu.impl.TextTrieMap$CharIterator.processedLength, com.ibm.icu.impl.TextTrieMap$ResultHandler.handlePrefixMatch, com.ibm.icu.impl.TextTrieMap$Node.findMatch, com.ibm.icu.impl.TextTrieMap.find
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putLeadCodePoints(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap$Node.putLeadCodePoints
        // Доступ к полям: com.ibm.icu.impl.TextTrieMap._root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static char[] toCharArray(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static char[] subArray(char[] arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static char[] subArray(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char[] access$200(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.toCharArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char[] access$300(char[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.subArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char[] access$400(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.TextTrieMap.subArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
