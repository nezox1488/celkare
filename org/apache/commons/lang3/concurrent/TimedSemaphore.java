package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/TimedSemaphore.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TimedSemaphore {

    // ========== ПОЛЯ ==========
    public static final int NO_LIMIT = 0;
    private static final int THREAD_POOL_SIZE = 1;
    private final java.util.concurrent.ScheduledExecutorService executorService;
    private final long period;
    private final java.util.concurrent.TimeUnit unit;
    private final boolean ownExecutor;
    private java.util.concurrent.ScheduledFuture task;
    private long totalAcquireCount;
    private long periodCount;
    private int limit;
    private int acquireCount;
    private int lastCallsPerPeriod;
    private boolean shutdown;

    // ========== МЕТОДЫ ==========

    public TimedSemaphore(long arg0, java.util.concurrent.TimeUnit arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.concurrent.TimedSemaphore.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TimedSemaphore(java.util.concurrent.ScheduledExecutorService arg0, long arg1, java.util.concurrent.TimeUnit arg2, int arg3) {
        // Байткод инструкций: 45
        // Строковые константы: "Time period must be greater th..."
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.Validate.inclusiveBetween, java.util.concurrent.ScheduledThreadPoolExecutor.<init>, java.util.concurrent.ScheduledThreadPoolExecutor.setContinueExistingPeriodicTasksAfterShutdownPolicy, java.util.concurrent.ScheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.period, org.apache.commons.lang3.concurrent.TimedSemaphore.unit, org.apache.commons.lang3.concurrent.TimedSemaphore.executorService, org.apache.commons.lang3.concurrent.TimedSemaphore.ownExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized int getLimit() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final synchronized void setLimit(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void shutdown() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.lang3.concurrent.TimedSemaphore.getExecutorService, java.util.concurrent.ScheduledExecutorService.shutdownNow, java.util.concurrent.ScheduledFuture.cancel
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.shutdown, org.apache.commons.lang3.concurrent.TimedSemaphore.ownExecutor, org.apache.commons.lang3.concurrent.TimedSemaphore.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isShutdown() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void acquire() throws java.lang.InterruptedException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.lang3.concurrent.TimedSemaphore.prepareAcquire, org.apache.commons.lang3.concurrent.TimedSemaphore.acquirePermit, java.lang.Object.wait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean tryAcquire() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.concurrent.TimedSemaphore.prepareAcquire, org.apache.commons.lang3.concurrent.TimedSemaphore.acquirePermit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized int getLastAcquiresPerPeriod() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.lastCallsPerPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized int getAcquireCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.acquireCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized int getAvailablePermits() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.concurrent.TimedSemaphore.getLimit, org.apache.commons.lang3.concurrent.TimedSemaphore.getAcquireCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized double getAverageCallsPerPeriod() {
        // Байткод инструкций: 17
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.periodCount, org.apache.commons.lang3.concurrent.TimedSemaphore.totalAcquireCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long getPeriod() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.period
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.concurrent.TimeUnit getUnit() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.concurrent.ScheduledExecutorService getExecutorService() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.executorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.concurrent.ScheduledFuture startTimer() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.lang3.concurrent.TimedSemaphore.getExecutorService, org.apache.commons.lang3.concurrent.TimedSemaphore$1.<init>, org.apache.commons.lang3.concurrent.TimedSemaphore.getPeriod, org.apache.commons.lang3.concurrent.TimedSemaphore.getUnit, java.util.concurrent.ScheduledExecutorService.scheduleAtFixedRate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    synchronized void endOfPeriod() {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.notifyAll
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.acquireCount, org.apache.commons.lang3.concurrent.TimedSemaphore.lastCallsPerPeriod, org.apache.commons.lang3.concurrent.TimedSemaphore.totalAcquireCount, org.apache.commons.lang3.concurrent.TimedSemaphore.periodCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void prepareAcquire() {
        // Байткод инструкций: 18
        // Строковые константы: "TimedSemaphore is shut down!"
        // Вызовы методов: org.apache.commons.lang3.concurrent.TimedSemaphore.isShutdown, java.lang.IllegalStateException.<init>, org.apache.commons.lang3.concurrent.TimedSemaphore.startTimer
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean acquirePermit() {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.concurrent.TimedSemaphore.getLimit
        // Доступ к полям: org.apache.commons.lang3.concurrent.TimedSemaphore.acquireCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
