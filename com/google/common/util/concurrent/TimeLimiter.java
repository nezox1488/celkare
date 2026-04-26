package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/TimeLimiter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TimeLimiter {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object newProxy(java.lang.Object arg0, java.lang.Class arg1, long arg2, java.util.concurrent.TimeUnit arg3);

    public abstract java.lang.Object callWithTimeout(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2, boolean arg3) throws java.lang.Exception;

}
