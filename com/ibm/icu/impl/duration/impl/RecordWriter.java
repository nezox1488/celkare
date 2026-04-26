package com.ibm.icu.impl.duration.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/impl/RecordWriter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract interface RecordWriter {

    // ========== МЕТОДЫ ==========

    public abstract boolean open(java.lang.String arg0);

    public abstract boolean close();

    public abstract void bool(java.lang.String arg0, boolean arg1);

    public abstract void boolArray(java.lang.String arg0, boolean[] arg1);

    public abstract void character(java.lang.String arg0, char arg1);

    public abstract void characterArray(java.lang.String arg0, char[] arg1);

    public abstract void namedIndex(java.lang.String arg0, java.lang.String[] arg1, int arg2);

    public abstract void namedIndexArray(java.lang.String arg0, java.lang.String[] arg1, byte[] arg2);

    public abstract void string(java.lang.String arg0, java.lang.String arg1);

    public abstract void stringArray(java.lang.String arg0, java.lang.String[] arg1);

    public abstract void stringTable(java.lang.String arg0, java.lang.String[][] arg1);

}
