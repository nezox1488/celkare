package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CycleDetectingLockFactory$CycleDetectingReentrantLock.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CycleDetectingLockFactory$CycleDetectingReentrantLock extends java.util.concurrent.locks.ReentrantLock implements com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock {

    // ========== ПОЛЯ ==========
    private final com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode lockGraphNode;
    final com.google.common.util.concurrent.CycleDetectingLockFactory this$0;

    // ========== МЕТОДЫ ==========

    private CycleDetectingLockFactory$CycleDetectingReentrantLock(com.google.common.util.concurrent.CycleDetectingLockFactory arg0, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.this$0, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.lockGraphNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode getLockGraphNode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.lockGraphNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAcquiredByCurrentThread() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.isHeldByCurrentThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void lock() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.access$600, java.util.concurrent.locks.ReentrantLock.lock, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lockInterruptibly() throws java.lang.InterruptedException {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.access$600, java.util.concurrent.locks.ReentrantLock.lockInterruptibly, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryLock() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.access$600, java.util.concurrent.locks.ReentrantLock.tryLock, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryLock(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.access$600, java.util.concurrent.locks.ReentrantLock.tryLock, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void unlock() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.unlock, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CycleDetectingLockFactory$CycleDetectingReentrantLock(com.google.common.util.concurrent.CycleDetectingLockFactory arg0, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode arg1, boolean arg2, com.google.common.util.concurrent.CycleDetectingLockFactory$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
