package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/MeasurableStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MeasurableStream {

    // ========== МЕТОДЫ ==========

    public abstract long length() throws java.io.IOException;

    public abstract long position() throws java.io.IOException;

}
