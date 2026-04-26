package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/StringTrieBuilder$SplitBranchNode.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class StringTrieBuilder$SplitBranchNode extends com.ibm.icu.util.StringTrieBuilder$BranchNode {

    // ========== ПОЛЯ ==========
    private char unit;
    private com.ibm.icu.util.StringTrieBuilder$Node lessThan;
    private com.ibm.icu.util.StringTrieBuilder$Node greaterOrEqual;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public StringTrieBuilder$SplitBranchNode(char arg0, com.ibm.icu.util.StringTrieBuilder$Node arg1, com.ibm.icu.util.StringTrieBuilder$Node arg2) {
        // Байткод инструкций: 27
        // Числовые константы: 206918985
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$BranchNode.<init>, com.ibm.icu.util.StringTrieBuilder$Node.hashCode
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.hash, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.unit, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.lessThan, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.greaterOrEqual
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$BranchNode.equals
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.unit, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.lessThan, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.greaterOrEqual
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$BranchNode.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int markRightEdgesFirst(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$Node.markRightEdgesFirst
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.offset, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.firstEdgeNumber, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.greaterOrEqual, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.lessThan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void write(com.ibm.icu.util.StringTrieBuilder arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder$Node.getOffset, com.ibm.icu.util.StringTrieBuilder$Node.writeUnlessInsideRightEdge, com.ibm.icu.util.StringTrieBuilder$Node.write, java.lang.AssertionError.<init>, com.ibm.icu.util.StringTrieBuilder.writeDeltaTo
        // Доступ к полям: com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.lessThan, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.firstEdgeNumber, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.greaterOrEqual, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.$assertionsDisabled, com.ibm.icu.util.StringTrieBuilder$SplitBranchNode.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
