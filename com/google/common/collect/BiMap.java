package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/BiMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BiMap implements java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1);

    public abstract java.lang.Object forcePut(java.lang.Object arg0, java.lang.Object arg1);

    public abstract void putAll(java.util.Map arg0);

    public abstract java.util.Set values();

    public abstract com.google.common.collect.BiMap inverse();

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.BiMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
