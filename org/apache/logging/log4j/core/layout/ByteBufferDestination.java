package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/ByteBufferDestination.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ByteBufferDestination {

    // ========== МЕТОДЫ ==========

    public abstract java.nio.ByteBuffer getByteBuffer();

    public abstract java.nio.ByteBuffer drain(java.nio.ByteBuffer arg0);

}
