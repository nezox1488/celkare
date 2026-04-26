package com.mojang.datafixers.functions;

// Декомпилировано с демаппингом из: com/mojang/datafixers/functions/PointFree.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class PointFree {

    // ========== ПОЛЯ ==========
    private volatile boolean initialized;
    private java.util.function.Function value;

    // ========== МЕТОДЫ ==========

    public PointFree() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.function.Function evalCached() {
        // Байткод инструкций: 34
        // Вызовы методов: com.mojang.datafixers.functions.PointFree.eval
        // Доступ к полям: com.mojang.datafixers.functions.PointFree.initialized, com.mojang.datafixers.functions.PointFree.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.function.Function eval();

    java.util.Optional all(com.mojang.datafixers.functions.PointFreeRule arg0, com.mojang.datafixers.types.Type arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Optional.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Optional one(com.mojang.datafixers.functions.PointFreeRule arg0, com.mojang.datafixers.types.Type arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.functions.PointFree.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String indent(int arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "  "
        // Вызовы методов: org.apache.commons.lang3.StringUtils.repeat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.String toString(int arg0);

}
