package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/AsyncAppenderAdminMBean.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface AsyncAppenderAdminMBean {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PATTERN = "org.apache.logging.log4j2:type=%s,component=AsyncAppenders,name=%s";

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getName();

    public abstract java.lang.String getLayout();

    public abstract boolean isIgnoreExceptions();

    public abstract java.lang.String getErrorHandler();

    public abstract java.lang.String getFilter();

    public abstract java.lang.String[] getAppenderRefs();

    public abstract boolean isIncludeLocation();

    public abstract boolean isBlocking();

    public abstract java.lang.String getErrorRef();

    public abstract int getQueueCapacity();

    public abstract int getQueueRemainingCapacity();

}
