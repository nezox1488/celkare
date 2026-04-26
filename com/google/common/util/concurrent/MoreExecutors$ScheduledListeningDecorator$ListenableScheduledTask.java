package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/MoreExecutors$ScheduledListeningDecorator$ListenableScheduledTask.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MoreExecutors$ScheduledListeningDecorator$ListenableScheduledTask extends com.google.common.util.concurrent.ForwardingListenableFuture$SimpleForwardingListenableFuture implements com.google.common.util.concurrent.ListenableScheduledFuture {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ScheduledFuture scheduledDelegate;

    // ========== МЕТОДЫ ==========

    public MoreExecutors$ScheduledListeningDecorator$ListenableScheduledTask(com.google.common.util.concurrent.ListenableFuture arg0, java.util.concurrent.ScheduledFuture arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.util.concurrent.ForwardingListenableFuture$SimpleForwardingListenableFuture.<init>
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator$ListenableScheduledTask.scheduledDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.util.concurrent.ForwardingListenableFuture$SimpleForwardingListenableFuture.cancel, java.util.concurrent.ScheduledFuture.cancel
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator$ListenableScheduledTask.scheduledDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getDelay(java.util.concurrent.TimeUnit arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ScheduledFuture.getDelay
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator$ListenableScheduledTask.scheduledDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int compareTo(java.util.concurrent.Delayed arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ScheduledFuture.compareTo
        // Доступ к полям: com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator$ListenableScheduledTask.scheduledDelegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.MoreExecutors$ScheduledListeningDecorator$ListenableScheduledTask.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
