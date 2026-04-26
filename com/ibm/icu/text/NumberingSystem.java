package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NumberingSystem.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class NumberingSystem {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] OTHER_NS_KEYWORDS;
    public static final com.ibm.icu.text.NumberingSystem LATIN;
    private java.lang.String desc;
    private int radix;
    private boolean algorithmic;
    private java.lang.String name;
    private static com.ibm.icu.impl.CacheBase cachedLocaleData;
    private static com.ibm.icu.impl.CacheBase cachedStringData;

    // ========== МЕТОДЫ ==========

    public NumberingSystem() {
        // Байткод инструкций: 15
        // Строковые константы: "0123456789", "latn"
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.NumberingSystem.radix, com.ibm.icu.text.NumberingSystem.algorithmic, com.ibm.icu.text.NumberingSystem.desc, com.ibm.icu.text.NumberingSystem.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.NumberingSystem getInstance(int arg0, boolean arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.NumberingSystem.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.NumberingSystem getInstance(java.lang.String arg0, int arg1, boolean arg2, java.lang.String arg3) {
        // Байткод инструкций: 46
        // Строковые константы: "Invalid radix for numbering sy...", "Invalid digit string for numbe..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.length, java.lang.String.codePointCount, com.ibm.icu.text.NumberingSystem.isValidDigitString, com.ibm.icu.text.NumberingSystem.<init>
        // Доступ к полям: com.ibm.icu.text.NumberingSystem.radix, com.ibm.icu.text.NumberingSystem.algorithmic, com.ibm.icu.text.NumberingSystem.desc, com.ibm.icu.text.NumberingSystem.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberingSystem getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.NumberingSystem.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberingSystem getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 80
        // Строковые константы: "numbers", "default", "default" и еще 1
        // Вызовы методов: com.ibm.icu.util.ULocale.getKeywordValue, java.lang.String.equals, com.ibm.icu.text.NumberingSystem.getInstanceByName, com.ibm.icu.util.ULocale.getBaseName, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.NumberingSystem.OTHER_NS_KEYWORDS, com.ibm.icu.text.NumberingSystem.cachedLocaleData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.NumberingSystem lookupInstanceByLocale(com.ibm.icu.text.NumberingSystem$LocaleLookupData arg0) {
        // Байткод инструкций: 78
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "NumberElements", "native" и еще 4
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.getWithFallback, com.ibm.icu.text.NumberingSystem.<init>, com.ibm.icu.impl.ICUResourceBundle.getStringWithFallback, java.lang.String.equals и другие...
        // Доступ к полям: com.ibm.icu.text.NumberingSystem$LocaleLookupData.locale, com.ibm.icu.text.NumberingSystem$LocaleLookupData.numbersKeyword
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberingSystem getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.NumberingSystem.getInstance
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.NumberingSystem getInstanceByName(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.CacheBase.getInstance
        // Доступ к полям: com.ibm.icu.text.NumberingSystem.cachedStringData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.NumberingSystem lookupInstanceByName(java.lang.String arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "numberingSystems", "numberingSystems" и еще 3
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getString, com.ibm.icu.util.UResourceBundle.getInt, com.ibm.icu.text.NumberingSystem.getInstance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getAvailableNames() {
        // Байткод инструкций: 38
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "numberingSystems", "numberingSystems"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, java.util.ArrayList.<init>, com.ibm.icu.util.UResourceBundle.getIterator, com.ibm.icu.util.UResourceBundleIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isValidDigitString(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getRadix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberingSystem.radix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getDescription() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberingSystem.desc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberingSystem.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAlgorithmic() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumberingSystem.algorithmic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.ibm.icu.text.NumberingSystem access$000(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.NumberingSystem.lookupInstanceByName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
