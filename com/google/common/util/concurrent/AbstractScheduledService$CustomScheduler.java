package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractScheduledService$CustomScheduler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractScheduledService$CustomScheduler extends com.google.common.util.concurrent.AbstractScheduledService$Scheduler {

    // ========== МЕТОДЫ ==========

    public AbstractScheduledService$CustomScheduler() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService$Scheduler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final java.util.concurrent.Future schedule(com.google.common.util.concurrent.AbstractService arg0, java.util.concurrent.ScheduledExecutorService arg1, java.lang.Runnable arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.<init>, com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$ReschedulableCallable.reschedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.google.common.util.concurrent.AbstractScheduledService$CustomScheduler$Schedule getNextSchedule() throws java.lang.Exception;

}
