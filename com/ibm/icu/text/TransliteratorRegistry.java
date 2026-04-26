package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TransliteratorRegistry.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TransliteratorRegistry {

    // ========== ПОЛЯ ==========
    private static final char LOCALE_SEP = 95;
    private static final java.lang.String NO_VARIANT = "";
    private static final java.lang.String ANY = "Any";
    private java.util.Map registry;
    private java.util.Map specDAG;
    private java.util.List availableIDs;
    private static final boolean DEBUG = 0;

    // ========== МЕТОДЫ ==========

    public TransliteratorRegistry() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.Collections.synchronizedMap, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.registry, com.ibm.icu.text.TransliteratorRegistry.specDAG, com.ibm.icu.text.TransliteratorRegistry.availableIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.Transliterator get(java.lang.String arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.find, com.ibm.icu.text.TransliteratorRegistry.instantiateEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.String arg0, java.lang.Class arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.registerEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(java.lang.String arg0, com.ibm.icu.text.Transliterator$Factory arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.registerEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(java.lang.String arg0, java.lang.String arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry$ResourceEntry.<init>, com.ibm.icu.text.TransliteratorRegistry.registerEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry$AliasEntry.<init>, com.ibm.icu.text.TransliteratorRegistry.registerEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(java.lang.String arg0, com.ibm.icu.text.Transliterator arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.registerEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.text.TransliteratorIDParser.IDtoSTV, com.ibm.icu.text.TransliteratorIDParser.STVtoID, com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.remove, com.ibm.icu.text.TransliteratorRegistry.removeSTV
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.registry, com.ibm.icu.text.TransliteratorRegistry.availableIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Enumeration getAvailableIDs() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collections.enumeration, com.ibm.icu.text.TransliteratorRegistry$IDEnumeration.<init>
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.availableIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Enumeration getAvailableSources() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.enumeration, com.ibm.icu.text.TransliteratorRegistry$IDEnumeration.<init>
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.specDAG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Enumeration getAvailableTargets(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.get, com.ibm.icu.text.TransliteratorRegistry$IDEnumeration.<init>, java.util.Map.keySet, java.util.Collections.enumeration
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.specDAG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Enumeration getAvailableVariants(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.get, com.ibm.icu.text.TransliteratorRegistry$IDEnumeration.<init>, java.util.Collections.enumeration
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.specDAG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void registerEntry(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.Object arg3, boolean arg4) {
        // Байткод инструкций: 22
        // Строковые константы: "Any"
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.TransliteratorIDParser.STVtoID, com.ibm.icu.text.TransliteratorRegistry.registerEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void registerEntry(java.lang.String arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.text.TransliteratorIDParser.IDtoSTV, com.ibm.icu.text.TransliteratorIDParser.STVtoID, com.ibm.icu.text.TransliteratorRegistry.registerEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void registerEntry(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.Object arg4, boolean arg5) {
        // Байткод инструкций: 59
        // Вызовы методов: com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.put, com.ibm.icu.text.TransliteratorRegistry.registerSTV, java.util.List.contains, java.util.List.add и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.registry, com.ibm.icu.text.TransliteratorRegistry.availableIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void registerSTV(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 71
        // Вызовы методов: com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.get, java.util.HashMap.<init>, java.util.Collections.synchronizedMap, java.util.Map.put и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.specDAG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeSTV(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.get, java.util.List.remove, java.util.List.size, java.util.Map.remove и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.specDAG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object[] findInDynamicStore(com.ibm.icu.text.TransliteratorRegistry$Spec arg0, com.ibm.icu.text.TransliteratorRegistry$Spec arg1, java.lang.String arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry$Spec.get, com.ibm.icu.text.TransliteratorIDParser.STVtoID, com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.get
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object[] findInStaticStore(com.ibm.icu.text.TransliteratorRegistry$Spec arg0, com.ibm.icu.text.TransliteratorRegistry$Spec arg1, java.lang.String arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry$Spec.isLocale, com.ibm.icu.text.TransliteratorRegistry.findInBundle, com.ibm.icu.text.TransliteratorRegistry$Spec.getTop, com.ibm.icu.text.TransliteratorRegistry.registerEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object[] findInBundle(com.ibm.icu.text.TransliteratorRegistry$Spec arg0, com.ibm.icu.text.TransliteratorRegistry$Spec arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 111
        // Строковые константы: "TransliterateTo", "TransliterateFrom", "Transliterate"
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry$Spec.getBundle, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.TransliteratorRegistry$Spec.get, java.lang.String.toUpperCase и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object[] find(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.TransliteratorIDParser.IDtoSTV, com.ibm.icu.text.TransliteratorRegistry.find
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object[] find(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 84
        // Строковые константы: "", ""
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry$Spec.<init>, java.lang.String.length, com.ibm.icu.text.TransliteratorRegistry.findInDynamicStore, com.ibm.icu.text.TransliteratorRegistry.findInStaticStore, com.ibm.icu.text.TransliteratorRegistry$Spec.reset и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.Transliterator instantiateEntry(java.lang.String arg0, java.lang.Object[] arg1, java.lang.StringBuffer arg2) {
        // Байткод инструкций: 232
        // Строковые константы: "Any-Null", ";"
        // Вызовы методов: com.ibm.icu.text.RuleBasedTransliterator.<init>, java.lang.Class.newInstance, java.lang.StringBuffer.append, com.ibm.icu.text.Transliterator$Factory.getInstance, com.ibm.icu.text.TransliteratorRegistry$CompoundRBTEntry.getInstance и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$AliasEntry.alias, com.ibm.icu.text.TransliteratorRegistry$ResourceEntry.resource, com.ibm.icu.text.TransliteratorRegistry$ResourceEntry.direction, com.ibm.icu.text.TransliteratorRegistry$LocaleEntry.rule, com.ibm.icu.text.TransliteratorRegistry$LocaleEntry.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
