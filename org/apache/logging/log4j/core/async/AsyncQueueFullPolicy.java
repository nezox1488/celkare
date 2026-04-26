package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncQueueFullPolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface AsyncQueueFullPolicy {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.async.EventRoute getRoute(long arg0, org.apache.logging.log4j.Level arg1);

}
