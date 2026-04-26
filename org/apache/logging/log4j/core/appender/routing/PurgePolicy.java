package org.apache.logging.log4j.core.appender.routing;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/routing/PurgePolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PurgePolicy {

    // ========== МЕТОДЫ ==========

    public abstract void purge();

    public abstract void update(java.lang.String arg0, org.apache.logging.log4j.core.LogEvent arg1);

    public abstract void initialize(org.apache.logging.log4j.core.appender.routing.RoutingAppender arg0);

}
