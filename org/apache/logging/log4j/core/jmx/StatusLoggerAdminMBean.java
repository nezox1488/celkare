package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/StatusLoggerAdminMBean.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface StatusLoggerAdminMBean {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PATTERN = "org.apache.logging.log4j2:type=%s,component=StatusLogger";
    public static final java.lang.String NOTIF_TYPE_DATA = "com.apache.logging.log4j.core.jmx.statuslogger.data";
    public static final java.lang.String NOTIF_TYPE_MESSAGE = "com.apache.logging.log4j.core.jmx.statuslogger.message";

    // ========== МЕТОДЫ ==========

    public abstract javax.management.ObjectName getObjectName();

    public abstract java.util.List getStatusData();

    public abstract java.lang.String[] getStatusDataHistory();

    public abstract java.lang.String getLevel();

    public abstract void setLevel(java.lang.String arg0);

    public abstract java.lang.String getContextName();

}
