package com.ibm.icu.impl.duration.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/impl/ResourceBasedPeriodFormatterDataService.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ResourceBasedPeriodFormatterDataService extends com.ibm.icu.impl.duration.impl.PeriodFormatterDataService {

    // ========== ПОЛЯ ==========
    private java.util.Collection availableLocales;
    private com.ibm.icu.impl.duration.impl.PeriodFormatterData lastData;
    private java.lang.String lastLocale;
    private java.util.Map cache;
    private static final java.lang.String PATH = "data/";
    private static final com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService singleton;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.singleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ResourceBasedPeriodFormatterDataService() {
        // Байткод инструкций: 102
        // Строковые константы: "data/index.txt", "UTF-8", "#" и еще 1
        // Вызовы методов: com.ibm.icu.impl.duration.impl.PeriodFormatterDataService.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init>, java.lang.Object.getClass, com.ibm.icu.impl.ICUData.getRequiredStream и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.lastData, com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.lastLocale, com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.cache, com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.availableLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.duration.impl.PeriodFormatterData get(java.lang.String arg0) {
        // Байткод инструкций: 193
        // Строковые константы: "_", "test", "test" и еще 8
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.lang.String.equals, java.util.Map.get, java.util.Collection.contains и другие...
        // Доступ к полям: com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.lastLocale, com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.lastData, com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.cache, com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.availableLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getAvailableLocales() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.duration.impl.ResourceBasedPeriodFormatterDataService.availableLocales
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
