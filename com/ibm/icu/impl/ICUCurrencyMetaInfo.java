package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUCurrencyMetaInfo.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ICUCurrencyMetaInfo extends com.ibm.icu.text.CurrencyMetaInfo {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.ICUResourceBundle regionInfo;
    private com.ibm.icu.impl.ICUResourceBundle digitInfo;
    private static final long MASK = 4294967295;
    private static final int Region = 1;
    private static final int Currency = 2;
    private static final int Date = 4;
    private static final int Tender = 8;
    private static final int Everything = 2147483647;

    // ========== МЕТОДЫ ==========

    public ICUCurrencyMetaInfo() {
        // Байткод инструкций: 19
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "supplementalData", "CurrencyMap" и еще 1
        // Вызовы методов: com.ibm.icu.text.CurrencyMetaInfo.<init>, com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.findTopLevel
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.impl.ICUCurrencyMetaInfo.regionInfo, com.ibm.icu.impl.ICUCurrencyMetaInfo.digitInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List currencyInfo(com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyMetaInfo$InfoCollector.<init>, com.ibm.icu.impl.ICUCurrencyMetaInfo.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List currencies(com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyMetaInfo$CurrencyCollector.<init>, com.ibm.icu.impl.ICUCurrencyMetaInfo.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List regions(com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyMetaInfo$RegionCollector.<init>, com.ibm.icu.impl.ICUCurrencyMetaInfo.collect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CurrencyMetaInfo$CurrencyDigits currencyDigits(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUCurrencyMetaInfo.currencyDigits
        // Доступ к полям: com.ibm.icu.util.Currency$CurrencyUsage.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CurrencyMetaInfo$CurrencyDigits currencyDigits(java.lang.String arg0, com.ibm.icu.util.Currency$CurrencyUsage arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "DEFAULT"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.findWithFallback, com.ibm.icu.impl.ICUResourceBundle.getIntVector, com.ibm.icu.text.CurrencyMetaInfo$CurrencyDigits.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUCurrencyMetaInfo.digitInfo, com.ibm.icu.util.Currency$CurrencyUsage.CASH, com.ibm.icu.util.Currency$CurrencyUsage.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List collect(com.ibm.icu.impl.ICUCurrencyMetaInfo$Collector arg0, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter arg1) {
        // Байткод инструкций: 93
        // Числовые константы: -9223372036854775808, 9223372036854775807
        // Вызовы методов: com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.all, com.ibm.icu.impl.ICUCurrencyMetaInfo$Collector.collects, com.ibm.icu.impl.ICUResourceBundle.findWithFallback, com.ibm.icu.impl.ICUCurrencyMetaInfo.collectRegion, com.ibm.icu.impl.ICUResourceBundle.getSize и другие...
        // Доступ к полям: com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.region, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.currency, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.from, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.to, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.tenderOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void collectRegion(com.ibm.icu.impl.ICUCurrencyMetaInfo$Collector arg0, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter arg1, int arg2, com.ibm.icu.impl.ICUResourceBundle arg3) {
        // Байткод инструкций: 138
        // Строковые константы: "id", "from", "to" и еще 2
        // Числовые константы: -9223372036854775808, 9223372036854775807, -9223372036854775808, 9223372036854775807
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getKey, com.ibm.icu.impl.ICUCurrencyMetaInfo$Collector.collect, com.ibm.icu.impl.ICUResourceBundle.getSize, com.ibm.icu.impl.ICUResourceBundle.at, com.ibm.icu.impl.ICUResourceBundle.getString и другие...
        // Доступ к полям: com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.currency, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.from, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.to, com.ibm.icu.text.CurrencyMetaInfo$CurrencyFilter.tenderOnly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long getDate(com.ibm.icu.impl.ICUResourceBundle arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 22
        // Числовые константы: 4294967295
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getIntVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
