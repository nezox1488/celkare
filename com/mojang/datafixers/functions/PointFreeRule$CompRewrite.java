package com.mojang.datafixers.functions;

// Декомпилировано с демаппингом из: com/mojang/datafixers/functions/PointFreeRule$CompRewrite.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface PointFreeRule$CompRewrite implements com.mojang.datafixers.functions.PointFreeRule {

    // ========== МЕТОДЫ ==========

    public java.util.Optional rewrite(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.functions.PointFree arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule$CompRewrite.doRewrite, java.util.Optional.map, java.util.Optional.empty и другие...
        // Доступ к полям: com.mojang.datafixers.functions.Comp.first, com.mojang.datafixers.functions.Comp.second, com.mojang.datafixers.functions.Comp.middleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFree buildLeft(com.mojang.datafixers.functions.PointFree arg0, com.mojang.datafixers.functions.Comp arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.functions.Comp.<init>
        // Доступ к полям: com.mojang.datafixers.functions.Comp.middleType, com.mojang.datafixers.functions.Comp.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFree buildRight(com.mojang.datafixers.functions.Comp arg0, com.mojang.datafixers.functions.PointFree arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.functions.Comp.<init>
        // Доступ к полям: com.mojang.datafixers.functions.Comp.middleType, com.mojang.datafixers.functions.Comp.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFree buildLeftNested(com.mojang.datafixers.functions.Comp arg0, com.mojang.datafixers.functions.Comp arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.mojang.datafixers.functions.Comp.<init>
        // Доступ к полям: com.mojang.datafixers.functions.Comp.middleType, com.mojang.datafixers.functions.Comp.first, com.mojang.datafixers.functions.Comp.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFree buildRightNested(com.mojang.datafixers.functions.Comp arg0, com.mojang.datafixers.functions.Comp arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.mojang.datafixers.functions.Comp.<init>
        // Доступ к полям: com.mojang.datafixers.functions.Comp.middleType, com.mojang.datafixers.functions.Comp.first, com.mojang.datafixers.functions.Comp.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.Optional doRewrite(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.functions.PointFree arg2, com.mojang.datafixers.functions.PointFree arg3);

    private static com.mojang.datafixers.functions.PointFree lambda$rewrite$1(com.mojang.datafixers.functions.Comp arg0, com.mojang.datafixers.functions.PointFree arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule$CompRewrite.buildRightNested, com.mojang.datafixers.functions.PointFreeRule$CompRewrite.buildLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFree lambda$rewrite$0(com.mojang.datafixers.functions.Comp arg0, com.mojang.datafixers.functions.PointFree arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule$CompRewrite.buildLeftNested, com.mojang.datafixers.functions.PointFreeRule$CompRewrite.buildRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
