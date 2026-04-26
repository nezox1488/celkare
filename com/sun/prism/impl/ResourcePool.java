package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/ResourcePool.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ResourcePool {

    // ========== МЕТОДЫ ==========

    public abstract void freeDisposalRequestedAndCheckResources(boolean arg0);

    public abstract boolean isManagerThread();

    public abstract long used();

    public abstract long managed();

    public abstract long max();

    public abstract long target();

    public abstract long origTarget();

    public abstract void setTarget(long arg0);

    public abstract long size(java.lang.Object arg0);

    public abstract void recordAllocated(long arg0);

    public abstract void recordFree(long arg0);

    public abstract void resourceManaged(com.sun.prism.impl.ManagedResource arg0);

    public abstract void resourceFreed(com.sun.prism.impl.ManagedResource arg0);

    public abstract boolean prepareForAllocation(long arg0);

}
