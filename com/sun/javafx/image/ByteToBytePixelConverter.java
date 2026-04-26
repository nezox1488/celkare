package com.sun.javafx.image;

// Декомпилировано с демаппингом из: com/sun/javafx/image/ByteToBytePixelConverter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ByteToBytePixelConverter implements com.sun.javafx.image.PixelConverter {

    // ========== МЕТОДЫ ==========

    public abstract void convert(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7);

    public abstract void convert(java.nio.ByteBuffer arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7);

    public abstract void convert(byte[] arg0, int arg1, int arg2, java.nio.ByteBuffer arg3, int arg4, int arg5, int arg6, int arg7);

}
