package com.mojang.datafixers.kinds;

// Декомпилировано с демаппингом из: com/mojang/datafixers/kinds/Traversable.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Traversable implements com.mojang.datafixers.kinds.Functor {

    // ========== МЕТОДЫ ==========

    public static com.mojang.datafixers.kinds.Traversable unbox(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.datafixers.kinds.App traverse(com.mojang.datafixers.kinds.Applicative arg0, java.util.function.Function arg1, com.mojang.datafixers.kinds.App arg2);

    public com.mojang.datafixers.kinds.App flip(com.mojang.datafixers.kinds.Applicative arg0, com.mojang.datafixers.kinds.App arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.Function.identity, com.mojang.datafixers.kinds.Traversable.traverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
