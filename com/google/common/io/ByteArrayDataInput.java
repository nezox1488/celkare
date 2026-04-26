package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteArrayDataInput.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ByteArrayDataInput implements java.io.DataInput {

    // ========== МЕТОДЫ ==========

    public abstract void readFully(byte[] arg0);

    public abstract void readFully(byte[] arg0, int arg1, int arg2);

    public abstract int skipBytes(int arg0);

    public abstract boolean readBoolean();

    public abstract byte readByte();

    public abstract int readUnsignedByte();

    public abstract short readShort();

    public abstract int readUnsignedShort();

    public abstract char readChar();

    public abstract int readInt();

    public abstract long readLong();

    public abstract float readFloat();

    public abstract double readDouble();

    public abstract java.lang.String readLine();

    public abstract java.lang.String readUTF();

}
