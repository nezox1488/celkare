package com.mojang.datafixers;

// Декомпилировано с демаппингом из: com/mojang/datafixers/DataFixer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface DataFixer {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.serialization.Dynamic update(com.mojang.datafixers.DSL$TypeReference arg0, com.mojang.serialization.Dynamic arg1, int arg2, int arg3);

    public abstract com.mojang.datafixers.schemas.Schema getSchema(int arg0);

}
