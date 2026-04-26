package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ResourceBundleWrapper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ResourceBundleWrapper extends com.ibm.icu.util.UResourceBundle {

    // ========== ПОЛЯ ==========
    private java.util.ResourceBundle bundle;
    private java.lang.String localeID;
    private java.lang.String baseName;
    private java.util.List keys;
    private static com.ibm.icu.impl.CacheBase BUNDLE_CACHE;
    private static final boolean DEBUG;

    // ========== МЕТОДЫ ==========

    private ResourceBundleWrapper(java.util.ResourceBundle arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.<init>
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.bundle, com.ibm.icu.impl.ResourceBundleWrapper.localeID, com.ibm.icu.impl.ResourceBundleWrapper.baseName, com.ibm.icu.impl.ResourceBundleWrapper.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object handleGetObject(java.lang.String arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "Can't find resource for bundle...", ", key "
        // Вызовы методов: java.util.ResourceBundle.getObject, com.ibm.icu.impl.ResourceBundleWrapper.getParent, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.bundle, com.ibm.icu.impl.ResourceBundleWrapper.baseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Enumeration getKeys() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.enumeration
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initKeysVector() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.ArrayList.<init>, java.util.ResourceBundle.getKeys, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, java.util.List.contains
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.keys, com.ibm.icu.impl.ResourceBundleWrapper.bundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getLocaleID() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getBaseName() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName, java.lang.String.replace
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.bundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.ULocale getULocale() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.<init>
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.UResourceBundle getParent() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.ResourceBundleWrapper getBundleInstance(java.lang.String arg0, java.lang.String arg1, java.lang.ClassLoader arg2, boolean arg3) {
        // Байткод инструкций: 57
        // Строковые константы: "_", "/", "Could not find the bundle " и еще 2
        // Вызовы методов: com.ibm.icu.impl.ClassLoaderUtil.getClassLoader, com.ibm.icu.impl.ResourceBundleWrapper.instantiateBundle, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.getBaseName, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean localeIDStartsWithLangSubtag(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.ibm.icu.impl.ResourceBundleWrapper instantiateBundle(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.ClassLoader arg3, boolean arg4) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.String.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.ResourceBundleWrapper$2.<init>
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.BUNDLE_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.impl.ResourceBundleWrapper access$100(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.ClassLoader arg3, boolean arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.ResourceBundleWrapper.instantiateBundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ResourceBundleWrapper(java.util.ResourceBundle arg0, com.ibm.icu.impl.ResourceBundleWrapper$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ResourceBundleWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(com.ibm.icu.impl.ResourceBundleWrapper arg0, java.util.ResourceBundle arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ResourceBundleWrapper.setParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String access$402(com.ibm.icu.impl.ResourceBundleWrapper arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.baseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$502(com.ibm.icu.impl.ResourceBundleWrapper arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.localeID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$600() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.ResourceBundleWrapper.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$700(com.ibm.icu.impl.ResourceBundleWrapper arg0, java.util.ResourceBundle arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ResourceBundleWrapper.setParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$800(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ResourceBundleWrapper.localeIDStartsWithLangSubtag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$900(com.ibm.icu.impl.ResourceBundleWrapper arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.ResourceBundleWrapper.initKeysVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
