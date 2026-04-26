package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RBBITableBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RBBITableBuilder {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.RBBIRuleBuilder fRB;
    private int fRootIx;
    private java.util.List fDStates;
    private java.util.List fSafeTable;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    RBBITableBuilder(com.ibm.icu.text.RBBIRuleBuilder arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRootIx, com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBITableBuilder.fDStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void buildForwardTable() {
        // Байткод инструкций: 237
        // Строковые константы: "ftree", "Parse tree after flattening va...", "stree" и еще 3
        // Вызовы методов: com.ibm.icu.text.RBBINode.flattenVariables, java.lang.String.indexOf, java.io.PrintStream.println, com.ibm.icu.text.RBBINode.printTree, com.ibm.icu.text.RBBISetBuilder.sawBOF и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fTreeRoots, com.ibm.icu.text.RBBITableBuilder.fRootIx, com.ibm.icu.text.RBBIRuleBuilder.fDebugEnv, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void calcNullable(com.ibm.icu.text.RBBINode arg0) {
        // Байткод инструкций: 101
        // Вызовы методов: com.ibm.icu.text.RBBITableBuilder.calcNullable и другие...
        // Доступ к полям: com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fNullable, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fRightChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void calcFirstPos(com.ibm.icu.text.RBBINode arg0) {
        // Байткод инструкций: 102
        // Вызовы методов: java.util.Set.add, com.ibm.icu.text.RBBITableBuilder.calcFirstPos, java.util.Set.addAll и другие...
        // Доступ к полям: com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fFirstPosSet, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fRightChild, com.ibm.icu.text.RBBINode.fNullable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void calcLastPos(com.ibm.icu.text.RBBINode arg0) {
        // Байткод инструкций: 102
        // Вызовы методов: java.util.Set.add, com.ibm.icu.text.RBBITableBuilder.calcLastPos, java.util.Set.addAll и другие...
        // Доступ к полям: com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fLastPosSet, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fRightChild, com.ibm.icu.text.RBBINode.fNullable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void calcFollowPos(com.ibm.icu.text.RBBINode arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: com.ibm.icu.text.RBBITableBuilder.calcFollowPos, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Set.addAll и другие...
        // Доступ к полям: com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fRightChild, com.ibm.icu.text.RBBINode.fLastPosSet, com.ibm.icu.text.RBBINode.fFollowPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addRuleRootNodes(java.util.List arg0, com.ibm.icu.text.RBBINode arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.List.add, com.ibm.icu.text.RBBITableBuilder.addRuleRootNodes
        // Доступ к полям: com.ibm.icu.text.RBBINode.fRuleRoot, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fRightChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void calcChainedFollowPos(com.ibm.icu.text.RBBINode arg0) {
        // Байткод инструкций: 146
        // Вызовы методов: java.util.ArrayList.<init>, com.ibm.icu.text.RBBINode.findNodes, com.ibm.icu.text.RBBITableBuilder.addRuleRootNodes, java.util.HashSet.<init>, java.util.List.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.RBBINode.fChainIn, com.ibm.icu.text.RBBINode.fFirstPosSet, com.ibm.icu.text.RBBINode.fFollowPos, com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fLBCMNoChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void bofFixup() {
        // Байткод инструкций: 71
        // Вызовы методов: com.ibm.icu.impl.Assert.assrt, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Set.addAll и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fTreeRoots, com.ibm.icu.text.RBBITableBuilder.fRootIx, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void buildStateTable() {
        // Байткод инструкций: 195
        // Вызовы методов: com.ibm.icu.text.RBBISetBuilder.getNumCharCategories, com.ibm.icu.text.RBBITableBuilder$RBBIStateDescriptor.<init>, java.util.List.add, java.util.Set.addAll, java.util.List.size и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder, com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder$RBBIStateDescriptor.fPositions, com.ibm.icu.text.RBBIRuleBuilder.fTreeRoots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void flagAcceptingStates() {
        // Байткод инструкций: 85
        // Вызовы методов: java.util.ArrayList.<init>, com.ibm.icu.text.RBBINode.findNodes, java.util.List.size, java.util.List.get, java.util.Set.contains и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fTreeRoots, com.ibm.icu.text.RBBITableBuilder.fRootIx, com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder$RBBIStateDescriptor.fPositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void flagLookAheadStates() {
        // Байткод инструкций: 56
        // Вызовы методов: java.util.ArrayList.<init>, com.ibm.icu.text.RBBINode.findNodes, java.util.List.size, java.util.List.get, java.util.Set.contains и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fTreeRoots, com.ibm.icu.text.RBBITableBuilder.fRootIx, com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder$RBBIStateDescriptor.fPositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void flagTaggedStates() {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.ArrayList.<init>, com.ibm.icu.text.RBBINode.findNodes, java.util.List.size, java.util.List.get, java.util.Set.contains и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fTreeRoots, com.ibm.icu.text.RBBITableBuilder.fRootIx, com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder$RBBIStateDescriptor.fPositions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void mergeRuleStatusVals() {
        // Байткод инструкций: 111
        // Вызовы методов: java.util.List.size, java.lang.Integer.valueOf, java.util.List.add, java.util.TreeSet.<init>, java.util.Map.put и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fRuleStatusVals, com.ibm.icu.text.RBBIRuleBuilder.fStatusSets, com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder$RBBIStateDescriptor.fTagVals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void printPosSets(com.ibm.icu.text.RBBINode arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "         Nullable:  ", "         firstpos:  ", "         lastpos:   " и еще 1
        // Вызовы методов: com.ibm.icu.text.RBBINode.printNode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.PrintStream.print
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBINode.fNullable, com.ibm.icu.text.RBBINode.fFirstPosSet, com.ibm.icu.text.RBBINode.fLastPosSet, com.ibm.icu.text.RBBINode.fFollowPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean findDuplCharClassFrom(com.ibm.icu.text.RBBIRuleBuilder$IntPair arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.util.List.size, com.ibm.icu.text.RBBISetBuilder.getNumCharCategories, java.util.List.get и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder, com.ibm.icu.text.RBBIRuleBuilder$IntPair.first, com.ibm.icu.text.RBBIRuleBuilder$IntPair.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void removeColumn(int arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.AssertionError.<init>, java.util.Arrays.copyOf, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder.$assertionsDisabled, com.ibm.icu.text.RBBITableBuilder$RBBIStateDescriptor.fDtran
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean findDuplicateState(com.ibm.icu.text.RBBIRuleBuilder$IntPair arg0) {
        // Байткод инструкций: 127
        // Вызовы методов: java.util.List.size, com.ibm.icu.text.RBBISetBuilder.getNumCharCategories, java.util.List.get и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder, com.ibm.icu.text.RBBIRuleBuilder$IntPair.first, com.ibm.icu.text.RBBIRuleBuilder$IntPair.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean findDuplicateSafeState(com.ibm.icu.text.RBBIRuleBuilder$IntPair arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fSafeTable, com.ibm.icu.text.RBBIRuleBuilder$IntPair.first, com.ibm.icu.text.RBBIRuleBuilder$IntPair.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void removeState(com.ibm.icu.text.RBBIRuleBuilder$IntPair arg0) {
        // Байткод инструкций: 134
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.List.size, java.util.List.remove, com.ibm.icu.text.RBBISetBuilder.getNumCharCategories, java.util.List.get и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleBuilder$IntPair.first, com.ibm.icu.text.RBBIRuleBuilder$IntPair.second, com.ibm.icu.text.RBBITableBuilder.$assertionsDisabled, com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder.fRB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void removeSafeState(com.ibm.icu.text.RBBIRuleBuilder$IntPair arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.List.size, java.util.List.remove, java.util.List.get и другие...
        // Доступ к полям: com.ibm.icu.text.RBBIRuleBuilder$IntPair.first, com.ibm.icu.text.RBBIRuleBuilder$IntPair.second, com.ibm.icu.text.RBBITableBuilder.$assertionsDisabled, com.ibm.icu.text.RBBITableBuilder.fSafeTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int removeDuplicateStates() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.RBBIRuleBuilder$IntPair.<init>, com.ibm.icu.text.RBBITableBuilder.findDuplicateState, com.ibm.icu.text.RBBITableBuilder.removeState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getTableSize() {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.List.size, com.ibm.icu.text.RBBISetBuilder.getNumCharCategories
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fTreeRoots, com.ibm.icu.text.RBBITableBuilder.fRootIx, com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable exportTable() {
        // Байткод инструкций: 186
        // Вызовы методов: com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.<init>, com.ibm.icu.text.RBBISetBuilder.getNumCharCategories, java.util.List.size, com.ibm.icu.impl.Assert.assrt, com.ibm.icu.text.RBBITableBuilder.getTableSize и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fTreeRoots, com.ibm.icu.text.RBBITableBuilder.fRootIx, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder, com.ibm.icu.text.RBBITableBuilder.fDStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void buildSafeReverseTable() {
        // Байткод инструкций: 215
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.RBBISetBuilder.getNumCharCategories, java.util.List.size, java.util.List.get, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder, com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder$RBBIStateDescriptor.fDtran, com.ibm.icu.text.RBBITableBuilder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getSafeTableSize() {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.List.size, java.util.List.get
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fSafeTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable exportSafeTable() {
        // Байткод инструкций: 78
        // Вызовы методов: com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.<init>, java.util.List.size, java.util.List.get, com.ibm.icu.text.RBBITableBuilder.getSafeTableSize и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fSafeTable, com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.fNumStates, com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.fTable, com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.fRowLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void printSet(java.util.Collection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.RBBINode.printInt, java.io.PrintStream.println
        // Доступ к полям: com.ibm.icu.text.RBBINode.fSerialNum, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void printStates() {
        // Байткод инструкций: 108
        // Строковые константы: "state |           i n p u t   ...", "      | Acc  LA    Tag", "\n" и еще 7
        // Вызовы методов: java.io.PrintStream.print, com.ibm.icu.text.RBBISetBuilder.getNumCharCategories, com.ibm.icu.text.RBBINode.printInt, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fSetBuilder, com.ibm.icu.text.RBBITableBuilder.fDStates, com.ibm.icu.text.RBBITableBuilder$RBBIStateDescriptor.fAccepting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void printReverseTable() {
        // Байткод инструкций: 173
        // Строковые константы: "    Safe Reverse Table \n", "   --- nullptr ---\n", "state |           i n p u t   ..." и еще 11
        // Вызовы методов: java.io.PrintStream.printf, java.util.List.get, java.lang.Integer.valueOf, java.util.List.size, java.lang.Short.valueOf и другие...
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBITableBuilder.fSafeTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void printRuleStatusTable() {
        // Байткод инструкций: 63
        // Строковые константы: "index |  tags \n", "-------------------\n", "\n" и еще 1
        // Вызовы методов: java.io.PrintStream.print, java.util.List.size, java.util.List.get, java.lang.Integer.intValue, com.ibm.icu.text.RBBINode.printInt и другие...
        // Доступ к полям: com.ibm.icu.text.RBBITableBuilder.fRB, com.ibm.icu.text.RBBIRuleBuilder.fRuleStatusVals, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
