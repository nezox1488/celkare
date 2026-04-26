package com.mojang.datafixers.util;

// Декомпилировано с демаппингом из: com/mojang/datafixers/util/Either.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Either implements com.mojang.datafixers.kinds.App {

    // ========== МЕТОДЫ ==========

    public static com.mojang.datafixers.util.Either unbox(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Either() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.mojang.datafixers.util.Either mapBoth(java.util.function.Function arg0, java.util.function.Function arg1);

    public abstract java.lang.Object map(java.util.function.Function arg0, java.util.function.Function arg1);

    public abstract com.mojang.datafixers.util.Either ifLeft(java.util.function.Consumer arg0);

    public abstract com.mojang.datafixers.util.Either ifRight(java.util.function.Consumer arg0);

    public abstract java.util.Optional left();

    public abstract java.util.Optional right();

    public com.mojang.datafixers.util.Either mapLeft(java.util.function.Function arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either mapRight(java.util.function.Function arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.util.Either left(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.util.Either$Left.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.util.Either right(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.util.Either$Right.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object orThrow() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either swap() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either flatMap(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$orThrow$3(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.RuntimeException.<init>, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$orThrow$2(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Either lambda$mapRight$1(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Function.apply, com.mojang.datafixers.util.Either.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Either lambda$mapLeft$0(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Function.apply, com.mojang.datafixers.util.Either.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Either(com.mojang.datafixers.util.Either$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.datafixers.util.Either.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
