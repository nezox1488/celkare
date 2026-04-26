package org.apache.logging.log4j.core.jmx;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jmx/RingBufferAdminMBean.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface RingBufferAdminMBean {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PATTERN_ASYNC_LOGGER = "org.apache.logging.log4j2:type=%s,component=AsyncLoggerRingBuffer";
    public static final java.lang.String PATTERN_ASYNC_LOGGER_CONFIG = "org.apache.logging.log4j2:type=%s,component=Loggers,name=%s,subtype=RingBuffer";

    // ========== МЕТОДЫ ==========

    public abstract long getBufferSize();

    public abstract long getRemainingCapacity();

}
