package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/BasicPeriodFormatterFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BasicPeriodFormatterFactory implements com.ibm.icu.impl.duration.PeriodFormatterFactory {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.impl.duration.impl.PeriodFormatterDataService field46;
    private com.ibm.icu.impl.duration.impl.PeriodFormatterData data;
    private com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations customizations;
    private boolean customizationsInUse;
    private java.lang.String localeName;

    // ========== МЕТОДЫ ==========

    BasicPeriodFormatterFactory(com.ibm.icu.impl.duration.impl.PeriodFormatterDataService arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.<init>, java.util.Locale.getDefault, java.util.Locale.toString
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.ds, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizations, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.localeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.duration.BasicPeriodFormatterFactory getDefault() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterService.getInstance, com.ibm.icu.impl.duration.BasicPeriodFormatterService.newPeriodFormatterFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodFormatterFactory setLocale(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.data, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.localeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.duration.PeriodFormatterFactory setDisplayLimit(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.updateCustomizations
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.displayLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getDisplayLimit() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizations, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.displayLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.duration.PeriodFormatterFactory setDisplayPastFuture(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.updateCustomizations
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.displayDirection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getDisplayPastFuture() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizations, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.displayDirection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.duration.PeriodFormatterFactory setSeparatorVariant(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.updateCustomizations
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.separatorVariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSeparatorVariant() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizations, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.separatorVariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.duration.PeriodFormatterFactory setUnitVariant(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.updateCustomizations
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.unitVariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getUnitVariant() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizations, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.unitVariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.duration.PeriodFormatterFactory setCountVariant(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.updateCustomizations
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.countVariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCountVariant() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizations, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.countVariant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.impl.duration.PeriodFormatter getFormatter() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.getData, com.ibm.icu.impl.duration.BasicPeriodFormatter.<init>
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizationsInUse, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.localeName, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations updateCustomizations() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory$Customizations.copy
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizationsInUse, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.customizations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.duration.impl.PeriodFormatterData getData() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.duration.impl.PeriodFormatterDataService.get
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.data, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.ds, com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.localeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.duration.impl.PeriodFormatterData getData(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.duration.impl.PeriodFormatterDataService.get
        // Доступ к полям: com.ibm.icu.impl.duration.BasicPeriodFormatterFactory.ds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
