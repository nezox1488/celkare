package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/LocaleData.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LocaleData {

    // ========== ПОЛЯ ==========
    private static final java.lang.String MEASUREMENT_SYSTEM = "MeasurementSystem";
    private static final java.lang.String PAPER_SIZE = "PaperSize";
    private static final java.lang.String LOCALE_DISPLAY_PATTERN = "localeDisplayPattern";
    private static final java.lang.String PATTERN = "pattern";
    private static final java.lang.String SEPARATOR = "separator";
    private boolean noSubstitute;
    private com.ibm.icu.impl.ICUResourceBundle bundle;
    private com.ibm.icu.impl.ICUResourceBundle langBundle;
    public static final int ES_STANDARD = 0;
    public static final int ES_AUXILIARY = 1;
    public static final int ES_INDEX = 2;
    public static final int ES_CURRENCY = 3;
    public static final int ES_PUNCTUATION = 4;
    public static final int ES_COUNT = 5;
    public static final int QUOTATION_START = 0;
    public static final int QUOTATION_END = 1;
    public static final int ALT_QUOTATION_START = 2;
    public static final int ALT_QUOTATION_END = 3;
    public static final int DELIMITER_COUNT = 4;
    private static final java.lang.String[] DELIMITER_TYPES;
    private static com.ibm.icu.util.VersionInfo gCLDRVersion;

    // ========== МЕТОДЫ ==========

    private LocaleData() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.UnicodeSet getExemplarSet(com.ibm.icu.util.ULocale arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.LocaleData.getInstance, com.ibm.icu.util.LocaleData.getExemplarSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.UnicodeSet getExemplarSet(com.ibm.icu.util.ULocale arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.LocaleData.getInstance, com.ibm.icu.util.LocaleData.getExemplarSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet getExemplarSet(int arg0, int arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "ExemplarCharacters", "AuxExemplarCharacters", "ExemplarCharactersIndex" и еще 2
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.get, com.ibm.icu.impl.ICUResourceBundle.isRoot, com.ibm.icu.impl.ICUResourceBundle.getString, com.ibm.icu.text.UnicodeSet.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.LocaleData.noSubstitute, com.ibm.icu.text.UnicodeSet.EMPTY, com.ibm.icu.util.LocaleData.bundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.LocaleData getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "com/ibm/icu/impl/data/icudt66b..."
        // Вызовы методов: com.ibm.icu.util.LocaleData.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance
        // Доступ к полям: com.ibm.icu.util.LocaleData.bundle, com.ibm.icu.util.LocaleData.langBundle, com.ibm.icu.util.LocaleData.noSubstitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.LocaleData getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.LocaleData.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setNoSubstitute(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.util.LocaleData.noSubstitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getNoSubstitute() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.LocaleData.noSubstitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getDelimiter(int arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "delimiters"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.get, com.ibm.icu.impl.ICUResourceBundle.getWithFallback, com.ibm.icu.impl.ICUResourceBundle.isRoot, com.ibm.icu.impl.ICUResourceBundle.getString
        // Доступ к полям: com.ibm.icu.util.LocaleData.bundle, com.ibm.icu.util.LocaleData.DELIMITER_TYPES, com.ibm.icu.util.LocaleData.noSubstitute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.UResourceBundle measurementTypeBundleForLocale(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "supplementalData", "measurementData" и еще 1
        // Вызовы методов: com.ibm.icu.util.ULocale.getRegionForSupplementalData, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.LocaleData$MeasurementSystem getMeasurementSystem(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "MeasurementSystem"
        // Вызовы методов: com.ibm.icu.util.LocaleData.measurementTypeBundleForLocale, com.ibm.icu.util.UResourceBundle.getInt
        // Доступ к полям: com.ibm.icu.util.LocaleData$MeasurementSystem.SI, com.ibm.icu.util.LocaleData$MeasurementSystem.US, com.ibm.icu.util.LocaleData$MeasurementSystem.UK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.util.LocaleData$PaperSize getPaperSize(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "PaperSize"
        // Вызовы методов: com.ibm.icu.util.LocaleData.measurementTypeBundleForLocale, com.ibm.icu.util.UResourceBundle.getIntVector, com.ibm.icu.util.LocaleData$PaperSize.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleDisplayPattern() {
        // Байткод инструкций: 12
        // Строковые константы: "localeDisplayPattern", "pattern"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.get, com.ibm.icu.impl.ICUResourceBundle.getStringWithFallback
        // Доступ к полям: com.ibm.icu.util.LocaleData.langBundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLocaleSeparator() {
        // Байткод инструкций: 40
        // Строковые константы: "{0}", "{1}", "localeDisplayPattern" и еще 1
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.get, com.ibm.icu.impl.ICUResourceBundle.getStringWithFallback, java.lang.String.indexOf, java.lang.String.length, java.lang.String.substring
        // Доступ к полям: com.ibm.icu.util.LocaleData.langBundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.VersionInfo getCLDRVersion() {
        // Байткод инструкций: 18
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "supplementalData", "cldrVersion"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getString, com.ibm.icu.util.VersionInfo.getInstance
        // Доступ к полям: com.ibm.icu.util.LocaleData.gCLDRVersion, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
