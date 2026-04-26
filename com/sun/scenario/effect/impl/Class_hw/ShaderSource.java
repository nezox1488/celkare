package com.sun.scenario.effect.impl.hw;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/hw/ShaderSource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ShaderSource {

    // ========== МЕТОДЫ ==========

    public abstract java.io.InputStream loadSource(java.lang.String arg0);

    public abstract com.sun.scenario.effect.Effect$AccelType getAccelType();

}
