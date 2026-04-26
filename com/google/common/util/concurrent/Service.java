package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/Service.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Service {

    // ========== МЕТОДЫ ==========

    public abstract com.google.common.util.concurrent.Service startAsync();

    public abstract boolean isRunning();

    public abstract com.google.common.util.concurrent.Service$State state();

    public abstract com.google.common.util.concurrent.Service stopAsync();

    public abstract void awaitRunning();

    public abstract void awaitRunning(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException;

    public abstract void awaitTerminated();

    public abstract void awaitTerminated(long arg0, java.util.concurrent.TimeUnit arg1) throws java.util.concurrent.TimeoutException;

    public abstract java.lang.Throwable failureCause();

    public abstract void addListener(com.google.common.util.concurrent.Service$Listener arg0, java.util.concurrent.Executor arg1);

}
