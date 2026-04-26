package com.ibm.icu.impl.duration.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/impl/RecordReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract interface RecordReader {

    // ========== МЕТОДЫ ==========

    public abstract boolean open(java.lang.String arg0);

    public abstract boolean close();

    public abstract boolean bool(java.lang.String arg0);

    public abstract boolean[] boolArray(java.lang.String arg0);

    public abstract char character(java.lang.String arg0);

    public abstract char[] characterArray(java.lang.String arg0);

    public abstract byte namedIndex(java.lang.String arg0, java.lang.String[] arg1);

    public abstract byte[] namedIndexArray(java.lang.String arg0, java.lang.String[] arg1);

    public abstract java.lang.String string(java.lang.String arg0);

    public abstract java.lang.String[] stringArray(java.lang.String arg0);

    public abstract java.lang.String[][] stringTable(java.lang.String arg0);

}
