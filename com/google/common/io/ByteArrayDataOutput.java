package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteArrayDataOutput.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ByteArrayDataOutput implements java.io.DataOutput {

    // ========== МЕТОДЫ ==========

    public abstract void write(int arg0);

    public abstract void write(byte[] arg0);

    public abstract void write(byte[] arg0, int arg1, int arg2);

    public abstract void writeBoolean(boolean arg0);

    public abstract void writeByte(int arg0);

    public abstract void writeShort(int arg0);

    public abstract void writeChar(int arg0);

    public abstract void writeInt(int arg0);

    public abstract void writeLong(long arg0);

    public abstract void writeFloat(float arg0);

    public abstract void writeDouble(double arg0);

    public abstract void writeChars(java.lang.String arg0);

    public abstract void writeUTF(java.lang.String arg0);

    public abstract void writeBytes(java.lang.String arg0);

    public abstract byte[] toByteArray();

}
