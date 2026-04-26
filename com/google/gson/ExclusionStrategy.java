package com.google.gson;

// Декомпилировано с демаппингом из: com/google/gson/ExclusionStrategy.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ExclusionStrategy {

    // ========== МЕТОДЫ ==========

    public abstract boolean shouldSkipField(com.google.gson.FieldAttributes arg0);

    public abstract boolean shouldSkipClass(java.lang.Class arg0);

}
