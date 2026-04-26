package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/BasicPeriodBuilderFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class BasicPeriodBuilderFactory implements com.ibm.icu.impl.duration.PeriodBuilderFactory {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.duration.impl.PeriodFormatterDataService field46;
    private com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings settings;
    private static final short allBits = 255;

    // ========== МЕТОДЫ ==========

    BasicPeriodBuilderFactory(com.ibm.icu.impl.duration.impl.PeriodFormatterDataService arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.ds, com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long approximateDurationOf(com.ibm.icu.impl.duration.TimeUnit arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.duration.TimeUnit.approxDurations, com.ibm.icu.impl.duration.TimeUnit.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.ibm.icu.impl.duration.PeriodBuilderFactory setAvailableUnitRange(com.ibm.icu.impl.duration.TimeUnit arg0, com.ibm.icu.impl.duration.TimeUnit arg1) {
        // Байткод инструкций: 48
        // Строковые константы: "range ", " to ", " is empty"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setUnits
        // Доступ к полям: com.ibm.icu.impl.duration.TimeUnit.ordinal, com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilderFactory setUnitIsAvailable(com.ibm.icu.impl.duration.TimeUnit arg0, boolean arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setUnits
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings, com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.uset, com.ibm.icu.impl.duration.TimeUnit.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilderFactory setMaxLimit(float arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setMaxLimit
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilderFactory setMinLimit(float arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setMinLimit
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilderFactory setAllowZero(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setAllowZero
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilderFactory setWeeksAloneOnly(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setWeeksAloneOnly
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilderFactory setAllowMilliseconds(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setAllowMilliseconds
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilderFactory setLocale(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setLocale
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilderFactory setTimeZone(java.util.TimeZone arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings getSettings() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.effectiveSet, com.ibm.icu.impl.duration.BasicPeriodBuilderFactory$Settings.setInUse
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilder getFixedUnitBuilder(com.ibm.icu.impl.duration.TimeUnit arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.getSettings, com.ibm.icu.impl.duration.FixedUnitBuilder.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilder getSingleUnitBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.getSettings, com.ibm.icu.impl.duration.SingleUnitBuilder.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilder getOneOrTwoUnitBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.getSettings, com.ibm.icu.impl.duration.OneOrTwoUnitBuilder.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodBuilder getMultiUnitBuilder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.getSettings, com.ibm.icu.impl.duration.MultiUnitBuilder.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.impl.duration.impl.PeriodFormatterDataService access$000(com.ibm.icu.impl.duration.BasicPeriodBuilderFactory arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodBuilderFactory.ds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
