package com.mojang.datafixers.optics.profunctors;

// Декомпилировано с демаппингом из: com/mojang/datafixers/optics/profunctors/TraversalP.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TraversalP implements com.mojang.datafixers.optics.profunctors.AffineP {

    // ========== МЕТОДЫ ==========

    public static com.mojang.datafixers.optics.profunctors.TraversalP unbox(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.datafixers.kinds.App2 wander(com.mojang.datafixers.optics.Wander arg0, com.mojang.datafixers.kinds.App2 arg1);

    public com.mojang.datafixers.kinds.App2 traverse(com.mojang.datafixers.kinds.Traversable arg0, com.mojang.datafixers.kinds.App2 arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.optics.profunctors.TraversalP$1.<init>, com.mojang.datafixers.optics.profunctors.TraversalP.wander
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.kinds.App2 first(com.mojang.datafixers.kinds.App2 arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.util.Pair$Instance.<init>, com.mojang.datafixers.optics.profunctors.TraversalP.traverse, com.mojang.datafixers.optics.profunctors.TraversalP.dimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.kinds.App2 left(com.mojang.datafixers.kinds.App2 arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.util.Either$Instance.<init>, com.mojang.datafixers.optics.profunctors.TraversalP.traverse, com.mojang.datafixers.optics.profunctors.TraversalP.dimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.optics.profunctors.FunctorProfunctor toFP3() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.optics.profunctors.TraversalP$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.kinds.App lambda$left$1(com.mojang.datafixers.util.Either arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.kinds.App lambda$first$0(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
