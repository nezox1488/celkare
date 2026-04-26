package org.apache.logging.log4j;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/ThreadContext$ContextStack.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ThreadContext$ContextStack implements java.io.Serializable, java.util.Collection {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String pop();

    public abstract java.lang.String peek();

    public abstract void push(java.lang.String arg0);

    public abstract int getDepth();

    public abstract java.util.List asList();

    public abstract void trim(int arg0);

    public abstract org.apache.logging.log4j.ThreadContext$ContextStack copy();

    public abstract org.apache.logging.log4j.ThreadContext$ContextStack getImmutableStackOrNull();

}
