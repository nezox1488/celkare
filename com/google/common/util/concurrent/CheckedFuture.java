package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/CheckedFuture.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface CheckedFuture implements com.google.common.util.concurrent.ListenableFuture {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object checkedGet() throws java.lang.Exception;

    public abstract java.lang.Object checkedGet(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException, java.lang.Exception;

}
