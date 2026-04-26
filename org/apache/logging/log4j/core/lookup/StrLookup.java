package org.apache.logging.log4j.core.lookup;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/lookup/StrLookup.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface StrLookup {

    // ========== ПОЛЯ ==========
    public static final java.lang.String CATEGORY = "Lookup";

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String lookup(java.lang.String arg0);

    public abstract java.lang.String lookup(org.apache.logging.log4j.core.LogEvent arg0, java.lang.String arg1);

}
