package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/ManagedResource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class ManagedResource implements com.sun.prism.GraphicsResource {

    // ========== ПОЛЯ ==========
    static final boolean trackLockSources = 0;
    protected java.lang.Object resource;
    private final com.sun.prism.impl.ResourcePool pool;
    private int lockcount;
    private int employcount;
    java.util.ArrayList lockedFrom;
    private boolean permanent;
    private boolean mismatchDetected;
    private boolean disposalRequested;
    private int age;

    // ========== МЕТОДЫ ==========

    static boolean _isgone(com.sun.prism.impl.ManagedResource arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.prism.impl.ManagedResource.free, com.sun.prism.impl.ManagedResource.isValid
        // Доступ к полям: com.sun.prism.impl.ManagedResource.disposalRequested, com.sun.prism.impl.ManagedResource.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected ManagedResource(java.lang.Object arg0, com.sun.prism.impl.ResourcePool arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.impl.ManagedResource.manage, com.sun.prism.impl.ManagedResource.lock
        // Доступ к полям: com.sun.prism.impl.ManagedResource.resource, com.sun.prism.impl.ManagedResource.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void manage() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.ResourcePool.resourceManaged
        // Доступ к полям: com.sun.prism.impl.ManagedResource.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object getResource() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.impl.ManagedResource.assertLocked
        // Доступ к полям: com.sun.prism.impl.ManagedResource.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.prism.impl.ResourcePool getPool() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ManagedResource.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isValid() {
        // Байткод инструкций: 12
        // Доступ к полям: com.sun.prism.impl.ManagedResource.resource, com.sun.prism.impl.ManagedResource.disposalRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDisposalRequested() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ManagedResource.disposalRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isLocked() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.impl.ManagedResource.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int getLockCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ManagedResource.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void assertLocked() {
        // Байткод инструкций: 10
        // Строковые константы: "Operation requires resource lo..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.prism.impl.ManagedResource.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isPermanent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ManagedResource.permanent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isInteresting() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.impl.ManagedResource.employcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int getInterestCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ManagedResource.employcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void free() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getAge() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ManagedResource.age
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void dispose() {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.prism.impl.ResourcePool.isManagerThread, com.sun.prism.impl.ManagedResource.free, com.sun.prism.impl.ResourcePool.resourceFreed
        // Доступ к полям: com.sun.prism.impl.ManagedResource.pool, com.sun.prism.impl.ManagedResource.resource, com.sun.prism.impl.ManagedResource.disposalRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void makePermanent() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.impl.ManagedResource.assertLocked
        // Доступ к полям: com.sun.prism.impl.ManagedResource.permanent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object lock() {
        // Байткод инструкций: 12
        // Доступ к полям: com.sun.prism.impl.ManagedResource.lockcount, com.sun.prism.impl.ManagedResource.age, com.sun.prism.impl.ManagedResource.resource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void unlockall() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.ManagedResource.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void unlock() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.ManagedResource.assertLocked
        // Доступ к полям: com.sun.prism.impl.ManagedResource.lockcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void contentsUseful() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.ManagedResource.assertLocked
        // Доступ к полям: com.sun.prism.impl.ManagedResource.employcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void contentsNotUseful() {
        // Байткод инструкций: 16
        // Строковые константы: "Resource obsoleted too many ti..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.prism.impl.ManagedResource.employcount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean wasMismatched() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.ManagedResource.mismatchDetected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setMismatched() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.ManagedResource.mismatchDetected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void bumpAge(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.prism.impl.ManagedResource.age
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
