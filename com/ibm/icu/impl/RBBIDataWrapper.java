package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/RBBIDataWrapper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RBBIDataWrapper {

    // ========== ПОЛЯ ==========
    public com.ibm.icu.impl.RBBIDataWrapper$RBBIDataHeader fHeader;
    public com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable fFTable;
    public com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable fRTable;
    public com.ibm.icu.impl.Trie2 fTrie;
    public java.lang.String fRuleSource;
    public int[] fStatusTable;
    public static final int DATA_FORMAT = 1114794784;
    public static final int FORMAT_VERSION = 83886080;
    private static final com.ibm.icu.impl.RBBIDataWrapper$IsAcceptable IS_ACCEPTABLE;
    public static final int DH_SIZE = 20;
    public static final int DH_MAGIC = 0;
    public static final int DH_FORMATVERSION = 1;
    public static final int DH_LENGTH = 2;
    public static final int DH_CATCOUNT = 3;
    public static final int DH_FTABLE = 4;
    public static final int DH_FTABLELEN = 5;
    public static final int DH_RTABLE = 6;
    public static final int DH_RTABLELEN = 7;
    public static final int DH_TRIE = 8;
    public static final int DH_TRIELEN = 9;
    public static final int DH_RULESOURCE = 10;
    public static final int DH_RULESOURCELEN = 11;
    public static final int DH_STATUSTABLE = 12;
    public static final int DH_STATUSTABLELEN = 13;
    public static final int ACCEPTING = 0;
    public static final int LOOKAHEAD = 1;
    public static final int TAGIDX = 2;
    public static final int RESERVED = 3;
    public static final int NEXTSTATES = 4;
    public static final int RBBI_LOOKAHEAD_HARD_BREAK = 1;
    public static final int RBBI_BOF_REQUIRED = 2;

    // ========== МЕТОДЫ ==========

    public static boolean equals(com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable arg0, com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getRowIndex(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.impl.RBBIDataWrapper.fHeader, com.ibm.icu.impl.RBBIDataWrapper$RBBIDataHeader.fCatCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    RBBIDataWrapper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.RBBIDataWrapper get(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 308
        // Строковые константы: "Break Iterator Rule Data Magic...", "Break iterator Rule data corru...", "Break iterator Rule data corru..." и еще 2
        // Числовые константы: 1114794784, 45472
        // Вызовы методов: com.ibm.icu.impl.RBBIDataWrapper.<init>, com.ibm.icu.impl.ICUBinary.readHeader, com.ibm.icu.impl.RBBIDataWrapper$RBBIDataHeader.<init>, java.nio.ByteBuffer.getInt, java.nio.ByteBuffer.get и другие...
        // Доступ к полям: com.ibm.icu.impl.RBBIDataWrapper.IS_ACCEPTABLE, com.ibm.icu.impl.RBBIDataWrapper.fHeader, com.ibm.icu.impl.RBBIDataWrapper$RBBIDataHeader.fMagic, com.ibm.icu.impl.RBBIDataWrapper$RBBIDataHeader.fFormatVersion, com.ibm.icu.impl.RBBIDataWrapper$RBBIDataHeader.fLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dump(java.io.PrintStream arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "RBBI Data Wrapper dump ...", "Forward State Table", "Reverse State Table" и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.PrintStream.println, com.ibm.icu.impl.RBBIDataWrapper.dumpTable, com.ibm.icu.impl.RBBIDataWrapper.dumpCharCategories, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.impl.RBBIDataWrapper.fFTable, com.ibm.icu.impl.RBBIDataWrapper.fRTable, com.ibm.icu.impl.RBBIDataWrapper.fRuleSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String intToString(int arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.length, java.lang.StringBuilder.insert, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String intToHexString(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Integer.toHexString, java.lang.StringBuilder.append, java.lang.StringBuilder.length, java.lang.StringBuilder.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void dumpTable(java.io.PrintStream arg0, com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "  -- null -- ", " Row  Acc Look  Tag", "-"
        // Вызовы методов: java.io.PrintStream.println, java.lang.StringBuilder.<init>, com.ibm.icu.impl.RBBIDataWrapper.intToString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.fTable, com.ibm.icu.impl.RBBIDataWrapper.fHeader, com.ibm.icu.impl.RBBIDataWrapper$RBBIDataHeader.fCatCount, com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.fNumStates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void dumpRow(java.io.PrintStream arg0, com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable arg1, int arg2) {
        // Байткод инструкций: 110
        // Строковые константы: "     ", "     "
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.RBBIDataWrapper.intToString, java.lang.StringBuilder.append, com.ibm.icu.impl.RBBIDataWrapper.getRowIndex, java.io.PrintStream.println и другие...
        // Доступ к полям: com.ibm.icu.impl.RBBIDataWrapper.fHeader, com.ibm.icu.impl.RBBIDataWrapper$RBBIDataHeader.fCatCount, com.ibm.icu.impl.RBBIDataWrapper$RBBIStateTable.fTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void dumpCharCategories(java.io.PrintStream arg0) {
        // Байткод инструкций: 231
        // Строковые константы: "", "\nCharacter Categories", "--------------------" и еще 8
        // Числовые константы: 1114111
        // Вызовы методов: java.io.PrintStream.println, com.ibm.icu.impl.Trie2.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString и другие...
        // Доступ к полям: com.ibm.icu.impl.RBBIDataWrapper.fHeader, com.ibm.icu.impl.RBBIDataWrapper$RBBIDataHeader.fCatCount, com.ibm.icu.impl.RBBIDataWrapper.fTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
