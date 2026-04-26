package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/LoggerRegistry$MapFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface LoggerRegistry$MapFactory {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Map createInnerMap();

    public abstract java.util.Map createOuterMap();

    public abstract void putIfAbsent(java.util.Map arg0, java.lang.String arg1, org.apache.logging.log4j.spi.ExtendedLogger arg2);

}
