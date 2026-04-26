package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/AnyTransliterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class AnyTransliterator extends com.ibm.icu.text.Transliterator {

    // ========== ПОЛЯ ==========
    static final char TARGET_SEP = 45;
    static final char VARIANT_SEP = 47;
    static final java.lang.String ANY = "Any";
    static final java.lang.String NULL_ID = "Null";
    static final java.lang.String LATIN_PIVOT = "-Latin;Latin-";
    private java.util.concurrent.ConcurrentHashMap cache;
    private java.lang.String target;
    private int targetScript;
    private com.ibm.icu.text.Transliterator widthFix;

    // ========== МЕТОДЫ ==========

    protected void handleTransliterate(com.ibm.icu.text.Replaceable arg0, com.ibm.icu.text.Transliterator$Position arg1, boolean arg2) {
        // Байткод инструкций: 94
        // Вызовы методов: com.ibm.icu.text.AnyTransliterator$ScriptRunIterator.<init>, com.ibm.icu.text.AnyTransliterator$ScriptRunIterator.next, com.ibm.icu.text.AnyTransliterator.getTransliterator, java.lang.Math.max, java.lang.Math.min и другие...
        // Доступ к полям: com.ibm.icu.text.Transliterator$Position.start, com.ibm.icu.text.Transliterator$Position.limit, com.ibm.icu.text.Transliterator$Position.contextStart, com.ibm.icu.text.Transliterator$Position.contextLimit, com.ibm.icu.text.AnyTransliterator$ScriptRunIterator.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private AnyTransliterator(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 36
        // Строковые константы: "[[:dt=Nar:][:dt=Wide:]] nfkd"
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>, com.ibm.icu.text.Transliterator.getInstance, java.util.concurrent.ConcurrentHashMap.<init>, java.lang.String.length, java.lang.StringBuilder.<init>
        // Доступ к полям: com.ibm.icu.text.AnyTransliterator.widthFix, com.ibm.icu.text.AnyTransliterator.targetScript, com.ibm.icu.text.AnyTransliterator.cache, com.ibm.icu.text.AnyTransliterator.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AnyTransliterator(java.lang.String arg0, com.ibm.icu.text.UnicodeFilter arg1, java.lang.String arg2, int arg3, com.ibm.icu.text.Transliterator arg4, java.util.concurrent.ConcurrentHashMap arg5) {
        // Байткод инструкций: 18
        // Строковые константы: "[[:dt=Nar:][:dt=Wide:]] nfkd"
        // Вызовы методов: com.ibm.icu.text.Transliterator.<init>, com.ibm.icu.text.Transliterator.getInstance
        // Доступ к полям: com.ibm.icu.text.AnyTransliterator.widthFix, com.ibm.icu.text.AnyTransliterator.targetScript, com.ibm.icu.text.AnyTransliterator.cache, com.ibm.icu.text.AnyTransliterator.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.Transliterator getTransliterator(int arg0) {
        // Байткод инструкций: 131
        // Строковые константы: "-Latin;Latin-"
        // Вызовы методов: com.ibm.icu.text.AnyTransliterator.isWide, java.lang.Integer.valueOf, java.util.concurrent.ConcurrentHashMap.get, com.ibm.icu.lang.UScript.getName, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.AnyTransliterator.targetScript, com.ibm.icu.text.AnyTransliterator.widthFix, com.ibm.icu.text.AnyTransliterator.cache, com.ibm.icu.text.AnyTransliterator.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isWide(int arg0) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void register() {
        // Байткод инструкций: 104
        // Строковые константы: "Any", "Any", "Null"
        // Вызовы методов: java.util.HashMap.<init>, com.ibm.icu.text.Transliterator.getAvailableSources, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, java.lang.String.equalsIgnoreCase и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int scriptNameToCode(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.lang.UScript.getCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.Transliterator safeClone() {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.AnyTransliterator.getFilter, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.AnyTransliterator.getID, com.ibm.icu.text.AnyTransliterator.<init>
        // Доступ к полям: com.ibm.icu.text.AnyTransliterator.target, com.ibm.icu.text.AnyTransliterator.targetScript, com.ibm.icu.text.AnyTransliterator.widthFix, com.ibm.icu.text.AnyTransliterator.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addSourceTargetSet(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2) {
        // Байткод инструкций: 18
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.text.AnyTransliterator.getFilterAsUnicodeSet, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
