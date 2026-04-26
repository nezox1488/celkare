package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ResourceLeakDetector$DefaultResourceLeak.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ResourceLeakDetector$DefaultResourceLeak extends java.lang.ref.WeakReference implements io.netty.util.ResourceLeakTracker, io.netty.util.ResourceLeak {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater headUpdater;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater droppedRecordsUpdater;
    private volatile io.netty.util.ResourceLeakDetector$Record head;
    private volatile int droppedRecords;
    private final java.util.concurrent.ConcurrentMap allLeaks;
    private final int trackedHash;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    ResourceLeakDetector$DefaultResourceLeak(java.lang.Object arg0, java.lang.ref.ReferenceQueue arg1, java.util.concurrent.ConcurrentMap arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.ref.WeakReference.<init>, java.lang.AssertionError.<init>, java.lang.System.identityHashCode, java.util.concurrent.ConcurrentMap.put, io.netty.util.ResourceLeakDetector$Record.access$100
        // Доступ к полям: io.netty.util.ResourceLeakDetector$DefaultResourceLeak.$assertionsDisabled, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.trackedHash, io.netty.util.ResourceLeakDetector$LeakEntry.INSTANCE, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.headUpdater, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.allLeaks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void record() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.ResourceLeakDetector$DefaultResourceLeak.record0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void record(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.ResourceLeakDetector$DefaultResourceLeak.record0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void record0(java.lang.Object arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: io.netty.util.ResourceLeakDetector.access$200, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.get, io.netty.util.ResourceLeakDetector$Record.access$300, java.lang.Math.min, io.netty.util.internal.PlatformDependent.threadLocalRandom и другие...
        // Доступ к полям: io.netty.util.ResourceLeakDetector$DefaultResourceLeak.headUpdater, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.droppedRecordsUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean dispose() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.ResourceLeakDetector$DefaultResourceLeak.clear, java.util.concurrent.ConcurrentMap.remove
        // Доступ к полям: io.netty.util.ResourceLeakDetector$DefaultResourceLeak.allLeaks, io.netty.util.ResourceLeakDetector$LeakEntry.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean close() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.ConcurrentMap.remove, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.clear, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.set
        // Доступ к полям: io.netty.util.ResourceLeakDetector$DefaultResourceLeak.allLeaks, io.netty.util.ResourceLeakDetector$LeakEntry.INSTANCE, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.headUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean close(java.lang.Object arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.System.identityHashCode, java.lang.AssertionError.<init>, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.close
        // Доступ к полям: io.netty.util.ResourceLeakDetector$DefaultResourceLeak.$assertionsDisabled, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.trackedHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 135
        // Строковые константы: "", "Recent access records: ", "Created at:" и еще 7
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.getAndSet, java.util.concurrent.atomic.AtomicIntegerFieldUpdater.get, io.netty.util.ResourceLeakDetector$Record.access$300, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.ResourceLeakDetector$DefaultResourceLeak.headUpdater, io.netty.util.ResourceLeakDetector$DefaultResourceLeak.droppedRecordsUpdater, io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
