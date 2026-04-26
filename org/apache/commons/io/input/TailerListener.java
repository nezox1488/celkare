package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/TailerListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface TailerListener {

    // ========== МЕТОДЫ ==========

    public abstract void init(org.apache.commons.io.input.Tailer arg0);

    public abstract void fileNotFound();

    public abstract void fileRotated();

    public abstract void handle(java.lang.String arg0);

    public abstract void handle(java.lang.Exception arg0);

}
