package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/BasicPeriodFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class BasicPeriodFormatter implements com.ibm.icu.impl.duration.PeriodFormatter {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.duration.BasicPeriodFormatterFactory factory;
    private java.lang.String localeName;
    private com.ibm.icu.impl.duration.impl.PeriodFormatterData data;
    private com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations customs;

    // ========== МЕТОДЫ ==========

    BasicPeriodFormatter(com.ibm.icu.impl.duration.BasicPeriodFormatterFactory arg0, java.lang.String arg1, com.ibm.icu.impl.duration.impl.PeriodFormatterData arg2, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatter.factory, com.ibm.icu.impl.duration.BasicPeriodFormatter.localeName, com.ibm.icu.impl.duration.BasicPeriodFormatter.data, com.ibm.icu.impl.duration.BasicPeriodFormatter.customs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String format(com.ibm.icu.impl.duration.Period arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "period is not set"
        // Вызовы методов: com.ibm.icu.impl.duration.Period.isSet, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.duration.BasicPeriodFormatter.format
        // Доступ к полям: com.ibm.icu.impl.duration.Period.timeLimit, com.ibm.icu.impl.duration.Period.inFuture, com.ibm.icu.impl.duration.Period.counts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodFormatter withLocale(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.getData, com.ibm.icu.impl.duration.BasicPeriodFormatter.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatter.localeName, com.ibm.icu.impl.duration.BasicPeriodFormatter.factory, com.ibm.icu.impl.duration.BasicPeriodFormatter.customs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String format(int arg0, boolean arg1, int[] arg2) {
        // Байткод инструкций: 434
        // Вызовы методов: com.ibm.icu.impl.duration.impl.PeriodFormatterData.allowZero, com.ibm.icu.impl.duration.impl.PeriodFormatterData.useMilliseconds, java.lang.StringBuffer.<init>, com.ibm.icu.impl.duration.impl.PeriodFormatterData.appendPrefix, com.ibm.icu.impl.duration.impl.PeriodFormatterData.appendSkippedUnit и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatter.data, com.ibm.icu.impl.duration.TimeUnit.MILLISECOND, com.ibm.icu.impl.duration.TimeUnit.ordinal, com.ibm.icu.impl.duration.TimeUnit.SECOND, com.ibm.icu.impl.duration.BasicPeriodFormatter.customs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
