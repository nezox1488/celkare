package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TimeZoneGenericNames$GenericNameSearchHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TimeZoneGenericNames$GenericNameSearchHandler implements com.ibm.icu.impl.TextTrieMap$ResultHandler {

    // ========== ПОЛЯ ==========
    private java.util.EnumSet _types;
    private java.util.Collection _matches;
    private int _maxMatchLen;

    // ========== МЕТОДЫ ==========

    TimeZoneGenericNames$GenericNameSearchHandler(java.util.EnumSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler._types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean handlePrefixMatch(int arg0, java.util.Iterator arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next, java.util.EnumSet.contains, com.ibm.icu.impl.TimeZoneGenericNames$GenericMatchInfo.<init>, java.util.LinkedList.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler._types, com.ibm.icu.impl.TimeZoneGenericNames$NameInfo.type, com.ibm.icu.impl.TimeZoneGenericNames$NameInfo.tzID, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler._matches, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler._maxMatchLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Collection getMatches() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler._matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxMatchLen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler._maxMatchLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void resetResults() {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler._matches, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler._maxMatchLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
