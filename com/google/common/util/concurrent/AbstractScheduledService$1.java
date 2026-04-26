package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/AbstractScheduledService$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractScheduledService$1 extends com.google.common.util.concurrent.Service$Listener {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.ScheduledExecutorService val$executor;
    final com.google.common.util.concurrent.AbstractScheduledService this$0;

    // ========== МЕТОДЫ ==========

    AbstractScheduledService$1(com.google.common.util.concurrent.AbstractScheduledService arg0, java.util.concurrent.ScheduledExecutorService arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.util.concurrent.Service$Listener.<init>
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$1.this$0, com.google.common.util.concurrent.AbstractScheduledService$1.val$executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void terminated(com.google.common.util.concurrent.Service$State arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ScheduledExecutorService.shutdown
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$1.val$executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void failed(com.google.common.util.concurrent.Service$State arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ScheduledExecutorService.shutdown
        // Доступ к полям: com.google.common.util.concurrent.AbstractScheduledService$1.val$executor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
