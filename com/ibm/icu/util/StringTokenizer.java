package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/StringTokenizer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class StringTokenizer implements java.util.Enumeration {

    // ========== ПОЛЯ ==========
    private int m_tokenOffset_;
    private int m_tokenSize_;
    private int[] m_tokenStart_;
    private int[] m_tokenLimit_;
    private com.ibm.icu.text.UnicodeSet m_delimiters_;
    private java.lang.String m_source_;
    private int m_length_;
    private int m_nextOffset_;
    private boolean m_returnDelimiters_;
    private boolean m_coalesceDelimiters_;
    private static final com.ibm.icu.text.UnicodeSet DEFAULT_DELIMITERS_;
    private static final int TOKEN_SIZE_ = 100;
    private static final com.ibm.icu.text.UnicodeSet EMPTY_DELIMITER_;
    private boolean[] delims;

    // ========== МЕТОДЫ ==========

    public StringTokenizer(java.lang.String arg0, com.ibm.icu.text.UnicodeSet arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.StringTokenizer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringTokenizer(java.lang.String arg0, com.ibm.icu.text.UnicodeSet arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.length, com.ibm.icu.util.StringTokenizer.getNextNonDelimiter и другие...
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.m_source_, com.ibm.icu.util.StringTokenizer.m_length_, com.ibm.icu.util.StringTokenizer.EMPTY_DELIMITER_, com.ibm.icu.util.StringTokenizer.m_delimiters_, com.ibm.icu.util.StringTokenizer.m_returnDelimiters_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringTokenizer(java.lang.String arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.StringTokenizer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringTokenizer(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.StringTokenizer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringTokenizer(java.lang.String arg0, java.lang.String arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.length, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.util.StringTokenizer.checkDelimiters и другие...
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.EMPTY_DELIMITER_, com.ibm.icu.util.StringTokenizer.m_delimiters_, com.ibm.icu.util.StringTokenizer.m_coalesceDelimiters_, com.ibm.icu.util.StringTokenizer.m_source_, com.ibm.icu.util.StringTokenizer.m_length_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringTokenizer(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.StringTokenizer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringTokenizer(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.StringTokenizer.<init>
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.DEFAULT_DELIMITERS_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasMoreTokens() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.m_nextOffset_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String nextToken() {
        // Байткод инструкций: 205
        // Строковые константы: "No more tokens in String", "No more tokens in String"
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.util.StringTokenizer.getNextNonDelimiter, com.ibm.icu.text.UTF16.getCharCount и другие...
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.m_tokenOffset_, com.ibm.icu.util.StringTokenizer.m_nextOffset_, com.ibm.icu.util.StringTokenizer.m_returnDelimiters_, com.ibm.icu.util.StringTokenizer.m_source_, com.ibm.icu.util.StringTokenizer.delims
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String nextToken(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.util.StringTokenizer.nextToken
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.EMPTY_DELIMITER_, com.ibm.icu.util.StringTokenizer.m_delimiters_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String nextToken(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.util.StringTokenizer.checkDelimiters, com.ibm.icu.util.StringTokenizer.getNextNonDelimiter, com.ibm.icu.util.StringTokenizer.nextToken
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.m_delimiters_, com.ibm.icu.util.StringTokenizer.m_tokenOffset_, com.ibm.icu.util.StringTokenizer.m_tokenSize_, com.ibm.icu.util.StringTokenizer.m_returnDelimiters_, com.ibm.icu.util.StringTokenizer.m_nextOffset_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasMoreElements() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.StringTokenizer.hasMoreTokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object nextElement() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.StringTokenizer.nextToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int countTokens() {
        // Байткод инструкций: 195
        // Вызовы методов: com.ibm.icu.util.StringTokenizer.hasMoreTokens, java.lang.System.arraycopy, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.util.StringTokenizer.getNextNonDelimiter и другие...
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.m_tokenOffset_, com.ibm.icu.util.StringTokenizer.m_tokenSize_, com.ibm.icu.util.StringTokenizer.m_tokenStart_, com.ibm.icu.util.StringTokenizer.m_tokenLimit_, com.ibm.icu.util.StringTokenizer.m_nextOffset_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getNextDelimiter(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.contains и другие...
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.delims, com.ibm.icu.util.StringTokenizer.m_source_, com.ibm.icu.util.StringTokenizer.m_delimiters_, com.ibm.icu.util.StringTokenizer.m_length_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getNextNonDelimiter(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.text.UTF16.charAt, com.ibm.icu.text.UnicodeSet.contains и другие...
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.delims, com.ibm.icu.util.StringTokenizer.m_source_, com.ibm.icu.util.StringTokenizer.m_delimiters_, com.ibm.icu.util.StringTokenizer.m_length_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void checkDelimiters() {
        // Байткод инструкций: 58
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.size, com.ibm.icu.text.UnicodeSet.getRangeCount, com.ibm.icu.text.UnicodeSet.getRangeEnd, com.ibm.icu.text.UnicodeSet.charAt и другие...
        // Доступ к полям: com.ibm.icu.util.StringTokenizer.m_delimiters_, com.ibm.icu.util.StringTokenizer.delims
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
