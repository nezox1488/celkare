package com.mojang.datafixers;

// Декомпилировано с демаппингом из: com/mojang/datafixers/View.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class View implements com.mojang.datafixers.kinds.App2 {

    // ========== ПОЛЯ ==========
    private final com.mojang.datafixers.types.Type type;
    protected final com.mojang.datafixers.types.Type newType;
    private final com.mojang.datafixers.functions.PointFree function;

    // ========== МЕТОДЫ ==========

    static com.mojang.datafixers.View unbox(com.mojang.datafixers.kinds.App2 arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.View nopView(com.mojang.datafixers.types.Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.functions.Functions.id, com.mojang.datafixers.View.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public View(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.functions.PointFree arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType, com.mojang.datafixers.View.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.types.Type type() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.View.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type newType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.View.newType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.functions.PointFree function() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.View.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type getFuncType() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.DSL.func
        // Доступ к полям: com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "View[", ",", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.View.function, com.mojang.datafixers.View.newType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType, com.mojang.datafixers.View.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType, com.mojang.datafixers.View.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Optional rewrite(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.DSL.func, com.mojang.datafixers.View.function, com.mojang.datafixers.functions.PointFreeRule.rewrite, java.util.Optional.map
        // Доступ к полям: com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.View rewriteOrNop(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.View.rewrite, com.mojang.datafixers.DataFixUtils.orElse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.View flatMap(java.util.function.Function arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.function.Function.apply, com.mojang.datafixers.View.function, com.mojang.datafixers.functions.Functions.comp, com.mojang.datafixers.View.<init>
        // Доступ к полям: com.mojang.datafixers.View.newType, com.mojang.datafixers.View.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.View create(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.functions.PointFree arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.View.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.View create(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, java.util.function.Function arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.functions.Functions.fun, com.mojang.datafixers.View.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.View compose(com.mojang.datafixers.View arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.mojang.datafixers.View.function, com.mojang.datafixers.functions.Functions.id, java.util.Objects.equals, com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType
        // Доступ к полям: com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.View lambda$rewrite$0(com.mojang.datafixers.functions.PointFree arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.View.create
        // Доступ к полям: com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
