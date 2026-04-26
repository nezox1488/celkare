package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/StringSearch$CEBuffer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class StringSearch$CEBuffer {

    // ========== ПОЛЯ ==========
    static final int CEBUFFER_EXTRA = 32;
    static final int MAX_TARGET_IGNORABLES_PER_PAT_JAMO_L = 8;
    static final int MAX_TARGET_IGNORABLES_PER_PAT_OTHER = 3;
    com.ibm.icu.text.StringSearch$CEI[] buf_;
    int bufSize_;
    int firstIx_;
    int limitIx_;
    com.ibm.icu.text.StringSearch strSearch_;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    StringSearch$CEBuffer(com.ibm.icu.text.StringSearch arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.StringSearch.access$500, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.StringSearch$CEBuffer.MIGHT_BE_JAMO_L и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch$CEBuffer.strSearch_, com.ibm.icu.text.StringSearch$Pattern.PCELength_, com.ibm.icu.text.StringSearch$CEBuffer.bufSize_, com.ibm.icu.text.StringSearch.search_, com.ibm.icu.text.SearchIterator$Search.elementComparisonType_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.text.StringSearch$CEI get(int arg0) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.text.StringSearch$CollationPCE$Range.<init>, com.ibm.icu.text.StringSearch$CEI.<init>, com.ibm.icu.text.StringSearch.access$800, com.ibm.icu.text.StringSearch$CollationPCE.nextProcessed и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch$CEBuffer.bufSize_, com.ibm.icu.text.StringSearch$CEBuffer.firstIx_, com.ibm.icu.text.StringSearch$CEBuffer.limitIx_, com.ibm.icu.text.StringSearch$CEBuffer.buf_, com.ibm.icu.text.StringSearch$CEBuffer.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.text.StringSearch$CEI getPrevious(int arg0) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.text.StringSearch$CollationPCE$Range.<init>, com.ibm.icu.text.StringSearch$CEI.<init>, com.ibm.icu.text.StringSearch.access$800, com.ibm.icu.text.StringSearch$CollationPCE.previousProcessed и другие...
        // Доступ к полям: com.ibm.icu.text.StringSearch$CEBuffer.bufSize_, com.ibm.icu.text.StringSearch$CEBuffer.firstIx_, com.ibm.icu.text.StringSearch$CEBuffer.limitIx_, com.ibm.icu.text.StringSearch$CEBuffer.buf_, com.ibm.icu.text.StringSearch$CEBuffer.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean MIGHT_BE_JAMO_L(char arg0) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
