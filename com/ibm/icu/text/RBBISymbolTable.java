package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RBBISymbolTable.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RBBISymbolTable implements com.ibm.icu.text.SymbolTable {

    // ========== ПОЛЯ ==========
    java.util.HashMap fHashTable;
    com.ibm.icu.text.RBBIRuleScanner fRuleScanner;
    java.lang.String ffffString;
    com.ibm.icu.text.UnicodeSet fCachedSetLookup;

    // ========== МЕТОДЫ ==========

    RBBISymbolTable(com.ibm.icu.text.RBBIRuleScanner arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "?"
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.ibm.icu.text.RBBISymbolTable.fRuleScanner, com.ibm.icu.text.RBBISymbolTable.fHashTable, com.ibm.icu.text.RBBISymbolTable.ffffString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char[] lookup(java.lang.String arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 66063
        // Вызовы методов: java.util.HashMap.get, com.ibm.icu.text.RBBIRuleScanner.error, java.lang.String.toCharArray и другие...
        // Доступ к полям: com.ibm.icu.text.RBBISymbolTable.fHashTable, com.ibm.icu.text.RBBISymbolTable$RBBISymbolTableEntry.val, com.ibm.icu.text.RBBINode.fLeftChild, com.ibm.icu.text.RBBINode.fType, com.ibm.icu.text.RBBINode.fInputSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeMatcher lookupMatcher(int arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 65535
        // Доступ к полям: com.ibm.icu.text.RBBISymbolTable.fCachedSetLookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String parseReference(java.lang.String arg0, java.text.ParsePosition arg1, int arg2) {
        // Байткод инструкций: 50
        // Строковые константы: ""
        // Вызовы методов: java.text.ParsePosition.getIndex, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.lang.UCharacter.isUnicodeIdentifierStart, com.ibm.icu.lang.UCharacter.isUnicodeIdentifierPart, com.ibm.icu.text.UTF16.getCharCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.RBBINode lookupNode(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.HashMap.get
        // Доступ к полям: com.ibm.icu.text.RBBISymbolTable.fHashTable, com.ibm.icu.text.RBBISymbolTable$RBBISymbolTableEntry.val
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void addEntry(java.lang.String arg0, com.ibm.icu.text.RBBINode arg1) {
        // Байткод инструкций: 32
        // Числовые константы: 66055
        // Вызовы методов: java.util.HashMap.get, com.ibm.icu.text.RBBIRuleScanner.error, com.ibm.icu.text.RBBISymbolTable$RBBISymbolTableEntry.<init>, java.util.HashMap.put
        // Доступ к полям: com.ibm.icu.text.RBBISymbolTable.fHashTable, com.ibm.icu.text.RBBISymbolTable.fRuleScanner, com.ibm.icu.text.RBBISymbolTable$RBBISymbolTableEntry.key, com.ibm.icu.text.RBBISymbolTable$RBBISymbolTableEntry.val
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void rbbiSymtablePrint() {
        // Байткод инструкций: 90
        // Строковые константы: "Variable Definitions\nName     ...", "  ", "  " и еще 5
        // Вызовы методов: java.io.PrintStream.print, java.util.HashMap.values, java.util.Collection.toArray, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RBBISymbolTable.fHashTable, com.ibm.icu.text.RBBISymbolTable$RBBISymbolTableEntry.key, com.ibm.icu.text.RBBISymbolTable$RBBISymbolTableEntry.val, com.ibm.icu.text.RBBINode.fLeftChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
