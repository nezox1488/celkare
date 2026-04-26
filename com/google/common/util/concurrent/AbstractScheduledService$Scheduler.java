package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractScheduledService$Scheduler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractScheduledService$Scheduler {

    // ========== МЕТОДЫ ==========

    public static com.google.common.util.concurrent.AbstractScheduledService$Scheduler newFixedDelaySchedule(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 22
        // Строковые константы: "delay must be > 0, found %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.util.concurrent.AbstractScheduledService$Scheduler$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.AbstractScheduledService$Scheduler newFixedRateSchedule(long arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 22
        // Строковые константы: "period must be > 0, found %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.util.concurrent.AbstractScheduledService$Scheduler$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.util.concurrent.Future schedule(com.google.common.util.concurrent.AbstractService arg0, java.util.concurrent.ScheduledExecutorService arg1, java.lang.Runnable arg2);

    private AbstractScheduledService$Scheduler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractScheduledService$Scheduler(com.google.common.util.concurrent.AbstractScheduledService$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService$Scheduler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
