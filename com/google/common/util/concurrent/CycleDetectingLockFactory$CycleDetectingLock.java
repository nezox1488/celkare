package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CycleDetectingLockFactory$CycleDetectingLock.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract interface CycleDetectingLockFactory$CycleDetectingLock {

    // ========== МЕТОДЫ ==========

    public abstract com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode getLockGraphNode();

    public abstract boolean isAcquiredByCurrentThread();

}
