package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/StringTrieBuilder$LinearMatchNode.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class StringTrieBuilder$LinearMatchNode extends com.ibm.icu.util.StringTrieBuilder$ValueNode {

    // ========== ПОЛЯ ==========
    private java.lang.CharSequence strings;
    private int stringOffset;
    private int length;
    private com.ibm.icu.util.StringTrieBuilder$Node next;
    private int hash;

    // ========== МЕТОДЫ ==========

    public StringTrieBuilder$LinearMatchNode(java.lang.CharSequence arg0, int arg1, int arg2, com.ibm.icu.util.StringTrieBuilder$Node arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$ValueNode.<init>
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.strings, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.stringOffset, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.length, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$ValueNode.equals, java.lang.CharSequence.charAt и другие...
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.length, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.next, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.stringOffset, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.StringTrieBuilder$Node add(com.ibm.icu.util.StringTrieBuilder arg0, java.lang.CharSequence arg1, int arg2, int arg3) {
        // Байткод инструкций: 211
        // Строковые константы: "Duplicate string."
        // Вызовы методов: java.lang.CharSequence.length, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.setValue, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.<init>, java.lang.CharSequence.charAt и другие...
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.hasValue, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.stringOffset, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.length, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.strings, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.StringTrieBuilder$Node register(com.ibm.icu.util.StringTrieBuilder arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$Node.register, com.ibm.icu.util.StringTrieBuilder.getMaxLinearMatchLength, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.<init>, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.setHashCode, com.ibm.icu.util.StringTrieBuilder.access$200 и другие...
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.next, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.length, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.stringOffset, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.strings, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.hasValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int markRightEdgesFirst(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$Node.markRightEdgesFirst
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.offset, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void write(com.ibm.icu.util.StringTrieBuilder arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$Node.write, com.ibm.icu.util.StringTrieBuilder.write, com.ibm.icu.util.StringTrieBuilder.getMinLinearMatch, com.ibm.icu.util.StringTrieBuilder.writeValueAndType
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.next, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.stringOffset, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.length, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.hasValue, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setHashCode() {
        // Байткод инструкций: 53
        // Числовые константы: 124151391
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$Node.hashCode, java.lang.CharSequence.charAt и другие...
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.length, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.next, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.hash, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.hasValue, com.ibm.icu.util.StringTrieBuilder$LinearMatchNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
