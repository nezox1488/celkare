package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ServiceManager.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ServiceManager {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private static final com.google.common.util.concurrent.ListenerCallQueue$Callback HEALTHY_CALLBACK;
    private static final com.google.common.util.concurrent.ListenerCallQueue$Callback STOPPED_CALLBACK;
    private final com.google.common.util.concurrent.ServiceManager$ServiceManagerState state;
    private final com.google.common.collect.ImmutableList services;

    // ========== МЕТОДЫ ==========

    public ServiceManager(java.lang.Iterable arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "ServiceManager configured with...", "Can only manage NEW services, ..."
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.ImmutableList.copyOf, com.google.common.collect.ImmutableList.isEmpty, com.google.common.util.concurrent.ServiceManager$EmptyServiceManagerWarning.<init>, java.util.logging.Logger.log и другие...
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.logger, java.util.logging.Level.WARNING, com.google.common.util.concurrent.ServiceManager.state, com.google.common.util.concurrent.ServiceManager.services, com.google.common.util.concurrent.Service$State.NEW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(com.google.common.util.concurrent.ServiceManager$Listener arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.addListener
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(com.google.common.util.concurrent.ServiceManager$Listener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors.directExecutor, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.addListener
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.util.concurrent.ServiceManager startAsync() {
        // Байткод инструкций: 70
        // Строковые константы: "Service %s is %s, cannot start...", "Unable to start Service "
        // Вызовы методов: com.google.common.collect.ImmutableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.util.concurrent.Service.state, com.google.common.base.Preconditions.checkState и другие...
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.services, com.google.common.util.concurrent.Service$State.NEW, com.google.common.util.concurrent.ServiceManager.state, com.google.common.util.concurrent.ServiceManager.logger, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void awaitHealthy() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.awaitHealthy
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void awaitHealthy(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.awaitHealthy
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.util.concurrent.ServiceManager stopAsync() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.collect.ImmutableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.util.concurrent.Service.stopAsync
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.services
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void awaitStopped() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.awaitStopped
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void awaitStopped(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.awaitStopped
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isHealthy() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.ImmutableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.util.concurrent.Service.isRunning
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.services
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.ImmutableMultimap servicesByState() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.servicesByState
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableMap startupTimes() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.ServiceManager$ServiceManagerState.startupTimes
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "services"
        // Вызовы методов: com.google.common.base.MoreObjects.toStringHelper, com.google.common.base.Predicates.instanceOf, com.google.common.base.Predicates.not, com.google.common.collect.Collections2.filter, com.google.common.base.MoreObjects$ToStringHelper.add
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.services
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.logging.Logger access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.ListenerCallQueue$Callback access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.STOPPED_CALLBACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.util.concurrent.ListenerCallQueue$Callback access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager.HEALTHY_CALLBACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
