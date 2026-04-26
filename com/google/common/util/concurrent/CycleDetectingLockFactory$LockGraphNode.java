package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CycleDetectingLockFactory$LockGraphNode.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CycleDetectingLockFactory$LockGraphNode {

    // ========== ПОЛЯ ==========
    final java.util.Map allowedPriorLocks;
    final java.util.Map disallowedPriorLocks;
    final java.lang.String lockName;

    // ========== МЕТОДЫ ==========

    CycleDetectingLockFactory$LockGraphNode(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.MapMaker.<init>, com.google.common.collect.MapMaker.weakKeys, com.google.common.collect.MapMaker.makeMap, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.allowedPriorLocks, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.disallowedPriorLocks, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.lockName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String getLockName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.lockName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void checkAcquiredLocks(com.google.common.util.concurrent.CycleDetectingLockFactory$Policy arg0, java.util.List arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.size, java.util.List.get, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.checkAcquiredLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkAcquiredLock(com.google.common.util.concurrent.CycleDetectingLockFactory$Policy arg0, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode arg1) {
        // Байткод инструкций: 81
        // Строковые константы: "Attempted to acquire multiple ..."
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.getLockName, com.google.common.base.Preconditions.checkState, java.util.Map.containsKey, java.util.Map.get, com.google.common.util.concurrent.CycleDetectingLockFactory$PotentialDeadlockException.getConflictingStackTrace и другие...
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.allowedPriorLocks, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.disallowedPriorLocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.common.util.concurrent.CycleDetectingLockFactory$ExampleStackTrace findPathTo(com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode arg0, java.util.Set arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: java.util.Set.add, java.util.Map.get, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.allowedPriorLocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
