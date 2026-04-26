package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/LocalizedNumberFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LocalizedNumberFormatter extends com.ibm.icu.number.NumberFormatterSettings {

    // ========== ПОЛЯ ==========
    static final java.util.concurrent.atomic.AtomicLongFieldUpdater callCount;
    volatile long callCountInternal;
    volatile com.ibm.icu.number.LocalizedNumberFormatter savedWithUnit;
    volatile com.ibm.icu.number.NumberFormatterImpl compiled;

    // ========== МЕТОДЫ ==========

    LocalizedNumberFormatter(com.ibm.icu.number.NumberFormatterSettings arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.number.FormattedNumber format(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>, com.ibm.icu.number.LocalizedNumberFormatter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.FormattedNumber format(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>, com.ibm.icu.number.LocalizedNumberFormatter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.FormattedNumber format(java.lang.Number arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>, com.ibm.icu.number.LocalizedNumberFormatter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.FormattedNumber format(com.ibm.icu.util.Measure arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.ibm.icu.util.Measure.getUnit, com.ibm.icu.util.Measure.getNumber, com.ibm.icu.number.LocalizedNumberFormatter.resolve, java.util.Objects.equals, com.ibm.icu.number.LocalizedNumberFormatter.format
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.unit, com.ibm.icu.number.LocalizedNumberFormatter.savedWithUnit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.Format toFormat() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.resolve, com.ibm.icu.impl.number.LocalizedNumberFormatterAsFormat.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.loc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.number.FormattedNumber format(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.<init>, com.ibm.icu.number.LocalizedNumberFormatter.formatImpl, com.ibm.icu.number.FormattedNumber.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatImpl(com.ibm.icu.impl.number.DecimalQuantity arg0, com.ibm.icu.impl.FormattedStringBuilder arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.computeCompiled, com.ibm.icu.number.NumberFormatterImpl.format, com.ibm.icu.number.LocalizedNumberFormatter.resolve, com.ibm.icu.number.NumberFormatterImpl.formatStatic
        // Доступ к полям: com.ibm.icu.number.LocalizedNumberFormatter.compiled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getAffixImpl(boolean arg0, boolean arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.<init>, com.ibm.icu.number.LocalizedNumberFormatter.computeCompiled, com.ibm.icu.number.NumberFormatterImpl.getPrefixSuffix, com.ibm.icu.number.LocalizedNumberFormatter.resolve, com.ibm.icu.number.NumberFormatterImpl.getPrefixSuffixStatic и другие...
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.OTHER, com.ibm.icu.number.LocalizedNumberFormatter.compiled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean computeCompiled() {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.resolve, java.util.concurrent.atomic.AtomicLongFieldUpdater.incrementAndGet, java.lang.Long.longValue, com.ibm.icu.number.NumberFormatterImpl.<init>
        // Доступ к полям: com.ibm.icu.number.LocalizedNumberFormatter.callCount, com.ibm.icu.impl.number.MacroProps.threshold, com.ibm.icu.number.LocalizedNumberFormatter.compiled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.ibm.icu.number.LocalizedNumberFormatter create(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.number.NumberFormatterSettings create(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.LocalizedNumberFormatter.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
