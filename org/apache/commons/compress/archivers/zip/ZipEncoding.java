package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipEncoding.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ZipEncoding {

    // ========== МЕТОДЫ ==========

    public abstract boolean canEncode(java.lang.String arg0);

    public abstract java.nio.ByteBuffer encode(java.lang.String arg0) throws java.io.IOException;

    public abstract java.lang.String decode(byte[] arg0) throws java.io.IOException;

}
