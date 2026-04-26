package com.mojang.datafixers.functions;

// Декомпилировано с демаппингом из: com/mojang/datafixers/functions/PointFreeRule.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface PointFreeRule {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Optional rewrite(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.functions.PointFree arg1);

    public java.util.Optional rewrite(com.mojang.datafixers.View arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.View.getFuncType, com.mojang.datafixers.View.function, com.mojang.datafixers.functions.PointFreeRule.rewrite, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.functions.PointFree rewriteOrNop(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.functions.PointFree arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule.rewrite, com.mojang.datafixers.DataFixUtils.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.View rewriteOrNop(com.mojang.datafixers.View arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule.rewrite, com.mojang.datafixers.DataFixUtils.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule nop() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.datafixers.functions.PointFreeRule$Nop.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule seq(com.mojang.datafixers.functions.PointFreeRule arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.mojang.datafixers.functions.PointFreeRule.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule seq(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule$Seq.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule orElse(com.mojang.datafixers.functions.PointFreeRule arg0, com.mojang.datafixers.functions.PointFreeRule arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule$OrElse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule orElseStrict(com.mojang.datafixers.functions.PointFreeRule arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule$OrElse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule all(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule$All.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule one(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule$One.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule once(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule.orElseStrict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule many(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule$Many.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.functions.PointFreeRule everywhere(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule.orElse, com.mojang.datafixers.functions.PointFreeRule.seq
        // Доступ к полям: com.mojang.datafixers.functions.PointFreeRule$Nop.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$everywhere$4(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule.everywhere, com.mojang.datafixers.functions.PointFreeRule.all
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$once$3(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule.once, com.mojang.datafixers.functions.PointFreeRule.one
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$orElse$2(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$seq$1(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.View lambda$rewrite$0(com.mojang.datafixers.View arg0, com.mojang.datafixers.functions.PointFree arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType, com.mojang.datafixers.View.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
