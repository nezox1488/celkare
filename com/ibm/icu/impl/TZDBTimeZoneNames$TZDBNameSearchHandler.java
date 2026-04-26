package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TZDBTimeZoneNames$TZDBNameSearchHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TZDBTimeZoneNames$TZDBNameSearchHandler implements com.ibm.icu.impl.TextTrieMap$ResultHandler {

    // ========== ПОЛЯ ==========
    private java.util.EnumSet _nameTypes;
    private java.util.Collection _matches;
    private java.lang.String _region;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    TZDBTimeZoneNames$TZDBNameSearchHandler(java.util.EnumSet arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameSearchHandler._nameTypes, com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameSearchHandler.$assertionsDisabled, com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameSearchHandler._region
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean handlePrefixMatch(int arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 131
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.EnumSet.contains, java.lang.String.equals, com.ibm.icu.text.TimeZoneNames$MatchInfo.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameSearchHandler._nameTypes, com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameInfo.type, com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameInfo.parseRegions, com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameSearchHandler._region, com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameInfo.ambiguousType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection getMatches() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Collections.emptyList
        // Доступ к полям: com.ibm.icu.impl.TZDBTimeZoneNames$TZDBNameSearchHandler._matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
