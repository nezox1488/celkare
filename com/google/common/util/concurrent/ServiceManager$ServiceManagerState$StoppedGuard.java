package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ServiceManager$ServiceManagerState$StoppedGuard.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ServiceManager$ServiceManagerState$StoppedGuard extends com.google.common.util.concurrent.Monitor$Guard {

    // ========== ПОЛЯ ==========
    final com.google.common.util.concurrent.ServiceManager$ServiceManagerState this$0;

    // ========== МЕТОДЫ ==========

    ServiceManager$ServiceManagerState$StoppedGuard(com.google.common.util.concurrent.ServiceManager$ServiceManagerState arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.util.concurrent.Monitor$Guard.<init>
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState$StoppedGuard.this$0, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSatisfied() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.Multiset.count
        // Доступ к полям: com.google.common.util.concurrent.ServiceManager$ServiceManagerState$StoppedGuard.this$0, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.states, com.google.common.util.concurrent.Service$State.TERMINATED, com.google.common.util.concurrent.Service$State.FAILED, com.google.common.util.concurrent.ServiceManager$ServiceManagerState.numberOfServices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
