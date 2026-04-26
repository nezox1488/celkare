package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/DataResult.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DataResult implements com.mojang.datafixers.kinds.App {

    // ========== ПОЛЯ ==========
    private final com.mojang.datafixers.util.Either result;
    private final com.mojang.serialization.Lifecycle lifecycle;

    // ========== МЕТОДЫ ==========

    public static com.mojang.serialization.DataResult unbox(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.DataResult success(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Lifecycle.experimental, com.mojang.serialization.DataResult.success
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.DataResult error(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Lifecycle.experimental, com.mojang.serialization.DataResult.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.DataResult error(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Lifecycle.experimental, com.mojang.serialization.DataResult.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.DataResult success(java.lang.Object arg0, com.mojang.serialization.Lifecycle arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.util.Either.left, com.mojang.serialization.DataResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.DataResult error(java.lang.String arg0, java.lang.Object arg1, com.mojang.serialization.Lifecycle arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Optional.of, com.mojang.serialization.DataResult$PartialResult.<init>, com.mojang.datafixers.util.Either.right, com.mojang.serialization.DataResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.DataResult error(java.lang.String arg0, com.mojang.serialization.Lifecycle arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Optional.empty, com.mojang.serialization.DataResult$PartialResult.<init>, com.mojang.datafixers.util.Either.right, com.mojang.serialization.DataResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.function.Function partialGet(java.util.function.Function arg0, java.util.function.Supplier arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult create(com.mojang.datafixers.util.Either arg0, com.mojang.serialization.Lifecycle arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DataResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private DataResult(com.mojang.datafixers.util.Either arg0, com.mojang.serialization.Lifecycle arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.serialization.DataResult.result, com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.util.Either get() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional result() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Either.left
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Lifecycle lifecycle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional resultOrPartial(java.util.function.Consumer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrThrow(boolean arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional error() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Either.right
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult map(java.util.function.Function arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.util.Either.mapBoth, com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.result, com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult promotePartial(java.util.function.Consumer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String appendMessages(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "; "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult flatMap(java.util.function.Function arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.util.Either.map
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult method11(com.mojang.serialization.DataResult arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.util.Either.map, com.mojang.serialization.Lifecycle.add, com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.result, com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult apply2(java.util.function.BiFunction arg0, com.mojang.serialization.DataResult arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DataResult.instance, com.mojang.serialization.DataResult$Instance.apply2, com.mojang.serialization.DataResult.unbox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult apply2stable(java.util.function.BiFunction arg0, com.mojang.serialization.DataResult arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.serialization.DataResult.instance, com.mojang.datafixers.kinds.Applicative.point, com.mojang.serialization.DataResult.unbox, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.setLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult apply3(com.mojang.datafixers.util.Function3 arg0, com.mojang.serialization.DataResult arg1, com.mojang.serialization.DataResult arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DataResult.instance, com.mojang.serialization.DataResult$Instance.apply3, com.mojang.serialization.DataResult.unbox
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult setPartial(java.util.function.Supplier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.util.Either.mapRight, com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.result, com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult setPartial(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.util.Either.mapRight, com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.result, com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult mapError(java.util.function.UnaryOperator arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.util.Either.mapRight, com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.result, com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult setLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult addLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.Lifecycle.add, com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.result, com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.DataResult$Instance instance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.serialization.DataResult$Instance.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "DataResult["
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult$PartialResult lambda$mapError$27(java.util.function.UnaryOperator arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, java.util.function.UnaryOperator.apply, com.mojang.serialization.DataResult$PartialResult.access$500, com.mojang.serialization.DataResult$PartialResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult$PartialResult lambda$setPartial$26(java.lang.Object arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, java.util.Optional.of, com.mojang.serialization.DataResult$PartialResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult$PartialResult lambda$setPartial$25(java.util.function.Supplier arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, java.util.function.Supplier.get, java.util.Optional.of, com.mojang.serialization.DataResult$PartialResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Either lambda$ap$24(com.mojang.serialization.DataResult arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.util.Either.map, com.mojang.datafixers.util.Either.right
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult$PartialResult lambda$null$23(com.mojang.serialization.DataResult$PartialResult arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, com.mojang.serialization.DataResult.appendMessages, com.mojang.serialization.DataResult$PartialResult.access$500, java.util.Optional.flatMap, com.mojang.serialization.DataResult$PartialResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$null$22(com.mojang.serialization.DataResult$PartialResult arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$500, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$21(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult$PartialResult lambda$null$20(com.mojang.serialization.DataResult$PartialResult arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, com.mojang.serialization.DataResult$PartialResult.access$500, java.util.Optional.map, com.mojang.serialization.DataResult$PartialResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Either lambda$ap$19(com.mojang.serialization.DataResult arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.util.Either.mapBoth
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult$PartialResult lambda$null$18(java.lang.Object arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, com.mojang.serialization.DataResult$PartialResult.access$500, java.util.Optional.map, com.mojang.serialization.DataResult$PartialResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$17(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$16(java.lang.Object arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.function.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$flatMap$15(java.util.function.Function arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$500, java.util.Optional.map, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$null$14(com.mojang.serialization.DataResult$PartialResult arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, java.util.Optional.empty, com.mojang.serialization.DataResult$PartialResult.<init>, com.mojang.datafixers.util.Either.right, com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$null$13(java.util.function.Function arg0, com.mojang.serialization.DataResult$PartialResult arg1, java.lang.Object arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.DataResult.get, com.mojang.datafixers.util.Either.map, com.mojang.datafixers.util.Either.right, com.mojang.serialization.Lifecycle.add
        // Доступ к полям: com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult$PartialResult lambda$null$12(com.mojang.serialization.DataResult$PartialResult arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, com.mojang.serialization.DataResult.appendMessages, com.mojang.serialization.DataResult$PartialResult.access$500, com.mojang.serialization.DataResult$PartialResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult$PartialResult lambda$null$11(com.mojang.serialization.DataResult$PartialResult arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, java.util.Optional.of, com.mojang.serialization.DataResult$PartialResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$flatMap$10(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.function.Function.apply, com.mojang.serialization.DataResult.get, com.mojang.serialization.Lifecycle.add, com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$promotePartial$9(java.util.function.Consumer arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, java.util.function.Consumer.accept, com.mojang.serialization.DataResult$PartialResult.access$500, java.util.Optional.map, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$null$8(com.mojang.serialization.DataResult$PartialResult arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.util.Either.right, com.mojang.serialization.DataResult.create
        // Доступ к полям: com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$null$7(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.util.Either.left, com.mojang.serialization.DataResult.<init>
        // Доступ к полям: com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$promotePartial$6(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.util.Either.left, com.mojang.serialization.DataResult.<init>
        // Доступ к полям: com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult$PartialResult lambda$map$5(java.util.function.Function arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, com.mojang.serialization.DataResult$PartialResult.access$500, java.util.Optional.map, com.mojang.serialization.DataResult$PartialResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$getOrThrow$4(java.util.function.Consumer arg0, boolean arg1, com.mojang.serialization.DataResult$PartialResult arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, java.util.function.Consumer.accept, com.mojang.serialization.DataResult$PartialResult.access$500, java.util.Optional.isPresent, java.util.Optional.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$getOrThrow$3(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$resultOrPartial$2(java.util.function.Consumer arg0, com.mojang.serialization.DataResult$PartialResult arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DataResult$PartialResult.access$400, java.util.function.Consumer.accept, com.mojang.serialization.DataResult$PartialResult.access$500
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$partialGet$1(java.util.function.Function arg0, java.util.function.Supplier arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.function.Function.apply, java.util.Optional.ofNullable, java.util.Optional.map, java.util.Optional.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$null$0(java.util.function.Supplier arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.function.Supplier.get, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.DataResult.appendMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.mojang.datafixers.util.Either access$100(com.mojang.serialization.DataResult arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.DataResult.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.mojang.serialization.Lifecycle access$200(com.mojang.serialization.DataResult arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.DataResult.lifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    DataResult(com.mojang.datafixers.util.Either arg0, com.mojang.serialization.Lifecycle arg1, com.mojang.serialization.DataResult$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
