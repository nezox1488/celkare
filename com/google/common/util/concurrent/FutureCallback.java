package com.google.common.util.concurrent;

// Декомпилировано с демаппингом из: com/google/common/util/concurrent/FutureCallback.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface FutureCallback {

    // ========== МЕТОДЫ ==========

    public abstract void onSuccess(java.lang.Object arg0);

    public abstract void onFailure(java.lang.Throwable arg0);

}
