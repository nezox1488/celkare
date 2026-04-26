package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/LoggerConfigAdminMBean.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface LoggerConfigAdminMBean {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PATTERN = "org.apache.logging.log4j2:type=%s,component=Loggers,name=%s";

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getName();

    public abstract java.lang.String getLevel();

    public abstract void setLevel(java.lang.String arg0);

    public abstract boolean isAdditive();

    public abstract void setAdditive(boolean arg0);

    public abstract boolean isIncludeLocation();

    public abstract java.lang.String getFilter();

    public abstract java.lang.String[] getAppenderRefs();

}
