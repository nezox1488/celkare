package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock extends java.util.concurrent.locks.ReentrantReadWriteLock implements com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock {

    // ========== ПОЛЯ ==========
    private final com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadLock readLock;
    private final com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock writeLock;
    private final com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode lockGraphNode;
    final com.google.common.util.concurrent.CycleDetectingLockFactory this$0;

    // ========== МЕТОДЫ ==========

    private CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock(com.google.common.util.concurrent.CycleDetectingLockFactory arg0, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode arg1, boolean arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.concurrent.locks.ReentrantReadWriteLock.<init>, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadLock.<init>, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.this$0, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.readLock, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.writeLock, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.lockGraphNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock readLock() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.readLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock writeLock() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.writeLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode getLockGraphNode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.lockGraphNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAcquiredByCurrentThread() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.isWriteLockedByCurrentThread, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.getReadHoldCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.concurrent.locks.Lock writeLock() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.writeLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.locks.Lock readLock() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.readLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock(com.google.common.util.concurrent.CycleDetectingLockFactory arg0, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode arg1, boolean arg2, com.google.common.util.concurrent.CycleDetectingLockFactory$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
