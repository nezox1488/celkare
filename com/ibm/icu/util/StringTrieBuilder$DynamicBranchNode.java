package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/StringTrieBuilder$DynamicBranchNode.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class StringTrieBuilder$DynamicBranchNode extends com.ibm.icu.util.StringTrieBuilder$ValueNode {

    // ========== ПОЛЯ ==========
    private java.lang.StringBuilder chars;
    private java.util.ArrayList equal;

    // ========== МЕТОДЫ ==========

    public StringTrieBuilder$DynamicBranchNode() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$ValueNode.<init>, java.lang.StringBuilder.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.chars, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.equal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(char arg0, com.ibm.icu.util.StringTrieBuilder$Node arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.find, java.lang.StringBuilder.insert, java.util.ArrayList.add
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.chars, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.equal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.StringTrieBuilder$Node add(com.ibm.icu.util.StringTrieBuilder arg0, java.lang.CharSequence arg1, int arg2, int arg3) {
        // Байткод инструкций: 74
        // Строковые константы: "Duplicate string."
        // Вызовы методов: java.lang.CharSequence.length, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.setValue, java.lang.CharSequence.charAt, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.find и другие...
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.hasValue, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.chars, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.equal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.StringTrieBuilder$Node register(com.ibm.icu.util.StringTrieBuilder arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.StringBuilder.length, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.register, com.ibm.icu.util.StringTrieBuilder$BranchHeadNode.<init>, com.ibm.icu.util.StringTrieBuilder.matchNodesCanHaveValues, com.ibm.icu.util.StringTrieBuilder$BranchHeadNode.setValue
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.chars, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.hasValue, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.util.StringTrieBuilder$Node register(com.ibm.icu.util.StringTrieBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 79
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder.getMaxBranchLinearSubNodeLength, java.lang.StringBuilder.charAt, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.register, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.<init>, com.ibm.icu.util.StringTrieBuilder.access$200 и другие...
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.chars, com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.equal, com.ibm.icu.util.StringTrieBuilder$ValueNode.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int find(char arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.charAt
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$DynamicBranchNode.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
