package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/LockableResource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface LockableResource {

    // ========== МЕТОДЫ ==========

    public abstract void lock();

    public abstract void unlock();

    public abstract boolean isLost();

}
