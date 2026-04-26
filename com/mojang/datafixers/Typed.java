package com.mojang.datafixers;

// Декомпилировано с демаппингом из: com/mojang/datafixers/Typed.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Typed {

    // ========== ПОЛЯ ==========
    protected final com.mojang.datafixers.types.Type type;
    protected final com.mojang.serialization.DynamicOps ops;
    protected final java.lang.Object value;

    // ========== МЕТОДЫ ==========

    public Typed(com.mojang.datafixers.types.Type arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.ops, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Typed[", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed$1.<init>, com.mojang.datafixers.optics.Forget$Instance.<init>, java.util.function.Function.identity
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed getTyped(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.TypedOptic.aType, com.mojang.datafixers.Typed$2.<init>, com.mojang.datafixers.optics.Forget$Instance.<init>
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.ops, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional getOptional(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed$3.<init>, com.mojang.datafixers.optics.ForgetOpt$Instance.<init>, com.mojang.datafixers.optics.Optics.forgetOpt
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrCreate(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.Typed.getOptional, com.mojang.datafixers.DataFixUtils.or, java.util.Optional.orElseThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(com.mojang.datafixers.OpticFinder arg0, java.lang.Object arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed$4.<init>, com.mojang.datafixers.optics.ForgetOpt$Instance.<init>, com.mojang.datafixers.optics.Optics.forgetOpt
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional getOptionalTyped(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed$5.<init>, com.mojang.datafixers.optics.ForgetOpt$Instance.<init>, com.mojang.datafixers.optics.Optics.forgetOpt
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed getOrCreateTyped(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.Typed.getOptionalTyped, com.mojang.datafixers.DataFixUtils.or, java.util.Optional.orElseThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed set(com.mojang.datafixers.OpticFinder arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.Typed.<init>, com.mojang.datafixers.Typed.set
        // Доступ к полям: com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed set(com.mojang.datafixers.OpticFinder arg0, com.mojang.datafixers.types.Type arg1, java.lang.Object arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.Typed.<init>, com.mojang.datafixers.Typed.set
        // Доступ к полям: com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed set(com.mojang.datafixers.OpticFinder arg0, com.mojang.datafixers.Typed arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed.setCap
        // Доступ к полям: com.mojang.datafixers.Typed.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.Typed setCap(com.mojang.datafixers.TypedOptic arg0, com.mojang.datafixers.Typed arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "set"
        // Вызовы методов: com.mojang.datafixers.Typed$6.<init>, com.mojang.datafixers.optics.ReForgetC$Instance.<init>, java.util.function.Function.identity, com.mojang.datafixers.util.Either.left, com.mojang.datafixers.optics.Optics.reForgetC
        // Доступ к полям: com.mojang.datafixers.Typed.value, com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed updateTyped(com.mojang.datafixers.OpticFinder arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.Typed.updateTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed updateTyped(com.mojang.datafixers.OpticFinder arg0, com.mojang.datafixers.types.Type arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed.updateCap
        // Доступ к полям: com.mojang.datafixers.Typed.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed update(com.mojang.datafixers.OpticFinder arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.Typed.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed update(com.mojang.datafixers.OpticFinder arg0, com.mojang.datafixers.types.Type arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed.updateCap
        // Доступ к полям: com.mojang.datafixers.Typed.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed updateRecursiveTyped(com.mojang.datafixers.OpticFinder arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.Typed.updateRecursiveTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed updateRecursiveTyped(com.mojang.datafixers.OpticFinder arg0, com.mojang.datafixers.types.Type arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed.updateCap
        // Доступ к полям: com.mojang.datafixers.Typed.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed updateRecursive(com.mojang.datafixers.OpticFinder arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.Typed.updateRecursive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed updateRecursive(com.mojang.datafixers.OpticFinder arg0, com.mojang.datafixers.types.Type arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed.updateCap
        // Доступ к полям: com.mojang.datafixers.Typed.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.Typed updateCap(com.mojang.datafixers.TypedOptic arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.mojang.datafixers.TypedOptic.upCast, java.util.Optional.orElseThrow, com.mojang.datafixers.optics.Optics.toTraversal, com.mojang.datafixers.optics.Traversal.wander, com.mojang.datafixers.FunctionType.apply
        // Доступ к полям: com.mojang.datafixers.optics.profunctors.TraversalP$Mu.TYPE_TOKEN, com.mojang.datafixers.kinds.IdF$Instance.INSTANCE, com.mojang.datafixers.Typed.value, com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAllTyped(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.Typed.getAll, java.util.List.stream
        // Доступ к полям: com.mojang.datafixers.Typed.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAll(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.mojang.datafixers.TypedOptic.upCast, java.util.Optional.orElseThrow, com.mojang.datafixers.optics.Optics.toTraversal, com.mojang.datafixers.kinds.Monoid.listMonoid, com.mojang.datafixers.kinds.Const$Instance.<init>
        // Доступ к полям: com.mojang.datafixers.optics.profunctors.TraversalP$Mu.TYPE_TOKEN, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed out() {
        // Байткод инструкций: 24
        // Строковые константы: "Not recursive"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.Typed.<init>
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.ops, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed inj1(com.mojang.datafixers.types.Type arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.datafixers.DSL.or, com.mojang.datafixers.optics.Inj1.<init>, com.mojang.datafixers.optics.Inj1.build, com.mojang.datafixers.Typed.<init>
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.ops, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.Typed inj2(com.mojang.datafixers.types.Type arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.datafixers.DSL.or, com.mojang.datafixers.optics.Inj2.<init>, com.mojang.datafixers.optics.Inj2.build, com.mojang.datafixers.Typed.<init>
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.ops, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.Typed pair(com.mojang.datafixers.Typed arg0, com.mojang.datafixers.Typed arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.datafixers.DSL.and, com.mojang.datafixers.util.Pair.of, com.mojang.datafixers.Typed.<init>
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.ops, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.Typed.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DynamicOps getOps() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult write() {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.writeDynamic
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.ops, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.kinds.App lambda$getAll$11(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.mojang.datafixers.kinds.Const.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.Typed lambda$getAllTyped$10(com.mojang.datafixers.OpticFinder arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.Typed.<init>
        // Доступ к полям: com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.kinds.App lambda$updateCap$9(java.util.function.Function arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Function.apply, com.mojang.datafixers.kinds.IdF.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$updateRecursiveTyped$8(java.util.function.Function arg0, com.mojang.datafixers.OpticFinder arg1, com.mojang.datafixers.TypedOptic arg2, java.lang.Object arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.Typed.<init>, java.util.function.Function.apply, com.mojang.datafixers.TypedOptic.bType, com.mojang.datafixers.types.Type.ifSame
        // Доступ к полям: com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalArgumentException lambda$null$7() {
        // Байткод инструкций: 5
        // Строковые константы: "Function didn't update to the ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$updateTyped$6(java.util.function.Function arg0, com.mojang.datafixers.OpticFinder arg1, com.mojang.datafixers.TypedOptic arg2, java.lang.Object arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.Typed.<init>, java.util.function.Function.apply, com.mojang.datafixers.TypedOptic.bType, com.mojang.datafixers.types.Type.ifSame
        // Доступ к полям: com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalArgumentException lambda$null$5() {
        // Байткод инструкций: 5
        // Строковые константы: "Function didn't update to the ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalStateException lambda$getOrCreateTyped$4(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Could not create default value..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.datafixers.OpticFinder.type, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional lambda$getOrCreateTyped$3(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.types.Type.pointTyped
        // Доступ к полям: com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.Typed lambda$getOptionalTyped$2(com.mojang.datafixers.TypedOptic arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.TypedOptic.aType, com.mojang.datafixers.Typed.<init>
        // Доступ к полям: com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalStateException lambda$getOrCreate$1(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Could not create default value..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.datafixers.OpticFinder.type, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional lambda$getOrCreate$0(com.mojang.datafixers.OpticFinder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.OpticFinder.type, com.mojang.datafixers.types.Type.point
        // Доступ к полям: com.mojang.datafixers.Typed.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
