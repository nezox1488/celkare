package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TimeZoneNamesImpl$NameSearchHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TimeZoneNamesImpl$NameSearchHandler implements com.ibm.icu.impl.TextTrieMap$ResultHandler {

    // ========== ПОЛЯ ==========
    private java.util.EnumSet _nameTypes;
    private java.util.Collection _matches;
    private int _maxMatchLen;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    TimeZoneNamesImpl$NameSearchHandler(java.util.EnumSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler._nameTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean handlePrefixMatch(int arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 81
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.EnumSet.contains, com.ibm.icu.text.TimeZoneNames$MatchInfo.<init>, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler._nameTypes, com.ibm.icu.impl.TimeZoneNamesImpl$NameInfo.type, com.ibm.icu.impl.TimeZoneNamesImpl$NameInfo.tzID, com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler.$assertionsDisabled, com.ibm.icu.impl.TimeZoneNamesImpl$NameInfo.mzID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection getMatches() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Collections.emptyList
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler._matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxMatchLen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler._maxMatchLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void resetResults() {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler._matches, com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler._maxMatchLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
