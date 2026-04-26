package com.mojang.datafixers.optics.profunctors;

// Декомпилировано с демаппингом из: com/mojang/datafixers/optics/profunctors/MonoidProfunctor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MonoidProfunctor implements com.mojang.datafixers.optics.profunctors.Profunctor {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.datafixers.kinds.App2 zero(com.mojang.datafixers.kinds.App2 arg0);

    public abstract com.mojang.datafixers.kinds.App2 plus(com.mojang.datafixers.kinds.App2 arg0);

    public com.mojang.datafixers.kinds.App2 compose(com.mojang.datafixers.kinds.App2 arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.optics.Procompose.<init>, com.mojang.datafixers.optics.profunctors.MonoidProfunctor.plus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
