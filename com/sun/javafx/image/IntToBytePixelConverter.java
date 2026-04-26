package com.sun.javafx.image;

// Декомпилировано с демаппингом из: com/sun/javafx/image/IntToBytePixelConverter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface IntToBytePixelConverter implements com.sun.javafx.image.PixelConverter {

    // ========== МЕТОДЫ ==========

    public abstract void convert(int[] arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7);

    public abstract void convert(java.nio.IntBuffer arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7);

    public abstract void convert(int[] arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, int arg5, int arg6, int arg7);

}
