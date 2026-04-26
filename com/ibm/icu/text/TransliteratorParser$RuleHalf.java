package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TransliteratorParser$RuleHalf.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TransliteratorParser$RuleHalf {

    // ========== ПОЛЯ ==========
    public java.lang.String text;
    public int cursor;
    public int ante;
    public int post;
    public int cursorOffset;
    private int cursorOffsetPos;
    public boolean anchorStart;
    public boolean anchorEnd;
    private int nextSegmentNumber;

    // ========== МЕТОДЫ ==========

    private TransliteratorParser$RuleHalf() {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser$RuleHalf.cursor, com.ibm.icu.text.TransliteratorParser$RuleHalf.ante, com.ibm.icu.text.TransliteratorParser$RuleHalf.post, com.ibm.icu.text.TransliteratorParser$RuleHalf.cursorOffset, com.ibm.icu.text.TransliteratorParser$RuleHalf.cursorOffsetPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int parse(java.lang.String arg0, int arg1, int arg2, com.ibm.icu.text.TransliteratorParser arg3) {
        // Байткод инструкций: 35
        // Строковые константы: "Misplaced |"
        // Вызовы методов: java.lang.StringBuffer.<init>, com.ibm.icu.text.TransliteratorParser.access$400, com.ibm.icu.text.TransliteratorParser$RuleHalf.parseSection, java.lang.StringBuffer.toString, com.ibm.icu.text.TransliteratorParser.syntaxError
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser$RuleHalf.text, com.ibm.icu.text.TransliteratorParser$RuleHalf.cursorOffset, com.ibm.icu.text.TransliteratorParser$RuleHalf.cursor, com.ibm.icu.text.TransliteratorParser$RuleHalf.cursorOffsetPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseSection(java.lang.String arg0, int arg1, int arg2, com.ibm.icu.text.TransliteratorParser arg3, java.lang.StringBuffer arg4, com.ibm.icu.text.UnicodeSet arg5, boolean arg6) {
        // Байткод инструкций: 804
        // Строковые константы: "=><???;", "Unclosed segment", "Malformed variable reference" и еще 20
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace, java.lang.String.indexOf, com.ibm.icu.text.TransliteratorParser.syntaxError и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser$RuleHalf.anchorEnd, com.ibm.icu.text.TransliteratorParser$RuleHalf.anchorStart, com.ibm.icu.text.TransliteratorParser$RuleHalf.nextSegmentNumber, com.ibm.icu.text.TransliteratorParser$RuleHalf.ante, com.ibm.icu.text.TransliteratorParser$RuleHalf.post
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void removeContext() {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.length, java.lang.String.substring
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser$RuleHalf.text, com.ibm.icu.text.TransliteratorParser$RuleHalf.ante, com.ibm.icu.text.TransliteratorParser$RuleHalf.post, com.ibm.icu.text.TransliteratorParser$RuleHalf.anchorEnd, com.ibm.icu.text.TransliteratorParser$RuleHalf.anchorStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValidOutput(com.ibm.icu.text.TransliteratorParser arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.text.TransliteratorParser.access$900, com.ibm.icu.text.TransliteratorParser$ParseData.isReplacer
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser$RuleHalf.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isValidInput(com.ibm.icu.text.TransliteratorParser arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.text.TransliteratorParser.access$900, com.ibm.icu.text.TransliteratorParser$ParseData.isMatcher
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser$RuleHalf.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    TransliteratorParser$RuleHalf(com.ibm.icu.text.TransliteratorParser$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.TransliteratorParser$RuleHalf.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
