package com.viaversion.viaversion.libs.kyori.adventure.text.flattener;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/flattener/ComponentFlattener$Builder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ComponentFlattener$Builder implements com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder, com.viaversion.viaversion.libs.kyori.adventure.util.Buildable$Builder {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder mapper(java.lang.Class arg0, java.util.function.Function arg1);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder complexMapper(java.lang.Class arg0, java.util.function.BiConsumer arg1);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder unknownMapper(java.util.function.Function arg0);

}
