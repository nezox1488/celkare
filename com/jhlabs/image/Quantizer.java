package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/Quantizer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Quantizer {

    // ========== МЕТОДЫ ==========

    public abstract void setup(int arg0);

    public abstract void addPixels(int[] arg0, int arg1, int arg2);

    public abstract int[] buildColorTable();

    public abstract int getIndexForColor(int arg0);

}
