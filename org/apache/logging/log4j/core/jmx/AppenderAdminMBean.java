package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/AppenderAdminMBean.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface AppenderAdminMBean {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PATTERN = "org.apache.logging.log4j2:type=%s,component=Appenders,name=%s";

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getName();

    public abstract java.lang.String getLayout();

    public abstract boolean isIgnoreExceptions();

    public abstract java.lang.String getErrorHandler();

    public abstract java.lang.String getFilter();

}
