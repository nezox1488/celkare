package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/PeriodBuilderImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class PeriodBuilderImpl implements com.ibm.icu.impl.duration.PeriodBuilder {

    // ========== ПОЛЯ ==========
    protected com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings settings;

    // ========== МЕТОДЫ ==========

    public com.ibm.icu.impl.duration.Period create(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.impl.duration.PeriodBuilderImpl.createWithReferenceDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long approximateDurationOf(com.ibm.icu.impl.duration.TimeUnit arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.approximateDurationOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.ibm.icu.impl.duration.Period createWithReferenceDate(long arg0, long arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.createLimited, com.ibm.icu.impl.duration.PeriodBuilderImpl.handleCreate, com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.effectiveMinUnit, com.ibm.icu.impl.duration.Period.lessThan, com.ibm.icu.impl.duration.Period.inPast
        // Доступ к полям: com.ibm.icu.impl.duration.PeriodBuilderImpl.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilder withTimeZone(java.util.TimeZone arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilder withLocale(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setLocale, com.ibm.icu.impl.duration.PeriodBuilderImpl.withSettings
        // Доступ к полям: com.ibm.icu.impl.duration.PeriodBuilderImpl.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.ibm.icu.impl.duration.PeriodBuilder withSettings(com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings arg0);

    protected abstract com.ibm.icu.impl.duration.Period handleCreate(long arg0, long arg1, boolean arg2);

    protected PeriodBuilderImpl(com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.PeriodBuilderImpl.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
