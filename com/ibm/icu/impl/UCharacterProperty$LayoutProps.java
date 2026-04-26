package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/UCharacterProperty$LayoutProps.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class UCharacterProperty$LayoutProps {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.UCharacterProperty$LayoutProps$IsAcceptable IS_ACCEPTABLE;
    private static final int DATA_FORMAT = 1281456495;
    private static final int IX_INPC_TRIE_TOP = 1;
    private static final int IX_INSC_TRIE_TOP = 2;
    private static final int IX_VO_TRIE_TOP = 3;
    private static final int IX_MAX_VALUES = 9;
    private static final int MAX_INPC_SHIFT = 24;
    private static final int MAX_INSC_SHIFT = 16;
    private static final int MAX_VO_SHIFT = 8;
    static final com.ibm.icu.impl.UCharacterProperty$LayoutProps INSTANCE;
    com.ibm.icu.util.CodePointTrie inpcTrie;
    com.ibm.icu.util.CodePointTrie inscTrie;
    com.ibm.icu.util.CodePointTrie voTrie;
    int maxInpcValue;
    int maxInscValue;
    int maxVoValue;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    UCharacterProperty$LayoutProps() {
        // Байткод инструкций: 221
        // Строковые константы: "ulayout.icu", "Text layout properties data: n..."
        // Числовые константы: 1281456495
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.ICUBinary.getRequiredData, com.ibm.icu.impl.ICUBinary.readHeaderAndDataVersion, java.nio.ByteBuffer.position, java.nio.ByteBuffer.getInt и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty$LayoutProps.inpcTrie, com.ibm.icu.impl.UCharacterProperty$LayoutProps.inscTrie, com.ibm.icu.impl.UCharacterProperty$LayoutProps.voTrie, com.ibm.icu.impl.UCharacterProperty$LayoutProps.maxInpcValue, com.ibm.icu.impl.UCharacterProperty$LayoutProps.maxInscValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.UnicodeSet addPropertyStarts(int arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "no data for one of the text la...", "LayoutProps", ""
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.MissingResourceException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty$LayoutProps.inpcTrie, com.ibm.icu.impl.UCharacterProperty$LayoutProps.inscTrie, com.ibm.icu.impl.UCharacterProperty$LayoutProps.voTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
