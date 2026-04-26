package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractService$StateSnapshot.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class AbstractService$StateSnapshot {

    // ========== ПОЛЯ ==========
    final com.google.common.util.concurrent.Service$State state;
    final boolean shutdownWhenStartupFinishes;
    final java.lang.Throwable failure;

    // ========== МЕТОДЫ ==========

    AbstractService$StateSnapshot(com.google.common.util.concurrent.Service$State arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.AbstractService$StateSnapshot.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractService$StateSnapshot(com.google.common.util.concurrent.Service$State arg0, boolean arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 52
        // Строковые константы: "shudownWhenStartupFinishes can...", "A failure cause should be set ..."
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkArgument и другие...
        // Доступ к полям: com.google.common.util.concurrent.Service$State.STARTING, com.google.common.util.concurrent.Service$State.FAILED, com.google.common.util.concurrent.AbstractService$StateSnapshot.state, com.google.common.util.concurrent.AbstractService$StateSnapshot.shutdownWhenStartupFinishes, com.google.common.util.concurrent.AbstractService$StateSnapshot.failure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.util.concurrent.Service$State externalState() {
        // Байткод инструкций: 13
        // Доступ к полям: com.google.common.util.concurrent.AbstractService$StateSnapshot.shutdownWhenStartupFinishes, com.google.common.util.concurrent.AbstractService$StateSnapshot.state, com.google.common.util.concurrent.Service$State.STARTING, com.google.common.util.concurrent.Service$State.STOPPING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Throwable failureCause() {
        // Байткод инструкций: 16
        // Строковые константы: "failureCause() is only valid i..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.util.concurrent.AbstractService$StateSnapshot.state, com.google.common.util.concurrent.Service$State.FAILED, com.google.common.util.concurrent.AbstractService$StateSnapshot.failure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
