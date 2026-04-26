package com.google.common.eventbus;

// Декомпилировано с демаппингом из: com/google/common/eventbus/EventBus.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EventBus {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private final java.lang.String identifier;
    private final java.util.concurrent.Executor executor;
    private final com.google.common.eventbus.SubscriberExceptionHandler exceptionHandler;
    private final com.google.common.eventbus.SubscriberRegistry subscribers;
    private final com.google.common.eventbus.Dispatcher dispatcher;

    // ========== МЕТОДЫ ==========

    public EventBus() {
        // Байткод инструкций: 4
        // Строковые константы: "default"
        // Вызовы методов: com.google.common.eventbus.EventBus.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EventBus(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.eventbus.Dispatcher.perThreadDispatchQueue, com.google.common.eventbus.EventBus.<init>
        // Доступ к полям: com.google.common.eventbus.EventBus$LoggingHandler.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EventBus(com.google.common.eventbus.SubscriberExceptionHandler arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "default"
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.eventbus.Dispatcher.perThreadDispatchQueue, com.google.common.eventbus.EventBus.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EventBus(java.lang.String arg0, java.util.concurrent.Executor arg1, com.google.common.eventbus.Dispatcher arg2, com.google.common.eventbus.SubscriberExceptionHandler arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.<init>, com.google.common.eventbus.SubscriberRegistry.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.eventbus.EventBus.subscribers, com.google.common.eventbus.EventBus.identifier, com.google.common.eventbus.EventBus.executor, com.google.common.eventbus.EventBus.dispatcher, com.google.common.eventbus.EventBus.exceptionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String identifier() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.eventbus.EventBus.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.concurrent.Executor executor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.eventbus.EventBus.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void handleSubscriberException(java.lang.Throwable arg0, com.google.common.eventbus.SubscriberExceptionContext arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "Exception %s thrown while hand..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.eventbus.SubscriberExceptionHandler.handleException, java.lang.String.format, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.eventbus.EventBus.exceptionHandler, com.google.common.eventbus.EventBus.logger, java.util.logging.Level.SEVERE, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.eventbus.SubscriberRegistry.register
        // Доступ к полям: com.google.common.eventbus.EventBus.subscribers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unregister(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.eventbus.SubscriberRegistry.unregister
        // Доступ к полям: com.google.common.eventbus.EventBus.subscribers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void post(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.eventbus.SubscriberRegistry.getSubscribers, java.util.Iterator.hasNext, com.google.common.eventbus.Dispatcher.dispatch, com.google.common.eventbus.DeadEvent.<init>, com.google.common.eventbus.EventBus.post
        // Доступ к полям: com.google.common.eventbus.EventBus.subscribers, com.google.common.eventbus.EventBus.dispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.MoreObjects.toStringHelper, com.google.common.base.MoreObjects$ToStringHelper.addValue, com.google.common.base.MoreObjects$ToStringHelper.toString
        // Доступ к полям: com.google.common.eventbus.EventBus.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
