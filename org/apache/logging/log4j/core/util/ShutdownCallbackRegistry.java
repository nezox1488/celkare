package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/ShutdownCallbackRegistry.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ShutdownCallbackRegistry {

    // ========== ПОЛЯ ==========
    public static final java.lang.String SHUTDOWN_CALLBACK_REGISTRY = "log4j.shutdownCallbackRegistry";
    public static final java.lang.String SHUTDOWN_HOOK_ENABLED = "log4j.shutdownHookEnabled";
    public static final org.apache.logging.log4j.Marker SHUTDOWN_HOOK_MARKER;

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.util.Cancellable addShutdownCallback(java.lang.Runnable arg0);

}
