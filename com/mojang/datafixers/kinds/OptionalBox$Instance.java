package com.mojang.datafixers.kinds;

// Декомпилировано с демаппингом из: com/mojang/datafixers/kinds/OptionalBox$Instance.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum OptionalBox$Instance extends java.lang.Enum implements com.mojang.datafixers.kinds.Applicative, com.mojang.datafixers.kinds.Traversable {

    // ========== ПОЛЯ ==========
    public static final com.mojang.datafixers.kinds.OptionalBox$Instance INSTANCE;
    private static final com.mojang.datafixers.kinds.OptionalBox$Instance[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.mojang.datafixers.kinds.OptionalBox$Instance[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.mojang.datafixers.kinds.OptionalBox$Instance;.clone
        // Доступ к полям: com.mojang.datafixers.kinds.OptionalBox$Instance.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.kinds.OptionalBox$Instance valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private OptionalBox$Instance(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.kinds.App map(java.util.function.Function arg0, com.mojang.datafixers.kinds.App arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.kinds.OptionalBox.unbox, java.util.Optional.map, com.mojang.datafixers.kinds.OptionalBox.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.kinds.App point(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Optional.of, com.mojang.datafixers.kinds.OptionalBox.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Function lift1(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.BiFunction lift2(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.kinds.App traverse(com.mojang.datafixers.kinds.Applicative arg0, java.util.function.Function arg1, com.mojang.datafixers.kinds.App arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.mojang.datafixers.kinds.OptionalBox.unbox, java.util.Optional.map, java.util.Optional.isPresent, java.util.Optional.get, com.mojang.datafixers.kinds.Applicative.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.kinds.App lambda$traverse$6(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Optional.of, com.mojang.datafixers.kinds.OptionalBox.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.kinds.App lambda$lift2$5(com.mojang.datafixers.kinds.App arg0, com.mojang.datafixers.kinds.App arg1, com.mojang.datafixers.kinds.App arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.kinds.OptionalBox.unbox, java.util.Optional.flatMap, com.mojang.datafixers.kinds.OptionalBox.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$null$4(com.mojang.datafixers.kinds.App arg0, com.mojang.datafixers.kinds.App arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.kinds.OptionalBox.unbox, java.util.Optional.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$null$3(com.mojang.datafixers.kinds.App arg0, java.util.function.BiFunction arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.kinds.OptionalBox.unbox, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$2(java.util.function.BiFunction arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.BiFunction.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.kinds.App lambda$lift1$1(com.mojang.datafixers.kinds.App arg0, com.mojang.datafixers.kinds.App arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.kinds.OptionalBox.unbox, java.util.Optional.flatMap, com.mojang.datafixers.kinds.OptionalBox.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$null$0(com.mojang.datafixers.kinds.App arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.kinds.OptionalBox.unbox, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
