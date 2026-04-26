package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/PatternConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PatternConverter {

    // ========== ПОЛЯ ==========
    public static final java.lang.String CATEGORY = "Converter";

    // ========== МЕТОДЫ ==========

    public abstract void format(java.lang.Object arg0, java.lang.StringBuilder arg1);

    public abstract java.lang.String getName();

    public abstract java.lang.String getStyleClass(java.lang.Object arg0);

}
