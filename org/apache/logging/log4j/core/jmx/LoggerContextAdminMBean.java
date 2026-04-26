package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/LoggerContextAdminMBean.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface LoggerContextAdminMBean {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PATTERN = "org.apache.logging.log4j2:type=%s";
    public static final java.lang.String NOTIF_TYPE_RECONFIGURED = "com.apache.logging.log4j.core.jmx.config.reconfigured";

    // ========== МЕТОДЫ ==========

    public abstract javax.management.ObjectName getObjectName();

    public abstract java.lang.String getStatus();

    public abstract java.lang.String getName();

    public abstract java.lang.String getConfigLocationUri();

    public abstract void setConfigLocationUri(java.lang.String arg0) throws java.net.URISyntaxException, java.io.IOException;

    public abstract java.lang.String getConfigText() throws java.io.IOException;

    public abstract java.lang.String getConfigText(java.lang.String arg0) throws java.io.IOException;

    public abstract void setConfigText(java.lang.String arg0, java.lang.String arg1);

    public abstract java.lang.String getConfigName();

    public abstract java.lang.String getConfigClassName();

    public abstract java.lang.String getConfigFilter();

    public abstract java.util.Map getConfigProperties();

}
