package com.google.common.eventbus;

// Декомпилировано с демаппингом из: com/google/common/eventbus/EventBus$LoggingHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class EventBus$LoggingHandler implements com.google.common.eventbus.SubscriberExceptionHandler {

    // ========== ПОЛЯ ==========
    static final com.google.common.eventbus.EventBus$LoggingHandler INSTANCE;

    // ========== МЕТОДЫ ==========

    EventBus$LoggingHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleException(java.lang.Throwable arg0, com.google.common.eventbus.SubscriberExceptionContext arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.eventbus.EventBus$LoggingHandler.logger, java.util.logging.Logger.isLoggable, com.google.common.eventbus.EventBus$LoggingHandler.message, java.util.logging.Logger.log
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.logging.Logger logger(com.google.common.eventbus.SubscriberExceptionContext arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append, com.google.common.eventbus.SubscriberExceptionContext.getEventBus, com.google.common.eventbus.EventBus.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String message(com.google.common.eventbus.SubscriberExceptionContext arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Exception thrown by subscriber...", " on subscriber ", " when dispatching event: "
        // Вызовы методов: com.google.common.eventbus.SubscriberExceptionContext.getSubscriberMethod, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.reflect.Method.getName, java.lang.reflect.Method.getParameterTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
