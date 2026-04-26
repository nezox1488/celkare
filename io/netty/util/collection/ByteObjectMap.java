package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/ByteObjectMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ByteObjectMap implements java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get(byte arg0);

    public abstract java.lang.Object put(byte arg0, java.lang.Object arg1);

    public abstract java.lang.Object remove(byte arg0);

    public abstract java.lang.Iterable entries();

    public abstract boolean containsKey(byte arg0);

}
