package com.sun.openpisces;

// Декомпилировано с демаппингом из: com/sun/openpisces/AlphaConsumer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface AlphaConsumer {

    // ========== МЕТОДЫ ==========

    public abstract int getOriginX();

    public abstract int getOriginY();

    public abstract int getWidth();

    public abstract int getHeight();

    public abstract void setMaxAlpha(int arg0);

    public abstract void setAndClearRelativeAlphas(int[] arg0, int arg1, int arg2, int arg3);

}
