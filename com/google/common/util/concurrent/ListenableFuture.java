package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/ListenableFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ListenableFuture implements java.util.concurrent.Future {

    // ========== МЕТОДЫ ==========

    public abstract void addListener(java.lang.Runnable arg0, java.util.concurrent.Executor arg1);

}
