package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICURWLock.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ICURWLock {

    // ========== ПОЛЯ ==========
    private java.util.concurrent.locks.ReentrantReadWriteLock rwl;
    private com.ibm.icu.impl.ICURWLock$Stats stats;

    // ========== МЕТОДЫ ==========

    public ICURWLock() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.locks.ReentrantReadWriteLock.<init>
        // Доступ к полям: com.ibm.icu.impl.ICURWLock.rwl, com.ibm.icu.impl.ICURWLock.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized com.ibm.icu.impl.ICURWLock$Stats resetStats() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.ICURWLock$Stats.<init>
        // Доступ к полям: com.ibm.icu.impl.ICURWLock.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized com.ibm.icu.impl.ICURWLock$Stats clearStats() {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.impl.ICURWLock.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized com.ibm.icu.impl.ICURWLock$Stats getStats() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.ICURWLock$Stats.<init>
        // Доступ к полям: com.ibm.icu.impl.ICURWLock.stats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void acquireRead() {
        // Байткод инструкций: 56
        // Вызовы методов: java.util.concurrent.locks.ReentrantReadWriteLock.getReadLockCount, java.util.concurrent.locks.ReentrantReadWriteLock.isWriteLocked, java.util.concurrent.locks.ReentrantReadWriteLock.readLock, java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock.lock и другие...
        // Доступ к полям: com.ibm.icu.impl.ICURWLock.stats, com.ibm.icu.impl.ICURWLock$Stats._rc, com.ibm.icu.impl.ICURWLock.rwl, com.ibm.icu.impl.ICURWLock$Stats._mrc, com.ibm.icu.impl.ICURWLock$Stats._wrc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseRead() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.locks.ReentrantReadWriteLock.readLock, java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock.unlock
        // Доступ к полям: com.ibm.icu.impl.ICURWLock.rwl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void acquireWrite() {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.concurrent.locks.ReentrantReadWriteLock.getReadLockCount, java.util.concurrent.locks.ReentrantReadWriteLock.isWriteLocked, java.util.concurrent.locks.ReentrantReadWriteLock.writeLock, java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock.lock
        // Доступ к полям: com.ibm.icu.impl.ICURWLock.stats, com.ibm.icu.impl.ICURWLock$Stats._wc, com.ibm.icu.impl.ICURWLock.rwl, com.ibm.icu.impl.ICURWLock$Stats._wwc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseWrite() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.locks.ReentrantReadWriteLock.writeLock, java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock.unlock
        // Доступ к полям: com.ibm.icu.impl.ICURWLock.rwl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
