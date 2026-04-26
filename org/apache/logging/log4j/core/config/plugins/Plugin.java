package org.apache.logging.log4j.core.config.plugins;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/Plugin.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Plugin implements java.lang.annotation.Annotation {

    // ========== ПОЛЯ ==========
    public static final java.lang.String EMPTY = "";

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String name();

    public abstract java.lang.String category();

    public abstract java.lang.String elementType();

    public abstract boolean printObject();

    public abstract boolean deferChildren();

}
