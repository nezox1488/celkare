package com.mojang.datafixers.optics;

// Декомпилировано с демаппингом из: com/mojang/datafixers/optics/Optic.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Optic {

    // ========== МЕТОДЫ ==========

    public abstract java.util.function.Function eval(com.mojang.datafixers.kinds.App arg0);

    public com.mojang.datafixers.optics.Optic compose(com.mojang.datafixers.optics.Optic arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.optics.Optic$CompositionOptic.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.optics.Optic composeUnchecked(com.mojang.datafixers.optics.Optic arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.optics.Optic$CompositionOptic.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional upCast(java.util.Set arg0, com.google.common.reflect.TypeToken arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Set.stream, java.util.stream.Stream.allMatch, java.util.Optional.of, java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$upCast$0(com.google.common.reflect.TypeToken arg0, com.google.common.reflect.TypeToken arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.TypeToken.isSupertypeOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
