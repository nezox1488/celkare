package com.mojang.datafixers.optics.profunctors;

// Декомпилировано с демаппингом из: com/mojang/datafixers/optics/profunctors/Profunctor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Profunctor implements com.mojang.datafixers.kinds.Kind2 {

    // ========== МЕТОДЫ ==========

    public static com.mojang.datafixers.optics.profunctors.Profunctor unbox(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.datafixers.FunctionType dimap(java.util.function.Function arg0, java.util.function.Function arg1);

    public com.mojang.datafixers.kinds.App2 dimap(com.mojang.datafixers.kinds.App2 arg0, java.util.function.Function arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.optics.profunctors.Profunctor.dimap, com.mojang.datafixers.FunctionType.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.kinds.App2 dimap(java.util.function.Supplier arg0, java.util.function.Function arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.optics.profunctors.Profunctor.dimap, java.util.function.Supplier.get, com.mojang.datafixers.FunctionType.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.kinds.App2 lmap(com.mojang.datafixers.kinds.App2 arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.Function.identity, com.mojang.datafixers.optics.profunctors.Profunctor.dimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.kinds.App2 rmap(com.mojang.datafixers.kinds.App2 arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.Function.identity, com.mojang.datafixers.optics.profunctors.Profunctor.dimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
