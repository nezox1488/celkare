package com.ibm.icu.impl.duration.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/impl/PeriodFormatterData.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PeriodFormatterData {

    // ========== ПОЛЯ ==========
    final com.ibm.icu.impl.duration.impl.DataRecord field51;
    java.lang.String localeName;
    public static boolean trace;
    private static final int FORM_PLURAL = 0;
    private static final int FORM_SINGULAR = 1;
    private static final int FORM_DUAL = 2;
    private static final int FORM_PAUCAL = 3;
    private static final int FORM_SINGULAR_SPELLED = 4;
    private static final int FORM_SINGULAR_NO_OMIT = 5;
    private static final int FORM_HALF_SPELLED = 6;

    // ========== МЕТОДЫ ==========

    public PeriodFormatterData(java.lang.String arg0, com.ibm.icu.impl.duration.impl.DataRecord arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "localename is null", "data record is null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.PeriodFormatterData.localeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int pluralization() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.pl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean allowZero() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.allowZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean weeksAloneOnly() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.weeksAloneOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int useMilliseconds() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.useMilliseconds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean appendPrefix(int arg0, int arg1, java.lang.StringBuffer arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.StringBuffer.append
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.scopeData, com.ibm.icu.impl.duration.impl.DataRecord$ScopeData.prefix, com.ibm.icu.impl.duration.impl.DataRecord$ScopeData.requiresDigitPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void appendSuffix(int arg0, int arg1, java.lang.StringBuffer arg2) {
        // Байткод инструкций: 44
        // Строковые константы: "appendSuffix '", "'"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.PrintStream.println, java.lang.StringBuffer.append
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.scopeData, com.ibm.icu.impl.duration.impl.DataRecord$ScopeData.suffix, com.ibm.icu.impl.duration.impl.PeriodFormatterData.trace, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean appendUnit(com.ibm.icu.impl.duration.TimeUnit arg0, int arg1, int arg2, int arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8, java.lang.StringBuffer arg9) {
        // Байткод инструкций: 342
        // Строковые константы: "Null Pointer in PeriodFormatte...", "].au px: ", " form: " и еще 1
        // Вызовы методов: com.ibm.icu.impl.duration.TimeUnit.ordinal, java.lang.StringBuffer.append, com.ibm.icu.impl.duration.impl.PeriodFormatterData.appendCount, com.ibm.icu.impl.duration.impl.PeriodFormatterData.computeForm, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.requiresSkipMarker, com.ibm.icu.impl.duration.impl.DataRecord.skippedUnitMarker, com.ibm.icu.impl.duration.impl.DataRecord.mediumNames, com.ibm.icu.impl.duration.impl.DataRecord.shortNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int appendCount(com.ibm.icu.impl.duration.TimeUnit arg0, boolean arg1, boolean arg2, int arg3, int arg4, boolean arg5, java.lang.String arg6, boolean arg7, java.lang.StringBuffer arg8) {
        // Байткод инструкций: 412
        // Вызовы методов: java.lang.StringBuffer.append, com.ibm.icu.impl.duration.TimeUnit.ordinal, com.ibm.icu.impl.duration.impl.PeriodFormatterData.appendInteger, com.ibm.icu.impl.duration.impl.PeriodFormatterData.appendCountValue и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.halves, com.ibm.icu.impl.duration.impl.DataRecord.digitPrefix, com.ibm.icu.impl.duration.TimeUnit.MINUTE, com.ibm.icu.impl.duration.impl.DataRecord.fiveMinutes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void appendCountValue(int arg0, int arg1, int arg2, java.lang.StringBuffer arg3) {
        // Байткод инструкций: 77
        // Вызовы методов: com.ibm.icu.impl.duration.impl.PeriodFormatterData.appendInteger, java.lang.StringBuffer.length, java.lang.StringBuffer.append, com.ibm.icu.impl.duration.impl.PeriodFormatterData.appendDigits и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.requiresDigitSeparator, com.ibm.icu.impl.duration.impl.DataRecord.decimalSep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendInteger(int arg0, int arg1, int arg2, java.lang.StringBuffer arg3) {
        // Байткод инструкций: 86
        // Вызовы методов: java.lang.StringBuffer.append, java.lang.StringBuffer.length, com.ibm.icu.impl.duration.impl.PeriodFormatterData.appendDigits, com.ibm.icu.impl.duration.impl.Utils.chineseNumber и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.numberNames, com.ibm.icu.impl.duration.impl.DataRecord.requiresDigitSeparator, com.ibm.icu.impl.duration.impl.DataRecord.numberSystem, com.ibm.icu.impl.duration.impl.Utils$ChineseDigits.TRADITIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendDigits(long arg0, int arg1, int arg2, java.lang.StringBuffer arg3) {
        // Байткод инструкций: 58
        // Числовые константы: 10, 10
        // Вызовы методов: java.lang.StringBuffer.append и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.zero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendSkippedUnit(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuffer.append
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.skippedUnitMarker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean appendUnitSeparator(com.ibm.icu.impl.duration.TimeUnit arg0, boolean arg1, boolean arg2, boolean arg3, java.lang.StringBuffer arg4) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.StringBuffer.append и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.unitSep, com.ibm.icu.impl.duration.impl.DataRecord.shortUnitSep, com.ibm.icu.impl.duration.impl.DataRecord.unitSepRequiresDP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int computeForm(com.ibm.icu.impl.duration.TimeUnit arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 317
        // Строковые константы: "pfd.cf unit: ", " count: ", " cv: " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.PrintStream.println, java.lang.Thread.dumpStack и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.PeriodFormatterData.trace, java.lang.System.err, com.ibm.icu.impl.duration.impl.PeriodFormatterData.dr, com.ibm.icu.impl.duration.impl.DataRecord.pl, com.ibm.icu.impl.duration.impl.DataRecord.fractionHandling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
