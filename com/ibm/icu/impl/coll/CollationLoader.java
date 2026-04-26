package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationLoader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationLoader {

    // ========== ПОЛЯ ==========
    private static volatile java.lang.String rootRules;

    // ========== МЕТОДЫ ==========

    private CollationLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void loadRootRules() {
        // Байткод инструкций: 33
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "UCARules"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.getString
        // Доступ к полям: com.ibm.icu.impl.coll.CollationLoader.rootRules, com.ibm.icu.util.ULocale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getRootRules() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.coll.CollationLoader.loadRootRules
        // Доступ к полям: com.ibm.icu.impl.coll.CollationLoader.rootRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String loadRules(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "collations/", "Sequence"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.coll.CollationLoader$ASCII.toLowerCase, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final com.ibm.icu.util.UResourceBundle findWithFallback(com.ibm.icu.util.UResourceBundle arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.findWithFallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.coll.CollationTailoring loadTailoring(com.ibm.icu.util.ULocale arg0, com.ibm.icu.util.Output arg1) {
        // Байткод инструкций: 276
        // Строковые константы: "root", "com/ibm/icu/impl/data/icudt66b...", "root" и еще 19
        // Вызовы методов: com.ibm.icu.impl.coll.CollationRoot.getRoot, com.ibm.icu.util.ULocale.getName, java.lang.String.length, java.lang.String.equals, com.ibm.icu.impl.ICUResourceBundle.getBundleInstance и другие...
        // Доступ к полям: com.ibm.icu.util.ULocale.ROOT, com.ibm.icu.util.Output.value, com.ibm.icu.impl.ICUResourceBundle$OpenType.LOCALE_ROOT, com.ibm.icu.impl.coll.CollationTailoring.settings, com.ibm.icu.impl.coll.CollationTailoring.actualLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
