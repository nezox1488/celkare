package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/TypeTemplate.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TypeTemplate {

    // ========== МЕТОДЫ ==========

    public abstract int size();

    public abstract com.mojang.datafixers.types.families.TypeFamily apply(com.mojang.datafixers.types.families.TypeFamily arg0);

    public com.mojang.datafixers.types.Type toSimpleType() {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate$1.<init>, com.mojang.datafixers.types.templates.TypeTemplate.apply, com.mojang.datafixers.types.families.TypeFamily.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.datafixers.util.Either findFieldOrType(int arg0, java.lang.String arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.types.Type arg3);

    public abstract java.util.function.IntFunction hmap(com.mojang.datafixers.types.families.TypeFamily arg0, java.util.function.IntFunction arg1);

    public abstract com.mojang.datafixers.FamilyOptic applyO(com.mojang.datafixers.FamilyOptic arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2);

}
