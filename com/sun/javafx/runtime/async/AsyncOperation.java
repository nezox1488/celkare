package com.sun.javafx.runtime.async;

// Декомпилировано с демаппингом из: com/sun/javafx/runtime/async/AsyncOperation.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface AsyncOperation {

    // ========== МЕТОДЫ ==========

    public abstract void start();

    public abstract void cancel();

    public abstract boolean isCancelled();

    public abstract boolean isDone();

}
