package com.google.common.eventbus;

// Декомпилировано с демаппингом из: com/google/common/eventbus/Subscriber.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Subscriber {

    // ========== ПОЛЯ ==========
    private com.google.common.eventbus.EventBus bus;
    final java.lang.Object target;
    private final java.lang.reflect.Method method;
    private final java.util.concurrent.Executor executor;

    // ========== МЕТОДЫ ==========

    static com.google.common.eventbus.Subscriber create(com.google.common.eventbus.EventBus arg0, java.lang.Object arg1, java.lang.reflect.Method arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.eventbus.Subscriber.isDeclaredThreadSafe, com.google.common.eventbus.Subscriber.<init>, com.google.common.eventbus.Subscriber$SynchronizedSubscriber.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Subscriber(com.google.common.eventbus.EventBus arg0, java.lang.Object arg1, java.lang.reflect.Method arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, java.lang.reflect.Method.setAccessible, com.google.common.eventbus.EventBus.executor
        // Доступ к полям: com.google.common.eventbus.Subscriber.bus, com.google.common.eventbus.Subscriber.target, com.google.common.eventbus.Subscriber.method, com.google.common.eventbus.Subscriber.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void dispatchEvent(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.eventbus.Subscriber$1.<init>, java.util.concurrent.Executor.execute
        // Доступ к полям: com.google.common.eventbus.Subscriber.executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void invokeSubscriberMethod(java.lang.Object arg0) throws java.lang.reflect.InvocationTargetException {
        // Байткод инструкций: 61
        // Строковые константы: "Method rejected target/argumen...", "Method became inaccessible: "
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.reflect.Method.invoke, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.common.eventbus.Subscriber.method, com.google.common.eventbus.Subscriber.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.common.eventbus.SubscriberExceptionContext context(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.eventbus.SubscriberExceptionContext.<init>
        // Доступ к полям: com.google.common.eventbus.Subscriber.bus, com.google.common.eventbus.Subscriber.target, com.google.common.eventbus.Subscriber.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int hashCode() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.reflect.Method.hashCode, java.lang.System.identityHashCode
        // Доступ к полям: com.google.common.eventbus.Subscriber.method, com.google.common.eventbus.Subscriber.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.reflect.Method.equals
        // Доступ к полям: com.google.common.eventbus.Subscriber.target, com.google.common.eventbus.Subscriber.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isDeclaredThreadSafe(java.lang.reflect.Method arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.reflect.Method.getAnnotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.google.common.eventbus.SubscriberExceptionContext access$100(com.google.common.eventbus.Subscriber arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.eventbus.Subscriber.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.eventbus.EventBus access$200(com.google.common.eventbus.Subscriber arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.eventbus.Subscriber.bus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Subscriber(com.google.common.eventbus.EventBus arg0, java.lang.Object arg1, java.lang.reflect.Method arg2, com.google.common.eventbus.Subscriber$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.eventbus.Subscriber.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
