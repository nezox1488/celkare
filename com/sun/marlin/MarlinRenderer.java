package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/MarlinRenderer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface MarlinRenderer implements com.sun.marlin.DPathConsumer2D {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.marlin.MarlinRenderer init(int arg0, int arg1, int arg2, int arg3, int arg4);

    public abstract void dispose();

    public abstract int getOutpixMinX();

    public abstract int getOutpixMaxX();

    public abstract int getOutpixMinY();

    public abstract int getOutpixMaxY();

    public abstract void produceAlphas(com.sun.marlin.MarlinAlphaConsumer arg0);

    public abstract double getOffsetX();

    public abstract double getOffsetY();

}
