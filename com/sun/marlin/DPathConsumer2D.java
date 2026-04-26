package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/DPathConsumer2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface DPathConsumer2D {

    // ========== МЕТОДЫ ==========

    public abstract void moveTo(double arg0, double arg1);

    public abstract void lineTo(double arg0, double arg1);

    public abstract void quadTo(double arg0, double arg1, double arg2, double arg3);

    public abstract void curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5);

    public abstract void closePath();

    public abstract void pathDone();

}
