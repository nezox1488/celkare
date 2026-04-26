package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/HashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface HashFunction {

    // ========== МЕТОДЫ ==========

    public abstract com.google.common.hash.Hasher newHasher();

    public abstract com.google.common.hash.Hasher newHasher(int arg0);

    public abstract com.google.common.hash.HashCode hashInt(int arg0);

    public abstract com.google.common.hash.HashCode hashLong(long arg0);

    public abstract com.google.common.hash.HashCode hashBytes(byte[] arg0);

    public abstract com.google.common.hash.HashCode hashBytes(byte[] arg0, int arg1, int arg2);

    public abstract com.google.common.hash.HashCode hashUnencodedChars(java.lang.CharSequence arg0);

    public abstract com.google.common.hash.HashCode hashString(java.lang.CharSequence arg0, java.nio.charset.Charset arg1);

    public abstract com.google.common.hash.HashCode hashObject(java.lang.Object arg0, com.google.common.hash.Funnel arg1);

    public abstract int bits();

}
