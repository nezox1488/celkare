package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteProcessor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ByteProcessor {

    // ========== МЕТОДЫ ==========

    public abstract boolean processBytes(byte[] arg0, int arg1, int arg2) throws java.io.IOException;

    public abstract java.lang.Object getResult();

}
