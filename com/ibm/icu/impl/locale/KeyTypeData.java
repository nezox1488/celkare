package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/KeyTypeData.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class KeyTypeData {

    // ========== ПОЛЯ ==========
    static java.util.Set DEPRECATED_KEYS;
    static java.util.Map VALUE_TYPES;
    static java.util.Map DEPRECATED_KEY_TYPES;
    private static final java.lang.Object[][] KEY_DATA;
    private static final java.util.Map KEYMAP;
    private static java.util.Map BCP47_KEYS;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public KeyTypeData() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String toBcpKey(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString, java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData.KEYMAP, com.ibm.icu.impl.locale.KeyTypeData$KeyData.bcpId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toLegacyKey(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.locale.AsciiUtil.toLowerString, java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData.KEYMAP, com.ibm.icu.impl.locale.KeyTypeData$KeyData.legacyId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toBcpType(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.util.Output arg2, com.ibm.icu.util.Output arg3) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Boolean.valueOf, com.ibm.icu.impl.locale.AsciiUtil.toLowerString, java.util.Map.get, java.util.EnumSet.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.util.Output.value, com.ibm.icu.impl.locale.KeyTypeData.KEYMAP, java.lang.Boolean.TRUE, com.ibm.icu.impl.locale.KeyTypeData$KeyData.typeMap, com.ibm.icu.impl.locale.KeyTypeData$Type.bcpId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toLegacyType(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.util.Output arg2, com.ibm.icu.util.Output arg3) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Boolean.valueOf, com.ibm.icu.impl.locale.AsciiUtil.toLowerString, java.util.Map.get, java.util.EnumSet.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.util.Output.value, com.ibm.icu.impl.locale.KeyTypeData.KEYMAP, java.lang.Boolean.TRUE, com.ibm.icu.impl.locale.KeyTypeData$KeyData.typeMap, com.ibm.icu.impl.locale.KeyTypeData$Type.legacyId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void initFromResourceBundle() {
        // Байткод инструкций: 429
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "keyTypeData", "keyInfo" и еще 6
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.impl.locale.KeyTypeData.getKeyInfo, com.ibm.icu.impl.locale.KeyTypeData.getTypeInfo, com.ibm.icu.util.UResourceBundle.getIterator и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.impl.ICUResourceBundle$OpenType.DIRECT, com.ibm.icu.impl.locale.KeyTypeData.$assertionsDisabled, com.ibm.icu.impl.locale.KeyTypeData.KEYMAP, com.ibm.icu.impl.locale.KeyTypeData.BCP47_KEYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void getKeyInfo(com.ibm.icu.util.UResourceBundle arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.LinkedHashSet.<init>, java.util.LinkedHashMap.<init>, com.ibm.icu.util.UResourceBundle.getIterator, com.ibm.icu.util.UResourceBundleIterator.hasNext, com.ibm.icu.util.UResourceBundleIterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData$1.$SwitchMap$com$ibm$icu$impl$locale$KeyTypeData$KeyInfoType, com.ibm.icu.impl.locale.KeyTypeData.DEPRECATED_KEYS, com.ibm.icu.impl.locale.KeyTypeData.VALUE_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void getTypeInfo(com.ibm.icu.util.UResourceBundle arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: java.util.LinkedHashMap.<init>, com.ibm.icu.util.UResourceBundle.getIterator, com.ibm.icu.util.UResourceBundleIterator.hasNext, com.ibm.icu.util.UResourceBundleIterator.next, com.ibm.icu.util.UResourceBundle.getKey и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData$1.$SwitchMap$com$ibm$icu$impl$locale$KeyTypeData$TypeInfoType, com.ibm.icu.impl.locale.KeyTypeData.DEPRECATED_KEY_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void initFromTables() {
        // Байткод инструкций: 364
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.get, java.util.HashSet.<init>, java.util.Map.put, java.util.Set.add и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData.KEY_DATA, com.ibm.icu.impl.locale.KeyTypeData.$assertionsDisabled, com.ibm.icu.impl.locale.KeyTypeData.KEYMAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Set getBcp47Keys() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Map.keySet
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData.BCP47_KEYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set getBcp47KeyTypes(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData.BCP47_KEYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isDeprecated(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData.DEPRECATED_KEYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isDeprecated(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Map.get, java.util.Set.contains
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData.DEPRECATED_KEY_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.ibm.icu.impl.locale.KeyTypeData$ValueType getValueType(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.locale.KeyTypeData.VALUE_TYPES, com.ibm.icu.impl.locale.KeyTypeData$ValueType.single
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
