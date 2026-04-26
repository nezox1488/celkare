package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ServiceManager$ServiceListener.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ServiceManager$ServiceListener extends com.google.common.util.concurrent.Service$Listener {

    // ========== ПОЛЯ ==========
    final com.google.common.util.concurrent.Service service;
    final java.lang.ref.WeakReference state;

    // ========== МЕТОДЫ ==========

    ServiceManager$ServiceListener(com.google.common.util.concurrent.Service arg0, java.lang.ref.WeakReference arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.Service$Listener.<init>
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceListener.service, com.google.common.util.concurrent.ServiceManager$ServiceListener.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void starting() {
        // Байткод инструкций: 25
        // Строковые константы: "Starting {0}."
        // Вызовы методов: java.lang.ref.WeakReference.get, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.transitionService, com.google.common.util.concurrent.ServiceManager.access$200, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceListener.state, com.google.common.util.concurrent.ServiceManager$ServiceListener.service, com.google.common.util.concurrent.Service$State.NEW, com.google.common.util.concurrent.Service$State.STARTING, java.util.logging.Level.FINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void running() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.ref.WeakReference.get, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.transitionService
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceListener.state, com.google.common.util.concurrent.ServiceManager$ServiceListener.service, com.google.common.util.concurrent.Service$State.STARTING, com.google.common.util.concurrent.Service$State.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stopping(com.google.common.util.concurrent.Service$State arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.ref.WeakReference.get, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.transitionService
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceListener.state, com.google.common.util.concurrent.ServiceManager$ServiceListener.service, com.google.common.util.concurrent.Service$State.STOPPING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void terminated(com.google.common.util.concurrent.Service$State arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Service {0} has terminated. Pr..."
        // Вызовы методов: java.lang.ref.WeakReference.get, com.google.common.util.concurrent.ServiceManager.access$200, java.util.logging.Logger.log, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.transitionService
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceListener.state, com.google.common.util.concurrent.ServiceManager$ServiceListener.service, java.util.logging.Level.FINE, com.google.common.util.concurrent.Service$State.TERMINATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void failed(com.google.common.util.concurrent.Service$State arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Service ", " has failed in the ", " state."
        // Вызовы методов: java.lang.ref.WeakReference.get, com.google.common.util.concurrent.ServiceManager.access$200, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceListener.state, com.google.common.util.concurrent.ServiceManager$ServiceListener.service, java.util.logging.Level.SEVERE, com.google.common.util.concurrent.Service$State.FAILED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
