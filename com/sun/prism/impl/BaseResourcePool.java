package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/BaseResourcePool.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseResourcePool implements com.sun.prism.impl.ResourcePool {

    // ========== ПОЛЯ ==========
    private static final int FOREVER = 1024;
    private static final int RECENTLY_USEFUL = 100;
    private static final int RECENT = 10;
    private static final com.sun.prism.impl.BaseResourcePool$Predicate[] stageTesters;
    private static final java.lang.String[] stageReasons;
    long managedSize;
    final long origTarget;
    long curTarget;
    final long maxSize;
    final com.sun.prism.impl.ResourcePool sharedParent;
    private final java.lang.Thread managerThread;
    private com.sun.prism.impl.BaseResourcePool$WeakLinkedList resourceHead;

    // ========== МЕТОДЫ ==========

    protected BaseResourcePool(long arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BaseResourcePool(com.sun.prism.impl.ResourcePool arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.impl.ResourcePool.target, com.sun.prism.impl.ResourcePool.max, com.sun.prism.impl.BaseResourcePool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BaseResourcePool(com.sun.prism.impl.ResourcePool arg0, long arg1, long arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.<init>, com.sun.prism.impl.ResourcePool.max, java.lang.Math.min, java.lang.Thread.currentThread
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.resourceHead, com.sun.prism.impl.BaseResourcePool.sharedParent, com.sun.prism.impl.BaseResourcePool.curTarget, com.sun.prism.impl.BaseResourcePool.origTarget, com.sun.prism.impl.BaseResourcePool.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cleanup(long arg0) {
        // Байткод инструкций: 424
        // Строковые константы: "Need %,d (hoping for %,d) from...", "cleaned up %,d from pool: %s\n", "cleaned up %,d from pool: %s\n" и еще 6
        // Числовые константы: 16, 32
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool.used, com.sun.prism.impl.BaseResourcePool.target, java.lang.Long.valueOf, java.io.PrintStream.printf, com.sun.prism.impl.BaseResourcePool.printSummary и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.poolDebug, java.lang.System.err, com.sun.prism.impl.BaseResourcePool.stageTesters, com.sun.prism.impl.BaseResourcePool.stageReasons, com.sun.prism.impl.PrismSettings.verbose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void pruneLastChance(boolean arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Last chance pruning", "Pruning everything"
        // Числовые константы: 20
        // Вызовы методов: java.lang.System.gc, java.lang.Thread.sleep, com.sun.prism.impl.Disposer.cleanUp, java.io.PrintStream.print, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismSettings.poolDebug, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanup(com.sun.prism.impl.BaseResourcePool$Predicate arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "unlinking", "pruning"
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool$WeakLinkedList.getResource, com.sun.prism.impl.ManagedResource._isgone, com.sun.prism.impl.BaseResourcePool.showLink, com.sun.prism.impl.BaseResourcePool.recordFree, com.sun.prism.impl.ManagedResource.isPermanent и другие...
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.resourceHead, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.next, com.sun.prism.impl.PrismSettings.poolDebug, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.size, com.sun.prism.impl.ManagedResource.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void showLink(java.lang.String arg0, com.sun.prism.impl.BaseResourcePool$WeakLinkedList arg1, boolean arg2) {
        // Байткод инструкций: 64
        // Строковые константы: "%s: %s (size=%,d)", " (age=%d)", " perm" и еще 2
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool$WeakLinkedList.getResource, java.lang.Long.valueOf, java.io.PrintStream.printf, com.sun.prism.impl.ManagedResource.getAge, java.lang.Integer.valueOf и другие...
        // Доступ к полям: java.lang.System.err, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void freeDisposalRequestedAndCheckResources(boolean arg0) {
        // Байткод инструкций: 79
        // Строковые константы: "Outstanding resource locks det..."
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool$WeakLinkedList.getResource, com.sun.prism.impl.ManagedResource._isgone, com.sun.prism.impl.BaseResourcePool.recordFree, com.sun.prism.impl.ManagedResource.isPermanent, com.sun.prism.impl.ManagedResource.isLocked и другие...
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.resourceHead, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.next, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.size, com.sun.prism.impl.PrismSettings.poolStats, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String commas(long arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "%,d"
        // Вызовы методов: java.lang.Long.valueOf, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void printSummary(boolean arg0) {
        // Байткод инструкций: 208
        // Строковые константы: "%s: %,d used (%.1f%%), %,d tar...", "average resource age is %.1f f...", "at maximum supported age" и еще 5
        // Числовые константы: 100.0, 100.0
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool.used, com.sun.prism.impl.BaseResourcePool.max, com.sun.prism.impl.BaseResourcePool.target, java.lang.Long.valueOf, java.lang.Double.valueOf и другие...
        // Доступ к полям: java.lang.System.err, com.sun.prism.impl.BaseResourcePool.resourceHead, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.next, com.sun.prism.impl.ManagedResource.lockedFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void printpoolpercent(int arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "%,d resources %s (%.1f%%)\n"
        // Числовые константы: 100.0
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.Double.valueOf, java.io.PrintStream.printf
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isManagerThread() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Thread.currentThread
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.managerThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final long managed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.managedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long used() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.impl.ResourcePool.used
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.sharedParent, com.sun.prism.impl.BaseResourcePool.managedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long max() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long origTarget() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.origTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long target() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.curTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final void setTarget(long arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.maxSize, com.sun.prism.impl.BaseResourcePool.origTarget, com.sun.prism.impl.BaseResourcePool.curTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean prepareForAllocation(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool.cleanup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void recordAllocated(long arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.managedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void resourceManaged(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool.size, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.insert, com.sun.prism.impl.BaseResourcePool.recordAllocated
        // Доступ к полям: com.sun.prism.impl.ManagedResource.resource, com.sun.prism.impl.BaseResourcePool.resourceHead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void resourceFreed(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.prism.impl.BaseResourcePool$WeakLinkedList.getResource, com.sun.prism.impl.BaseResourcePool.recordFree, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.resourceHead, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.next, com.sun.prism.impl.BaseResourcePool$WeakLinkedList.size, com.sun.prism.impl.PrismSettings.poolDebug, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void recordFree(long arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Negative resource amount"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.prism.impl.BaseResourcePool.managedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$pruneLastChance$7(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$cleanup$6(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$static$5(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.ManagedResource.getAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$static$4(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.ManagedResource.getAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$static$3(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.impl.ManagedResource.getAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$static$2(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.impl.ManagedResource.isInteresting, com.sun.prism.impl.ManagedResource.getAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$static$1(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.impl.ManagedResource.isInteresting, com.sun.prism.impl.ManagedResource.getAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$static$0(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.impl.ManagedResource.isInteresting, com.sun.prism.impl.ManagedResource.getAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
