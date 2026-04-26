package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Transliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Transliterator implements com.ibm.icu.text.StringTransform {

    // ========== ПОЛЯ ==========
    public static final int FORWARD = 0;
    public static final int REVERSE = 1;
    private java.lang.String ID;
    private com.ibm.icu.text.UnicodeSet filter;
    private int maximumContextLength;
    private static com.ibm.icu.text.TransliteratorRegistry registry;
    private static java.util.Map displayNameCache;
    private static final java.lang.String RB_DISPLAY_NAME_PREFIX = "%Translit%%";
    private static final java.lang.String RB_SCRIPT_DISPLAY_NAME_PREFIX = "%Translit%";
    private static final java.lang.String RB_DISPLAY_NAME_PATTERN = "TransliteratorNamePattern";
    static final char ID_DELIM = 59;
    static final char ID_SEP = 45;
    static final char VARIANT_SEP = 47;
    static final boolean DEBUG = 0;
    private static final java.lang.String ROOT = "root";
    private static final java.lang.String RB_RULE_BASED_IDS = "RuleBasedTransliteratorIDs";

    // ========== МЕТОДЫ ==========

    protected Transliterator(java.lang.String arg0, com.ibm.icu.text.UnicodeFilter arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, com.ibm.icu.text.Transliterator.setFilter
        // Доступ к полям: com.ibm.icu.text.Transliterator.maximumContextLength, com.ibm.icu.text.Transliterator.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int transliterate(com.ibm.icu.text.Replaceable arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, com.ibm.icu.text.Transliterator$Position.<init>, com.ibm.icu.text.Transliterator.filteredTransliterate
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void transliterate(com.ibm.icu.text.Replaceable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, com.ibm.icu.text.Transliterator.transliterate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String transliterate(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.ReplaceableString.<init>, com.ibm.icu.text.Transliterator.transliterate, com.ibm.icu.text.ReplaceableString.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void transliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, java.lang.String arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, com.ibm.icu.text.Transliterator$Position.validate, com.ibm.icu.text.Replaceable.replace, java.lang.String.length, com.ibm.icu.text.Replaceable.charAt
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.Transliterator$Position.contextLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void transliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UTF16.valueOf, com.ibm.icu.text.Transliterator.transliterate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void transliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.Transliterator.transliterate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void finishTransliteration(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, com.ibm.icu.text.Transliterator$Position.validate, com.ibm.icu.text.Transliterator.filteredTransliterate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2);

    private void filteredTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 292
        // Строковые константы: "", "", "ERROR: Incomplete non-incremen..."
        // Вызовы методов: com.ibm.icu.text.Transliterator.handleTransliterate, com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.text.Replaceable.length и другие...
        // Доступ к полям: com.ibm.icu.text.Transliterator.filter, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.contextLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void filteredTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Transliterator.filteredTransliterate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getMaximumContextLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Transliterator.maximumContextLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void setMaximumContextLength(int arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Invalid context length "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.Transliterator.maximumContextLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getID() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Transliterator.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setID(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.Transliterator.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final java.lang.String getDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.Transliterator.getDisplayName
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayName(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.Transliterator.getDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDisplayName(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 169
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "", "%Translit%%" и еще 2
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.text.TransliteratorIDParser.IDtoSTV, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.Transliterator.displayNameCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeFilter getFilter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.Transliterator.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFilter(com.ibm.icu.text.UnicodeFilter arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.freeze, com.ibm.icu.text.UnicodeFilter.addMatchSetTo
        // Доступ к полям: com.ibm.icu.text.Transliterator.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final com.ibm.icu.text.Transliterator getInstance(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.Transliterator.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Transliterator getInstance(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 74
        // Строковые константы: "Invalid ID ", ";"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.util.ArrayList.<init>, com.ibm.icu.text.TransliteratorIDParser.parseCompoundID, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.Transliterator getBasicInstance(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuffer.<init>, com.ibm.icu.text.TransliteratorRegistry.get, java.lang.StringBuffer.length, java.lang.StringBuffer.toString, com.ibm.icu.text.Transliterator.getInstance
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.Transliterator createFromRules(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 194
        // Строковые константы: ";", "%Pass"
        // Вызовы методов: com.ibm.icu.text.TransliteratorParser.<init>, com.ibm.icu.text.TransliteratorParser.parse, java.util.List.size, com.ibm.icu.text.NullTransliterator.<init>, java.util.List.get и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorParser.idBlockVector, com.ibm.icu.text.TransliteratorParser.dataVector, com.ibm.icu.text.TransliteratorParser.compoundFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toRules(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.Transliterator.baseToRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.String baseToRules(boolean arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "::", "::"
        // Вызовы методов: java.lang.StringBuffer.<init>, com.ibm.icu.text.Transliterator.getID, java.lang.String.length, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.impl.Utility.escapeUnprintable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.Transliterator[] getElements() {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.CompoundTransliterator.getCount, com.ibm.icu.text.CompoundTransliterator.getTransliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.UnicodeSet getSourceSet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.Transliterator.getFilterAsUnicodeSet, com.ibm.icu.text.Transliterator.addSourceTargetSet
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.ALL_CODE_POINTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.ibm.icu.text.UnicodeSet handleGetSourceSet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.UnicodeSet getTargetSet() {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.Transliterator.getFilterAsUnicodeSet, com.ibm.icu.text.Transliterator.addSourceTargetSet
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.ALL_CODE_POINTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.text.Transliterator.getFilterAsUnicodeSet, com.ibm.icu.text.Transliterator.handleGetSourceSet, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.retainAll, com.ibm.icu.text.UnicodeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.UnicodeSet getFilterAsUnicodeSet(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.addMatchSetTo, com.ibm.icu.text.UnicodeSet.retainAll, com.ibm.icu.text.UnicodeSet.freeze
        // Доступ к полям: com.ibm.icu.text.Transliterator.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.text.Transliterator getInverse() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Transliterator.getInstance
        // Доступ к полям: com.ibm.icu.text.Transliterator.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void registerClass(java.lang.String arg0, java.lang.Class arg1, java.lang.String arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.put, com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.put
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry, com.ibm.icu.text.Transliterator.displayNameCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registerFactory(java.lang.String arg0, com.ibm.icu.text.Transliterator$Factory arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.put
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registerInstance(com.ibm.icu.text.Transliterator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Transliterator.getID, com.ibm.icu.text.TransliteratorRegistry.put
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void registerInstance(com.ibm.icu.text.Transliterator arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Transliterator.getID, com.ibm.icu.text.TransliteratorRegistry.put
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void registerAlias(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.put
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void registerSpecialInverse(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TransliteratorIDParser.registerSpecialInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unregister(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.remove, com.ibm.icu.text.TransliteratorRegistry.remove
        // Доступ к полям: com.ibm.icu.text.Transliterator.displayNameCache, com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final java.util.Enumeration getAvailableIDs() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.getAvailableIDs
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.util.Enumeration getAvailableSources() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.getAvailableSources
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.util.Enumeration getAvailableTargets(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.getAvailableTargets
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.util.Enumeration getAvailableVariants(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry.getAvailableVariants
        // Доступ к полям: com.ibm.icu.text.Transliterator.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void registerAny() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.text.AnyTransliterator.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String transform(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.Transliterator.transliterate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object transform(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.Transliterator.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
