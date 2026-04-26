package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RBBINode.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RBBINode {

    // ========== ПОЛЯ ==========
    static final int setRef = 0;
    static final int uset = 1;
    static final int varRef = 2;
    static final int leafChar = 3;
    static final int lookAhead = 4;
    static final int tag = 5;
    static final int endMark = 6;
    static final int opStart = 7;
    static final int opCat = 8;
    static final int opOr = 9;
    static final int opStar = 10;
    static final int opPlus = 11;
    static final int opQuestion = 12;
    static final int opBreak = 13;
    static final int opReverse = 14;
    static final int opLParen = 15;
    static final int nodeTypeLimit = 16;
    static final java.lang.String[] nodeTypeNames;
    static final int precZero = 0;
    static final int precStart = 1;
    static final int precLParen = 2;
    static final int precOpOr = 3;
    static final int precOpCat = 4;
    int fType;
    com.ibm.icu.text.RBBINode fParent;
    com.ibm.icu.text.RBBINode fLeftChild;
    com.ibm.icu.text.RBBINode fRightChild;
    com.ibm.icu.text.UnicodeSet fInputSet;
    int fPrecedence;
    java.lang.String fText;
    int fFirstPos;
    int fLastPos;
    boolean fNullable;
    int fVal;
    boolean fLookAheadEnd;
    boolean fRuleRoot;
    boolean fChainIn;
    java.util.Set fFirstPosSet;
    java.util.Set fLastPosSet;
    java.util.Set fFollowPos;
    int fSerialNum;
    static int gLastSerial;

    // ========== МЕТОДЫ ==========

    RBBINode(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.Assert.assrt, java.util.HashSet.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RBBINode.fPrecedence, com.ibm.icu.text.RBBINode.gLastSerial, com.ibm.icu.text.RBBINode.fSerialNum, com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fFirstPosSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    RBBINode(com.ibm.icu.text.RBBINode arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RBBINode.fPrecedence, com.ibm.icu.text.RBBINode.gLastSerial, com.ibm.icu.text.RBBINode.fSerialNum, com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fInputSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.text.RBBINode cloneTree() {
        // Байткод инструкций: 51
        // Вызовы методов: com.ibm.icu.text.RBBINode.cloneTree, com.ibm.icu.text.RBBINode.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fParent, com.ibm.icu.text.RBBINode.fRightChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.RBBINode flattenVariables() {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.text.RBBINode.cloneTree, com.ibm.icu.text.RBBINode.flattenVariables
        // Доступ к полям: com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fRuleRoot, com.ibm.icu.text.RBBINode.fChainIn, com.ibm.icu.text.RBBINode.fParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void flattenSets() {
        // Байткод инструкций: 70
        // Вызовы методов: com.ibm.icu.impl.Assert.assrt, com.ibm.icu.text.RBBINode.cloneTree, com.ibm.icu.text.RBBINode.flattenSets и другие...
        // Доступ к полям: com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fParent, com.ibm.icu.text.RBBINode.fRightChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void findNodes(java.util.List arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.List.add, com.ibm.icu.text.RBBINode.findNodes
        // Доступ к полям: com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fRightChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void printNode(com.ibm.icu.text.RBBINode arg0) {
        // Байткод инструкций: 81
        // Строковые константы: " -- null --\n", " ", ""
        // Вызовы методов: java.io.PrintStream.print, com.ibm.icu.text.RBBINode.printInt, com.ibm.icu.text.RBBINode.printString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBINode.fSerialNum, com.ibm.icu.text.RBBINode.nodeTypeNames, com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void printString(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.io.PrintStream.print, java.lang.String.length
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void printInt(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Integer.toString, java.lang.String.length, java.lang.Math.max, com.ibm.icu.text.RBBINode.printString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void printHex(int arg0, int arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "00000"
        // Вызовы методов: java.lang.Integer.toString, java.lang.String.length, java.lang.Math.max, java.lang.String.substring, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void printTree(boolean arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "------------------------------...", "    Serial       type     Pare..."
        // Вызовы методов: java.io.PrintStream.println, com.ibm.icu.text.RBBINode.printNode, com.ibm.icu.text.RBBINode.printTree
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fRightChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
