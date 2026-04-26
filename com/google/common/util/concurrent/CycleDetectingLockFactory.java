package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CycleDetectingLockFactory.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CycleDetectingLockFactory {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.ConcurrentMap lockGraphNodesPerType;
    private static final java.util.logging.Logger logger;
    final com.google.common.util.concurrent.CycleDetectingLockFactory$Policy policy;
    private static final java.lang.ThreadLocal acquiredLocks;

    // ========== МЕТОДЫ ==========

    public static com.google.common.util.concurrent.CycleDetectingLockFactory newInstance(com.google.common.util.concurrent.CycleDetectingLockFactory$Policy arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.locks.ReentrantLock newReentrantLock(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.newReentrantLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.locks.ReentrantLock newReentrantLock(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.<init>, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.<init>, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantLock.<init>
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory.policy, com.google.common.util.concurrent.CycleDetectingLockFactory$Policies.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.locks.ReentrantReadWriteLock newReentrantReadWriteLock(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.newReentrantReadWriteLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.locks.ReentrantReadWriteLock newReentrantReadWriteLock(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.ReentrantReadWriteLock.<init>, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.<init>, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingReentrantReadWriteLock.<init>
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory.policy, com.google.common.util.concurrent.CycleDetectingLockFactory$Policies.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.util.concurrent.CycleDetectingLockFactory$WithExplicitOrdering newInstanceWithExplicitOrdering(java.lang.Class arg0, com.google.common.util.concurrent.CycleDetectingLockFactory$Policy arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.util.concurrent.CycleDetectingLockFactory.getOrCreateNodes, com.google.common.util.concurrent.CycleDetectingLockFactory$WithExplicitOrdering.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map getOrCreateNodes(java.lang.Class arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, com.google.common.util.concurrent.CycleDetectingLockFactory.createNodes, java.util.concurrent.ConcurrentMap.putIfAbsent, com.google.common.base.MoreObjects.firstNonNull
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory.lockGraphNodesPerType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map createNodes(java.lang.Class arg0) {
        // Байткод инструкций: 91
        // Вызовы методов: com.google.common.collect.Maps.newEnumMap, java.lang.Class.getEnumConstants, com.google.common.collect.Lists.newArrayListWithCapacity, com.google.common.util.concurrent.CycleDetectingLockFactory.getLockName, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.<init> и другие...
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory$Policies.THROW, com.google.common.util.concurrent.CycleDetectingLockFactory$Policies.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getLockName(java.lang.Enum arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Enum.getDeclaringClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.Enum.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CycleDetectingLockFactory(com.google.common.util.concurrent.CycleDetectingLockFactory$Policy arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory.policy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void aboutToAcquire(com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock.isAcquiredByCurrentThread, java.lang.ThreadLocal.get, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock.getLockGraphNode, com.google.common.util.concurrent.CycleDetectingLockFactory$LockGraphNode.checkAcquiredLocks, java.util.ArrayList.add
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory.acquiredLocks, com.google.common.util.concurrent.CycleDetectingLockFactory.policy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lockStateChanged(com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock.isAcquiredByCurrentThread, java.lang.ThreadLocal.get, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock.getLockGraphNode, java.util.ArrayList.size, java.util.ArrayList.get
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory.acquiredLocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.logging.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.util.concurrent.CycleDetectingLockFactory.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CycleDetectingLockFactory(com.google.common.util.concurrent.CycleDetectingLockFactory$Policy arg0, com.google.common.util.concurrent.CycleDetectingLockFactory$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$600(com.google.common.util.concurrent.CycleDetectingLockFactory arg0, com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.aboutToAcquire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$700(com.google.common.util.concurrent.CycleDetectingLockFactory$CycleDetectingLock arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.util.concurrent.CycleDetectingLockFactory.lockStateChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
