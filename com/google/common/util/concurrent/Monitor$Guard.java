package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Monitor$Guard.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Monitor$Guard {

    // ========== ПОЛЯ ==========
    final com.google.common.util.concurrent.Monitor monitor;
    final java.util.concurrent.locks.Condition condition;
    int waiterCount;
    com.google.common.util.concurrent.Monitor$Guard next;

    // ========== МЕТОДЫ ==========

    protected Monitor$Guard(com.google.common.util.concurrent.Monitor arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "monitor"
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Monitor.access$000, java.util.concurrent.locks.ReentrantLock.newCondition
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.waiterCount, com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor$Guard.condition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean isSatisfied();

}
