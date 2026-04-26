package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/PatternSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PatternSelector {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ELEMENT_TYPE = "patternSelector";

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.pattern.PatternFormatter[] getFormatters(org.apache.logging.log4j.core.LogEvent arg0);

}
