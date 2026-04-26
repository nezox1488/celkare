package com.sun.javafx.iio.common;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/common/PushbroomScaler.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PushbroomScaler {

    // ========== МЕТОДЫ ==========

    public abstract java.nio.ByteBuffer getDestination();

    public abstract boolean putSourceScanline(byte[] arg0, int arg1);

}
