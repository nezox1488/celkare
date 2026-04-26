package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/Filterable.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Filterable implements com.sun.scenario.effect.LockableResource {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object getData();

    public abstract int getContentWidth();

    public abstract int getContentHeight();

    public abstract void setContentWidth(int arg0);

    public abstract void setContentHeight(int arg0);

    public abstract int getMaxContentWidth();

    public abstract int getMaxContentHeight();

    public abstract int getPhysicalWidth();

    public abstract int getPhysicalHeight();

    public abstract float getPixelScale();

    public abstract void flush();

}
