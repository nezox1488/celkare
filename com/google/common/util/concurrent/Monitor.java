package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Monitor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Monitor {

    // ========== ПОЛЯ ==========
    private final boolean fair;
    private final java.util.concurrent.locks.ReentrantLock lock;
    private com.google.common.util.concurrent.Monitor$Guard activeGuards;

    // ========== МЕТОДЫ ==========

    public Monitor() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.Monitor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Monitor(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.locks.ReentrantLock.<init>
        // Доступ к полям: com.google.common.util.concurrent.Monitor.activeGuards, com.google.common.util.concurrent.Monitor.fair, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.util.concurrent.Monitor$Guard newGuard(java.util.function.BooleanSupplier arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "isSatisfied"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.Monitor$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void enter() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.lock
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enterInterruptibly() throws java.lang.InterruptedException {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.lockInterruptibly
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean enter(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 56
        // Вызовы методов: com.google.common.util.concurrent.Monitor.toSafeNanos, java.util.concurrent.locks.ReentrantLock.tryLock, java.lang.Thread.interrupted, java.lang.System.nanoTime, java.lang.Thread.currentThread и другие...
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock, com.google.common.util.concurrent.Monitor.fair, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean enterInterruptibly(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.tryLock
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryEnter() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.tryLock
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void enterWhen(com.google.common.util.concurrent.Monitor$Guard arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.IllegalMonitorStateException.<init>, java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, java.util.concurrent.locks.ReentrantLock.lockInterruptibly, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, com.google.common.util.concurrent.Monitor.await
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enterWhenUninterruptibly(com.google.common.util.concurrent.Monitor$Guard arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.IllegalMonitorStateException.<init>, java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, java.util.concurrent.locks.ReentrantLock.lock, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, com.google.common.util.concurrent.Monitor.awaitUninterruptibly
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean enterWhen(com.google.common.util.concurrent.Monitor$Guard arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 132
        // Вызовы методов: com.google.common.util.concurrent.Monitor.toSafeNanos, java.lang.IllegalMonitorStateException.<init>, java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, java.lang.Thread.interrupted, java.lang.InterruptedException.<init> и другие...
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock, com.google.common.util.concurrent.Monitor.fair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean enterWhenUninterruptibly(com.google.common.util.concurrent.Monitor$Guard arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 140
        // Вызовы методов: com.google.common.util.concurrent.Monitor.toSafeNanos, java.lang.IllegalMonitorStateException.<init>, java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, java.lang.Thread.interrupted, java.util.concurrent.locks.ReentrantLock.tryLock и другие...
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock, com.google.common.util.concurrent.Monitor.fair, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean enterIf(com.google.common.util.concurrent.Monitor$Guard arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.IllegalMonitorStateException.<init>, java.util.concurrent.locks.ReentrantLock.lock, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean enterIfInterruptibly(com.google.common.util.concurrent.Monitor$Guard arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.IllegalMonitorStateException.<init>, java.util.concurrent.locks.ReentrantLock.lockInterruptibly, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean enterIf(com.google.common.util.concurrent.Monitor$Guard arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.IllegalMonitorStateException.<init>, com.google.common.util.concurrent.Monitor.enter, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean enterIfInterruptibly(com.google.common.util.concurrent.Monitor$Guard arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.IllegalMonitorStateException.<init>, java.util.concurrent.locks.ReentrantLock.tryLock, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryEnterIf(com.google.common.util.concurrent.Monitor$Guard arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.IllegalMonitorStateException.<init>, java.util.concurrent.locks.ReentrantLock.tryLock, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void waitFor(com.google.common.util.concurrent.Monitor$Guard arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, java.lang.IllegalMonitorStateException.<init>, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, com.google.common.util.concurrent.Monitor.await
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void waitForUninterruptibly(com.google.common.util.concurrent.Monitor$Guard arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, java.lang.IllegalMonitorStateException.<init>, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, com.google.common.util.concurrent.Monitor.awaitUninterruptibly
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean waitFor(com.google.common.util.concurrent.Monitor$Guard arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.common.util.concurrent.Monitor.toSafeNanos, java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, java.lang.IllegalMonitorStateException.<init>, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, java.lang.Thread.interrupted
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean waitForUninterruptibly(com.google.common.util.concurrent.Monitor$Guard arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 89
        // Вызовы методов: com.google.common.util.concurrent.Monitor.toSafeNanos, java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, java.lang.IllegalMonitorStateException.<init>, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, com.google.common.util.concurrent.Monitor.initNanoTime и другие...
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void leave() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.getHoldCount, com.google.common.util.concurrent.Monitor.signalNextWaiter, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFair() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.Monitor.fair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOccupied() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.isLocked
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOccupiedByCurrentThread() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOccupiedDepth() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.getHoldCount
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getQueueLength() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.getQueueLength
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasQueuedThreads() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.hasQueuedThreads
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasQueuedThread(java.lang.Thread arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.hasQueuedThread
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasWaiters(com.google.common.util.concurrent.Monitor$Guard arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.util.concurrent.Monitor.getWaitQueueLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getWaitQueueLength(com.google.common.util.concurrent.Monitor$Guard arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.IllegalMonitorStateException.<init>, java.util.concurrent.locks.ReentrantLock.lock, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.monitor, com.google.common.util.concurrent.Monitor.lock, com.google.common.util.concurrent.Monitor$Guard.waiterCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long toSafeNanos(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 21
        // Числовые константы: 6917529027641081853, 6917529027641081853
        // Вызовы методов: java.util.concurrent.TimeUnit.toNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long initNanoTime(long arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.System.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long remainingNanos(long arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.System.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void signalNextWaiter() {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.util.concurrent.Monitor.isSatisfied, java.util.concurrent.locks.Condition.signal
        // Доступ к полям: com.google.common.util.concurrent.Monitor.activeGuards, com.google.common.util.concurrent.Monitor$Guard.condition, com.google.common.util.concurrent.Monitor$Guard.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isSatisfied(com.google.common.util.concurrent.Monitor$Guard arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.util.concurrent.Monitor$Guard.isSatisfied, com.google.common.util.concurrent.Monitor.signalAllWaiters, com.google.common.base.Throwables.propagate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void signalAllWaiters() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.locks.Condition.signalAll
        // Доступ к полям: com.google.common.util.concurrent.Monitor.activeGuards, com.google.common.util.concurrent.Monitor$Guard.condition, com.google.common.util.concurrent.Monitor$Guard.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void beginWaitingFor(com.google.common.util.concurrent.Monitor$Guard arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.waiterCount, com.google.common.util.concurrent.Monitor.activeGuards, com.google.common.util.concurrent.Monitor$Guard.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void endWaitingFor(com.google.common.util.concurrent.Monitor$Guard arg0) {
        // Байткод инструкций: 45
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.waiterCount, com.google.common.util.concurrent.Monitor.activeGuards, com.google.common.util.concurrent.Monitor$Guard.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void await(com.google.common.util.concurrent.Monitor$Guard arg0, boolean arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.util.concurrent.Monitor.signalNextWaiter, com.google.common.util.concurrent.Monitor.beginWaitingFor, java.util.concurrent.locks.Condition.await, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, com.google.common.util.concurrent.Monitor.endWaitingFor
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.condition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void awaitUninterruptibly(com.google.common.util.concurrent.Monitor$Guard arg0, boolean arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.util.concurrent.Monitor.signalNextWaiter, com.google.common.util.concurrent.Monitor.beginWaitingFor, java.util.concurrent.locks.Condition.awaitUninterruptibly, com.google.common.util.concurrent.Monitor$Guard.isSatisfied, com.google.common.util.concurrent.Monitor.endWaitingFor
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.condition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean awaitNanos(com.google.common.util.concurrent.Monitor$Guard arg0, long arg1, boolean arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 62
        // Вызовы методов: com.google.common.util.concurrent.Monitor.endWaitingFor, com.google.common.util.concurrent.Monitor.signalNextWaiter, com.google.common.util.concurrent.Monitor.beginWaitingFor, java.util.concurrent.locks.Condition.awaitNanos, com.google.common.util.concurrent.Monitor$Guard.isSatisfied и другие...
        // Доступ к полям: com.google.common.util.concurrent.Monitor$Guard.condition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.concurrent.locks.ReentrantLock access$000(com.google.common.util.concurrent.Monitor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.Monitor.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
