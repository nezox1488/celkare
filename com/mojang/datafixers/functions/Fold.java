package com.mojang.datafixers.functions;

// Декомпилировано с демаппингом из: com/mojang/datafixers/functions/Fold.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Fold extends com.mojang.datafixers.functions.PointFree {

    // ========== ПОЛЯ ==========
    private static final java.util.Map HMAP_CACHE;
    private static final java.util.Map HMAP_APPLY_CACHE;
    protected final com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType aType;
    protected final com.mojang.datafixers.RewriteResult function;
    protected final com.mojang.datafixers.types.families.Algebra algebra;
    protected final int index;

    // ========== МЕТОДЫ ==========

    public Fold(com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType arg0, com.mojang.datafixers.RewriteResult arg1, com.mojang.datafixers.types.families.Algebra arg2, int arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.functions.PointFree.<init>
        // Доступ к полям: com.mojang.datafixers.functions.Fold.aType, com.mojang.datafixers.functions.Fold.function, com.mojang.datafixers.functions.Fold.algebra, com.mojang.datafixers.functions.Fold.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.mojang.datafixers.functions.PointFree cap(com.mojang.datafixers.RewriteResult arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.newType, com.mojang.datafixers.View.function, com.mojang.datafixers.functions.Functions.comp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Function eval() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(int arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "fold(", ", ", ", \n" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.datafixers.functions.Fold.indent, com.mojang.datafixers.types.families.Algebra.toString, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.functions.Fold.aType, com.mojang.datafixers.functions.Fold.index, com.mojang.datafixers.functions.Fold.algebra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.datafixers.functions.Fold.aType, com.mojang.datafixers.functions.Fold.algebra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.functions.Fold.aType, com.mojang.datafixers.functions.Fold.algebra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.util.function.Function lambda$eval$3(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$null$2(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.family, com.mojang.datafixers.util.Pair.of, java.util.Map.computeIfAbsent, java.lang.Integer.valueOf, com.mojang.datafixers.functions.Fold.cap
        // Доступ к полям: com.mojang.datafixers.functions.Fold.aType, com.mojang.datafixers.functions.Fold.HMAP_CACHE, com.mojang.datafixers.functions.Fold.algebra, com.mojang.datafixers.functions.Fold.HMAP_APPLY_CACHE, com.mojang.datafixers.functions.Fold.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.RewriteResult lambda$null$1(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.util.Pair.getSecond, java.lang.Integer.intValue, java.util.function.IntFunction.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.function.IntFunction lambda$null$0(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.types.families.RecursiveTypeFamily.template, com.mojang.datafixers.util.Pair.getSecond, com.mojang.datafixers.types.families.RecursiveTypeFamily.fold, com.mojang.datafixers.types.templates.TypeTemplate.hmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
