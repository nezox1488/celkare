package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/PrimitiveSink.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface PrimitiveSink {

    // ========== МЕТОДЫ ==========

    public abstract com.google.common.hash.PrimitiveSink putByte(byte arg0);

    public abstract com.google.common.hash.PrimitiveSink putBytes(byte[] arg0);

    public abstract com.google.common.hash.PrimitiveSink putBytes(byte[] arg0, int arg1, int arg2);

    public abstract com.google.common.hash.PrimitiveSink putShort(short arg0);

    public abstract com.google.common.hash.PrimitiveSink putInt(int arg0);

    public abstract com.google.common.hash.PrimitiveSink putLong(long arg0);

    public abstract com.google.common.hash.PrimitiveSink putFloat(float arg0);

    public abstract com.google.common.hash.PrimitiveSink putDouble(double arg0);

    public abstract com.google.common.hash.PrimitiveSink putBoolean(boolean arg0);

    public abstract com.google.common.hash.PrimitiveSink putChar(char arg0);

    public abstract com.google.common.hash.PrimitiveSink putUnencodedChars(java.lang.CharSequence arg0);

    public abstract com.google.common.hash.PrimitiveSink putString(java.lang.CharSequence arg0, java.nio.charset.Charset arg1);

}
