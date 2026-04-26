package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/NumberParseMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface NumberParseMatcher {

    // ========== МЕТОДЫ ==========

    public abstract boolean match(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1);

    public abstract boolean smokeTest(com.ibm.icu.impl.StringSegment arg0);

    public abstract void postProcess(com.ibm.icu.impl.number.parse.ParsedNumber arg0);

}
