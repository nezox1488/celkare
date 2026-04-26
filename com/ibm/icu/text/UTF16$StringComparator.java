package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UTF16$StringComparator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UTF16$StringComparator implements java.util.Comparator {

    // ========== ПОЛЯ ==========
    public static final int FOLD_CASE_DEFAULT = 0;
    public static final int FOLD_CASE_EXCLUDE_SPECIAL_I = 1;
    private int m_codePointCompare_;
    private int m_foldCase_;
    private boolean m_ignoreCase_;
    private static final int CODE_POINT_COMPARE_SURROGATE_OFFSET_ = 10240;

    // ========== МЕТОДЫ ==========

    public UTF16$StringComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UTF16$StringComparator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UTF16$StringComparator(boolean arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 24
        // Строковые константы: "Invalid fold case option"
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UTF16$StringComparator.setCodePointCompare, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.UTF16$StringComparator.m_ignoreCase_, com.ibm.icu.text.UTF16$StringComparator.m_foldCase_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCodePointCompare(boolean arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 32768
        // Доступ к полям: com.ibm.icu.text.UTF16$StringComparator.m_codePointCompare_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIgnoreCase(boolean arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "Invalid fold case option"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.UTF16$StringComparator.m_ignoreCase_, com.ibm.icu.text.UTF16$StringComparator.m_foldCase_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getCodePointCompare() {
        // Байткод инструкций: 10
        // Числовые константы: 32768
        // Доступ к полям: com.ibm.icu.text.UTF16$StringComparator.m_codePointCompare_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getIgnoreCase() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.UTF16$StringComparator.m_ignoreCase_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getIgnoreCaseOption() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.UTF16$StringComparator.m_foldCase_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compare(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.impl.Utility.sameObjects, com.ibm.icu.text.UTF16$StringComparator.compareCaseInsensitive, com.ibm.icu.text.UTF16$StringComparator.compareCaseSensitive
        // Доступ к полям: com.ibm.icu.text.UTF16$StringComparator.m_ignoreCase_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int compareCaseInsensitive(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Числовые константы: 65536
        // Вызовы методов: com.ibm.icu.text.Normalizer.cmpEquivFold
        // Доступ к полям: com.ibm.icu.text.UTF16$StringComparator.m_foldCase_, com.ibm.icu.text.UTF16$StringComparator.m_codePointCompare_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int compareCaseSensitive(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 151
        // Числовые константы: 32768, 55296, 55296, 56319, 56319
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate и другие...
        // Доступ к полям: com.ibm.icu.text.UTF16$StringComparator.m_codePointCompare_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UTF16$StringComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
