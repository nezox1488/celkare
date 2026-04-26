package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/Layout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Layout implements org.apache.logging.log4j.core.layout.Encoder {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ELEMENT_TYPE = "layout";

    // ========== МЕТОДЫ ==========

    public abstract byte[] getFooter();

    public abstract byte[] getHeader();

    public abstract byte[] toByteArray(org.apache.logging.log4j.core.LogEvent arg0);

    public abstract java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0);

    public abstract java.lang.String getContentType();

    public abstract java.util.Map getContentFormat();

}
