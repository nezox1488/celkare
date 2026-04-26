package com.mojang.datafixers;

// Декомпилировано с демаппингом из: com/mojang/datafixers/TypeRewriteRule.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TypeRewriteRule {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Optional rewrite(com.mojang.datafixers.types.Type arg0);

    public static com.mojang.datafixers.TypeRewriteRule nop() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.datafixers.TypeRewriteRule$Nop.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule seq(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule$Seq.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule seq(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.TypeRewriteRule arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.nop, java.util.Objects.equals, com.google.common.collect.ImmutableList.of, com.mojang.datafixers.TypeRewriteRule.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule seq(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.TypeRewriteRule[] arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule orElse(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.TypeRewriteRule arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule orElse(com.mojang.datafixers.TypeRewriteRule arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule$OrElse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule all(com.mojang.datafixers.TypeRewriteRule arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule$All.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule one(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule$One.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule once(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule checkOnce(com.mojang.datafixers.TypeRewriteRule arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule everywhere(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.functions.PointFreeRule arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule$Everywhere.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.TypeRewriteRule ifSame(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule$IfSame.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.TypeRewriteRule lambda$once$1(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.once, com.mojang.datafixers.TypeRewriteRule.one
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.TypeRewriteRule lambda$orElse$0(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
