package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CycleDetectingLockFactory$Policy.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface CycleDetectingLockFactory$Policy {

    // ========== МЕТОДЫ ==========

    public abstract void handlePotentialDeadlock(com.google.common.util.concurrent.CycleDetectingLockFactory$PotentialDeadlockException arg0);

}
