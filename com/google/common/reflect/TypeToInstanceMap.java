package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/TypeToInstanceMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TypeToInstanceMap implements java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object getInstance(java.lang.Class arg0);

    public abstract java.lang.Object putInstance(java.lang.Class arg0, java.lang.Object arg1);

    public abstract java.lang.Object getInstance(com.google.common.reflect.TypeToken arg0);

    public abstract java.lang.Object putInstance(com.google.common.reflect.TypeToken arg0, java.lang.Object arg1);

}
