package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/GlassTouchEventListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract interface GlassTouchEventListener {

    // ========== МЕТОДЫ ==========

    public abstract void notifyBeginTouchEvent(long arg0, int arg1, boolean arg2, int arg3);

    public abstract void notifyNextTouchEvent(long arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6);

    public abstract void notifyEndTouchEvent(long arg0);

}
