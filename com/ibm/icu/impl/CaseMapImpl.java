package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CaseMapImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CaseMapImpl {

    // ========== ПОЛЯ ==========
    public static final int TITLECASE_WHOLE_STRING = 32;
    public static final int TITLECASE_SENTENCES = 64;
    private static final int TITLECASE_ITERATOR_MASK = 224;
    public static final int TITLECASE_ADJUST_TO_CASED = 1024;
    private static final int TITLECASE_ADJUSTMENT_MASK = 1536;
    private static final int LNS = 251792942;
    public static final int OMIT_UNCHANGED_TEXT = 16384;
    private static final com.ibm.icu.impl.Trie2_16 CASE_TRIE;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CaseMapImpl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int addTitleAdjustmentOption(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "multiple titlecasing index adj..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isLNS(int arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 251792942
        // Вызовы методов: com.ibm.icu.impl.UCharacterProperty.getType, com.ibm.icu.impl.UCaseProps.getType
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE, com.ibm.icu.impl.UCaseProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int addTitleIteratorOption(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "multiple titlecasing iterator ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.ibm.icu.text.BreakIterator getTitleBreakIterator(java.util.Locale arg0, int arg1, com.ibm.icu.text.BreakIterator arg2) {
        // Байткод инструкций: 44
        // Строковые константы: "titlecasing iterator option to...", "unknown titlecasing iterator o..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.BreakIterator.getWordInstance, com.ibm.icu.impl.CaseMapImpl$WholeStringBreakIterator.<init>, com.ibm.icu.text.BreakIterator.getSentenceInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.BreakIterator getTitleBreakIterator(com.ibm.icu.util.ULocale arg0, int arg1, com.ibm.icu.text.BreakIterator arg2) {
        // Байткод инструкций: 44
        // Строковые константы: "titlecasing iterator option to...", "unknown titlecasing iterator o..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.BreakIterator.getWordInstance, com.ibm.icu.impl.CaseMapImpl$WholeStringBreakIterator.<init>, com.ibm.icu.text.BreakIterator.getSentenceInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int appendCodePoint(java.lang.Appendable arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Числовые константы: 65535, 55232, 56320
        // Вызовы методов: java.lang.Appendable.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void appendResult(int arg0, java.lang.Appendable arg1, int arg2, int arg3, com.ibm.icu.text.Edits arg4) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: com.ibm.icu.text.Edits.addUnchanged, com.ibm.icu.impl.CaseMapImpl.appendCodePoint, com.ibm.icu.text.Edits.addReplace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void appendUnchanged(java.lang.CharSequence arg0, int arg1, int arg2, java.lang.Appendable arg3, int arg4, com.ibm.icu.text.Edits arg5) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.Edits.addUnchanged, java.lang.Appendable.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String applyEdits(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, com.ibm.icu.text.Edits arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: com.ibm.icu.text.Edits.hasChanges, java.lang.CharSequence.toString, java.lang.CharSequence.length, com.ibm.icu.text.Edits.lengthDelta, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void internalToLower(int arg0, int arg1, java.lang.CharSequence arg2, int arg3, int arg4, com.ibm.icu.impl.CaseMapImpl$StringContextIterator arg5, java.lang.Appendable arg6, com.ibm.icu.text.Edits arg7) throws java.io.IOException {
        // Байткод инструкций: 212
        // Числовые константы: 55296
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.impl.Trie2_16.getFromU16SingleLead, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.isUpperOrTitleFromProps, com.ibm.icu.impl.UCaseProps.getDelta и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps$LatinCase.TO_LOWER_NORMAL, com.ibm.icu.impl.UCaseProps$LatinCase.TO_LOWER_TR_LT, com.ibm.icu.impl.CaseMapImpl.CASE_TRIE, com.ibm.icu.impl.UCaseProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void internalToUpper(int arg0, int arg1, java.lang.CharSequence arg2, java.lang.Appendable arg3, com.ibm.icu.text.Edits arg4) throws java.io.IOException {
        // Байткод инструкций: 192
        // Числовые константы: 55296
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.ibm.icu.impl.Trie2_16.getFromU16SingleLead, com.ibm.icu.impl.UCaseProps.propsHasException, com.ibm.icu.impl.UCaseProps.getTypeFromProps и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps$LatinCase.TO_UPPER_TR, com.ibm.icu.impl.UCaseProps$LatinCase.TO_UPPER_NORMAL, com.ibm.icu.impl.CaseMapImpl.CASE_TRIE, com.ibm.icu.impl.UCaseProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String toLower(int arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.toString, com.ibm.icu.text.Edits.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.CaseMapImpl.toLower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable toLower(int arg0, int arg1, java.lang.CharSequence arg2, java.lang.Appendable arg3, com.ibm.icu.text.Edits arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.Edits.reset, java.lang.CharSequence.length, com.ibm.icu.impl.CaseMapImpl.internalToLower, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toUpper(int arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.toString, com.ibm.icu.text.Edits.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.CaseMapImpl.toUpper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable toUpper(int arg0, int arg1, java.lang.CharSequence arg2, java.lang.Appendable arg3, com.ibm.icu.text.Edits arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.text.Edits.reset, com.ibm.icu.impl.CaseMapImpl$GreekUpper.access$100, com.ibm.icu.impl.CaseMapImpl.internalToUpper, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toTitle(int arg0, int arg1, com.ibm.icu.text.BreakIterator arg2, java.lang.CharSequence arg3) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.toString, com.ibm.icu.text.Edits.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.CaseMapImpl.toTitle и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable toTitle(int arg0, int arg1, com.ibm.icu.text.BreakIterator arg2, java.lang.CharSequence arg3, java.lang.Appendable arg4, com.ibm.icu.text.Edits arg5) {
        // Байткод инструкций: 273
        // Вызовы методов: com.ibm.icu.text.Edits.reset, com.ibm.icu.impl.CaseMapImpl$StringContextIterator.<init>, java.lang.CharSequence.length, com.ibm.icu.text.BreakIterator.first, com.ibm.icu.text.BreakIterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.UCaseProps.INSTANCE, com.ibm.icu.impl.CaseMapImpl.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String fold(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.toString, com.ibm.icu.text.Edits.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.impl.CaseMapImpl.fold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable fold(int arg0, java.lang.CharSequence arg1, java.lang.Appendable arg2, com.ibm.icu.text.Edits arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.Edits.reset, java.lang.CharSequence.length, com.ibm.icu.impl.CaseMapImpl.internalToLower, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$200(int arg0, java.lang.Appendable arg1, int arg2, int arg3, com.ibm.icu.text.Edits arg4) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.CaseMapImpl.appendResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
