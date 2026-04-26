package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RBBISetBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RBBISetBuilder {

    // ========== ПОЛЯ ==========
    com.ibm.icu.text.RBBIRuleBuilder fRB;
    com.ibm.icu.text.RBBISetBuilder$RangeDescriptor fRangeList;
    com.ibm.icu.impl.Trie2Writable fTrie;
    com.ibm.icu.impl.Trie2_16 fFrozenTrie;
    int fGroupCount;
    boolean fSawBOF;
    static final int DICT_BIT = 16384;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    RBBISetBuilder(com.ibm.icu.text.RBBIRuleBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.RBBISetBuilder.fRB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void buildRanges() {
        // Байткод инструкций: 262
        // Строковые константы: "usets", "range", "eof" и еще 3
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.String.indexOf, com.ibm.icu.text.RBBISetBuilder.printSets, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.RBBISetBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fDebugEnv, com.ibm.icu.text.RBBISetBuilder.fRangeList, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fStartChar, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fEndChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void buildTrie() {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.<init>, com.ibm.icu.impl.Trie2Writable.setRange
        // Доступ к полям: com.ibm.icu.text.RBBISetBuilder.fTrie, com.ibm.icu.text.RBBISetBuilder.fRangeList, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fStartChar, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fEndChar, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fNum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void mergeCategories(com.ibm.icu.text.RBBIRuleBuilder$IntPair arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RBBISetBuilder.$assertionsDisabled, com.ibm.icu.text.RBBIRuleBuilder$IntPair.first, com.ibm.icu.text.RBBIRuleBuilder$IntPair.second, com.ibm.icu.text.RBBISetBuilder.fRangeList, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fNum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getTrieSize() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.toTrie2_16, com.ibm.icu.impl.Trie2_16.getSerializedLength
        // Доступ к полям: com.ibm.icu.text.RBBISetBuilder.fFrozenTrie, com.ibm.icu.text.RBBISetBuilder.fTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void serializeTrie(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.Trie2Writable.toTrie2_16, com.ibm.icu.impl.Trie2_16.serialize
        // Доступ к полям: com.ibm.icu.text.RBBISetBuilder.fFrozenTrie, com.ibm.icu.text.RBBISetBuilder.fTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addValToSets(java.util.List arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.RBBISetBuilder.addValToSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addValToSet(com.ibm.icu.text.RBBINode arg0, int arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.text.RBBINode.<init>
        // Доступ к полям: com.ibm.icu.text.RBBINode.fVal, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fParent, com.ibm.icu.text.RBBINode.fRightChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getNumCharCategories() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.RBBISetBuilder.fGroupCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean sawBOF() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RBBISetBuilder.fSawBOF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int getFirstChar(int arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: com.ibm.icu.text.RBBISetBuilder.fRangeList, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fNum, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fStartChar, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void printRanges() {
        // Байткод инструкций: 82
        // Строковые константы: "\n\n Nonoverlapping Ranges ...\n", " ", "   " и еще 4
        // Вызовы методов: java.io.PrintStream.print, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.List.size и другие...
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBISetBuilder.fRangeList, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fNum, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fStartChar, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fEndChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void printRangeGroups() {
        // Байткод инструкций: 141
        // Строковые константы: "\nRanges grouped by Unicode Set...", " ", " " и еще 7
        // Числовые константы: 49151
        // Вызовы методов: java.io.PrintStream.print, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.List.size и другие...
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBISetBuilder.fRangeList, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fNum, com.ibm.icu.text.RBBISetBuilder$RangeDescriptor.fIncludesSets, com.ibm.icu.text.RBBINode.fParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void printSets() {
        // Байткод инструкций: 77
        // Строковые константы: "\n\nUnicode Sets List\n----------...", "anonymous", "  " и еще 3
        // Вызовы методов: java.io.PrintStream.print, java.util.List.size, java.util.List.get, com.ibm.icu.text.RBBINode.printInt, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBISetBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fUSetNodes, com.ibm.icu.text.RBBINode.fParent, com.ibm.icu.text.RBBINode.fType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
