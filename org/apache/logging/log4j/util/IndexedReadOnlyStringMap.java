package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/IndexedReadOnlyStringMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface IndexedReadOnlyStringMap implements org.apache.logging.log4j.util.ReadOnlyStringMap {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getKeyAt(int arg0);

    public abstract java.lang.Object getValueAt(int arg0);

    public abstract int indexOfKey(java.lang.String arg0);

}
