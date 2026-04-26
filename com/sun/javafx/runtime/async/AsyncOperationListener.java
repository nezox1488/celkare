package com.sun.javafx.runtime.async;

// Декомпилировано с демаппингом из: com/sun/javafx/runtime/async/AsyncOperationListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface AsyncOperationListener {

    // ========== МЕТОДЫ ==========

    public abstract void onProgress(int arg0, int arg1);

    public abstract void onCompletion(java.lang.Object arg0);

    public abstract void onCancel();

    public abstract void onException(java.lang.Exception arg0);

}
