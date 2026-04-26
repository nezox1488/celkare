package com.mojang.datafixers.optics;

// Декомпилировано с демаппингом из: com/mojang/datafixers/optics/Affine.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Affine implements com.mojang.datafixers.kinds.App2, com.mojang.datafixers.optics.Optic {

    // ========== МЕТОДЫ ==========

    public static com.mojang.datafixers.optics.Affine unbox(com.mojang.datafixers.kinds.App2 arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.datafixers.util.Either preview(java.lang.Object arg0);

    public abstract java.lang.Object set(java.lang.Object arg0, java.lang.Object arg1);

    public com.mojang.datafixers.FunctionType eval(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.optics.profunctors.Cartesian.unbox, com.mojang.datafixers.optics.profunctors.Cocartesian.unbox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Function eval(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.optics.Affine.eval
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.kinds.App2 lambda$eval$4(com.mojang.datafixers.optics.profunctors.Cartesian arg0, com.mojang.datafixers.optics.profunctors.Cocartesian arg1, com.mojang.datafixers.kinds.App2 arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.optics.profunctors.Cartesian.first, com.mojang.datafixers.optics.profunctors.Cartesian.rmap, com.mojang.datafixers.optics.profunctors.Cocartesian.left, com.mojang.datafixers.optics.profunctors.Cartesian.dimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$3(com.mojang.datafixers.util.Either arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Function.identity, com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Either lambda$null$2(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.optics.Affine.preview, com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Either lambda$null$1(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.util.Pair.of, com.mojang.datafixers.util.Either.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$null$0(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.util.Pair.getSecond, com.mojang.datafixers.optics.Affine.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
