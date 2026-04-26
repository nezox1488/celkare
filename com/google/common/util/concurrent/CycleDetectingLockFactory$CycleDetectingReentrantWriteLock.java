package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CycleDetectingLockFactory$CycleDetectingReentrantWriteLock extends java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock {

    // ========== ПОЛЯ ==========
    final com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock readWriteLock;
    final com.google.common.util.concurrent.CycleDetectingLockFactory this$0;

    // ========== МЕТОДЫ ==========

    CycleDetectingLockFactory$CycleDetectingReentrantWriteLock(com.google.common.util.concurrent.CycleDetectingLockFactory arg0, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock.<init>
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.this$0, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.readWriteLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lock() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.access$600, java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock.lock, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.this$0, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.readWriteLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lockInterruptibly() throws java.lang.InterruptedException {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.access$600, java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock.lockInterruptibly, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.this$0, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.readWriteLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean tryLock() {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.access$600, java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock.tryLock, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.this$0, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.readWriteLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean tryLock(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.access$600, java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock.tryLock, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.this$0, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.readWriteLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void unlock() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock.unlock, com.google.common.util.concurrent.CycleDetectingLockFactory.access$700
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantWriteLock.readWriteLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
