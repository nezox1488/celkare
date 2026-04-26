package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/StringSearch$CollationPCE.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class StringSearch$CollationPCE {

    // ========== ПОЛЯ ==========
    public static final long PROCESSED_NULLORDER = -1;
    private static final int DEFAULT_BUFFER_SIZE = 16;
    private static final int BUFFER_GROW = 8;
    private static final int PRIMARYORDERMASK = -65536;
    private static final int CONTINUATION_MARKER = 192;
    private com.ibm.icu.text.StringSearch$CollationPCE$PCEBuffer pceBuffer_;
    private com.ibm.icu.text.CollationElementIterator cei_;
    private int strength_;
    private boolean toShift_;
    private boolean isShifted_;
    private int variableTop_;

    // ========== МЕТОДЫ ==========

    public StringSearch$CollationPCE(com.ibm.icu.text.CollationElementIterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.StringSearch$CollationPCE$PCEBuffer.<init>, com.ibm.icu.text.StringSearch$CollationPCE.init
        // Доступ к полям: com.ibm.icu.text.StringSearch$CollationPCE.pceBuffer_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.ibm.icu.text.CollationElementIterator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.getRuleBasedCollator, com.ibm.icu.text.StringSearch$CollationPCE.init
        // Доступ к полям: com.ibm.icu.text.StringSearch$CollationPCE.cei_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(com.ibm.icu.text.RuleBasedCollator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator.getStrength, com.ibm.icu.text.RuleBasedCollator.isAlternateHandlingShifted, com.ibm.icu.text.RuleBasedCollator.getVariableTop
        // Доступ к полям: com.ibm.icu.text.StringSearch$CollationPCE.strength_, com.ibm.icu.text.StringSearch$CollationPCE.toShift_, com.ibm.icu.text.StringSearch$CollationPCE.isShifted_, com.ibm.icu.text.StringSearch$CollationPCE.variableTop_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long processCE(int arg0) {
        // Байткод инструкций: 96
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.CollationElementIterator.tertiaryOrder, com.ibm.icu.text.CollationElementIterator.secondaryOrder, com.ibm.icu.text.CollationElementIterator.primaryOrder и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch$CollationPCE.strength_, com.ibm.icu.text.StringSearch$CollationPCE.toShift_, com.ibm.icu.text.StringSearch$CollationPCE.variableTop_, com.ibm.icu.text.StringSearch$CollationPCE.isShifted_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long nextProcessed(com.ibm.icu.text.StringSearch$CollationPCE$Range arg0) {
        // Байткод инструкций: 49
        // Числовые константы: -1
        // Вызовы методов: com.ibm.icu.text.StringSearch$CollationPCE$PCEBuffer.reset, com.ibm.icu.text.CollationElementIterator.getOffset, com.ibm.icu.text.CollationElementIterator.next, com.ibm.icu.text.StringSearch$CollationPCE.processCE
        // Доступ к полям: com.ibm.icu.text.StringSearch$CollationPCE.pceBuffer_, com.ibm.icu.text.StringSearch$CollationPCE.cei_, com.ibm.icu.text.StringSearch$CollationPCE$Range.ixLow_, com.ibm.icu.text.StringSearch$CollationPCE$Range.ixHigh_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousProcessed(com.ibm.icu.text.StringSearch$CollationPCE$Range arg0) {
        // Байткод инструкций: 122
        // Числовые константы: -65536, -1
        // Вызовы методов: com.ibm.icu.text.StringSearch$CollationPCE$PCEBuffer.empty, com.ibm.icu.text.StringSearch$CollationPCE$RCEBuffer.<init>, com.ibm.icu.text.CollationElementIterator.getOffset, com.ibm.icu.text.CollationElementIterator.previous, com.ibm.icu.text.StringSearch$CollationPCE$RCEBuffer.empty и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch$CollationPCE.pceBuffer_, com.ibm.icu.text.StringSearch$CollationPCE.cei_, com.ibm.icu.text.StringSearch$CollationPCE$RCEI.ce_, com.ibm.icu.text.StringSearch$CollationPCE$RCEI.low_, com.ibm.icu.text.StringSearch$CollationPCE$RCEI.high_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static boolean isContinuation(int arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
