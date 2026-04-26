package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/StringPrepParseException.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StringPrepParseException extends java.text.ParseException {

    // ========== ПОЛЯ ==========
    static final long serialVersionUID = 7160264827701651255;
    public static final int INVALID_CHAR_FOUND = 0;
    public static final int ILLEGAL_CHAR_FOUND = 1;
    public static final int PROHIBITED_ERROR = 2;
    public static final int UNASSIGNED_ERROR = 3;
    public static final int CHECK_BIDI_ERROR = 4;
    public static final int STD3_ASCII_RULES_ERROR = 5;
    public static final int ACE_PREFIX_ERROR = 6;
    public static final int VERIFICATION_ERROR = 7;
    public static final int LABEL_TOO_LONG_ERROR = 8;
    public static final int BUFFER_OVERFLOW_ERROR = 9;
    public static final int ZERO_LENGTH_LABEL = 10;
    public static final int DOMAIN_NAME_TOO_LONG_ERROR = 11;
    private int error;
    private int line;
    private java.lang.StringBuffer preContext;
    private java.lang.StringBuffer postContext;
    private static final int PARSE_CONTEXT_LEN = 16;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public StringPrepParseException(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.text.ParseException.<init>, java.lang.StringBuffer.<init>
        // Доступ к полям: com.ibm.icu.text.StringPrepParseException.preContext, com.ibm.icu.text.StringPrepParseException.postContext, com.ibm.icu.text.StringPrepParseException.error, com.ibm.icu.text.StringPrepParseException.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringPrepParseException(java.lang.String arg0, int arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: java.text.ParseException.<init>, java.lang.StringBuffer.<init>, com.ibm.icu.text.StringPrepParseException.setContext
        // Доступ к полям: com.ibm.icu.text.StringPrepParseException.preContext, com.ibm.icu.text.StringPrepParseException.postContext, com.ibm.icu.text.StringPrepParseException.error, com.ibm.icu.text.StringPrepParseException.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringPrepParseException(java.lang.String arg0, int arg1, java.lang.String arg2, int arg3, int arg4) {
        // Байткод инструкций: 25
        // Вызовы методов: java.text.ParseException.<init>, java.lang.StringBuffer.<init>, com.ibm.icu.text.StringPrepParseException.setContext
        // Доступ к полям: com.ibm.icu.text.StringPrepParseException.preContext, com.ibm.icu.text.StringPrepParseException.postContext, com.ibm.icu.text.StringPrepParseException.error, com.ibm.icu.text.StringPrepParseException.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: com.ibm.icu.text.StringPrepParseException.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.StringPrepParseException.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 43
        // Строковые константы: ". line:  ", ". preContext:  ", ". postContext: " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.text.ParseException.getMessage, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.StringPrepParseException.line, com.ibm.icu.text.StringPrepParseException.preContext, com.ibm.icu.text.StringPrepParseException.postContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setPreContext(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.toCharArray, com.ibm.icu.text.StringPrepParseException.setPreContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setPreContext(char[] arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuffer.append
        // Доступ к полям: com.ibm.icu.text.StringPrepParseException.preContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setPostContext(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.toCharArray, com.ibm.icu.text.StringPrepParseException.setPostContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setPostContext(char[] arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuffer.append
        // Доступ к полям: com.ibm.icu.text.StringPrepParseException.postContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setContext(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.StringPrepParseException.setPreContext, com.ibm.icu.text.StringPrepParseException.setPostContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getError() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.StringPrepParseException.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
