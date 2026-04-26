package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncQueueFullPolicyFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AsyncQueueFullPolicyFactory {

    // ========== ПОЛЯ ==========
    static final java.lang.String PROPERTY_NAME_ASYNC_EVENT_ROUTER = "log4j2.AsyncQueueFullPolicy";
    static final java.lang.String PROPERTY_VALUE_DEFAULT_ASYNC_EVENT_ROUTER = "Default";
    static final java.lang.String PROPERTY_VALUE_DISCARDING_ASYNC_EVENT_ROUTER = "Discard";
    static final java.lang.String PROPERTY_NAME_DISCARDING_THRESHOLD_LEVEL = "log4j2.DiscardThreshold";
    private static final org.apache.logging.log4j.Logger LOGGER;

    // ========== МЕТОДЫ ==========

    public AsyncQueueFullPolicyFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.async.AsyncQueueFullPolicy create() {
        // Байткод инструкций: 47
        // Строковые константы: "log4j2.AsyncQueueFullPolicy", "Default", "Discard"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.String.equals, java.lang.Class.getSimpleName, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.async.AsyncQueueFullPolicy createCustomRouter(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Creating custom AsyncQueueFull...", "Using DefaultAsyncQueueFullPol..."
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.Class.asSubclass, org.apache.logging.log4j.Logger.debug, java.lang.Class.newInstance, java.lang.Exception.toString
        // Доступ к полям: org.apache.logging.log4j.core.async.AsyncQueueFullPolicyFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.async.AsyncQueueFullPolicy createDiscardingAsyncQueueFullPolicy() {
        // Байткод инструкций: 21
        // Строковые константы: "log4j2.DiscardThreshold", "Creating custom DiscardingAsyn..."
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.Level.name, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.Level.toLevel, org.apache.logging.log4j.Logger.debug
        // Доступ к полям: org.apache.logging.log4j.Level.INFO, org.apache.logging.log4j.core.async.AsyncQueueFullPolicyFactory.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
