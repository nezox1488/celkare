package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/RepositionableStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface RepositionableStream {

    // ========== МЕТОДЫ ==========

    public abstract void position(long arg0) throws java.io.IOException;

    public abstract long position() throws java.io.IOException;

}
