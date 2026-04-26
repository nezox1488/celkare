package com.mojang.datafixers.types;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/Type.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Type implements com.mojang.datafixers.kinds.App {

    // ========== ПОЛЯ ==========
    private static final java.util.Map PENDING_REWRITE_CACHE;
    private static final java.util.Map REWRITE_CACHE;
    private com.mojang.datafixers.types.templates.TypeTemplate template;
    private com.mojang.serialization.Codec codec;

    // ========== МЕТОДЫ ==========

    public Type() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.datafixers.types.Type unbox(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.RewriteResult rewriteOrNop(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.rewrite, com.mojang.datafixers.DataFixUtils.orElseGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.RewriteResult opticView(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.RewriteResult arg1, com.mojang.datafixers.TypedOptic arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.function, com.mojang.datafixers.functions.Functions.id, java.util.Objects.equals, com.mojang.datafixers.RewriteResult.nop
        // Доступ к полям: com.mojang.datafixers.FunctionType$Instance$Mu.TYPE_TOKEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.RewriteResult all(com.mojang.datafixers.TypeRewriteRule arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.datafixers.RewriteResult.nop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional one(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional everywhere(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.functions.PointFreeRule arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.orElse, com.mojang.datafixers.TypeRewriteRule.everywhere, com.mojang.datafixers.TypeRewriteRule.all, com.mojang.datafixers.TypeRewriteRule.seq, com.mojang.datafixers.types.Type.rewrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type updateMu(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate template() {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.Type.buildTemplate
        // Доступ к полям: com.mojang.datafixers.types.Type.template
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.datafixers.types.templates.TypeTemplate buildTemplate();

    public java.util.Optional findChoiceType(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findCheckedType(int arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.mojang.serialization.DataResult read(com.mojang.serialization.Dynamic arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.Dynamic.getOps, com.mojang.serialization.Dynamic.getValue, com.mojang.serialization.Codec.decode, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.mojang.serialization.Codec codec() {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.Type.buildCodec
        // Доступ к полям: com.mojang.datafixers.types.Type.codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.mojang.serialization.Codec buildCodec();

    public final com.mojang.serialization.DataResult write(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.DynamicOps.empty, com.mojang.serialization.Codec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.mojang.serialization.DataResult writeDynamic(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.write, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult readTyped(com.mojang.serialization.Dynamic arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Dynamic.getOps, com.mojang.serialization.Dynamic.getValue, com.mojang.datafixers.types.Type.readTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult readTyped(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.Codec.decode, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult read(com.mojang.serialization.DynamicOps arg0, com.mojang.datafixers.TypeRewriteRule arg1, com.mojang.datafixers.functions.PointFreeRule arg2, java.lang.Object arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.Codec.decode, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult readAndWrite(com.mojang.serialization.DynamicOps arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.TypeRewriteRule arg2, com.mojang.datafixers.functions.PointFreeRule arg3, java.lang.Object arg4) {
        // Байткод инструкций: 41
        // Строковые константы: "Could not build a rewrite rule...", " "
        // Вызовы методов: com.mojang.datafixers.types.Type.rewrite, java.util.Optional.isPresent, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult capWrite(com.mojang.serialization.DynamicOps arg0, com.mojang.datafixers.types.Type arg1, java.lang.Object arg2, java.lang.Object arg3, com.mojang.datafixers.View arg4) {
        // Байткод инструкций: 26
        // Строковые константы: "Rewritten type doesn't match"
        // Вызовы методов: com.mojang.datafixers.View.newType, com.mojang.datafixers.types.Type.equals, com.mojang.serialization.DataResult.error, com.mojang.datafixers.types.Type.codec, com.mojang.datafixers.View.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional rewrite(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.functions.PointFreeRule arg1) {
        // Байткод инструкций: 56
        // Вызовы методов: org.apache.commons.lang3.tuple.Triple.of, java.util.Map.get, org.apache.commons.lang3.mutable.MutableObject.<init>, java.util.Map.computeIfAbsent, org.apache.commons.lang3.mutable.MutableObject.getValue и другие...
        // Доступ к полям: com.mojang.datafixers.types.Type.REWRITE_CACHE, com.mojang.datafixers.types.Type.PENDING_REWRITE_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type getSetType(com.mojang.datafixers.OpticFinder arg0, com.mojang.datafixers.types.Type arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.OpticFinder.findType, com.mojang.datafixers.util.Either.orThrow, com.mojang.datafixers.TypedOptic.tType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findFieldTypeOpt(java.lang.String arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type findFieldType(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.findFieldTypeOpt, java.util.Optional.orElseThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.OpticFinder findField(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.findFieldType, com.mojang.datafixers.FieldFinder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional point(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional pointTyped(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.point, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findTypeCached(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.Type.findType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findType(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.types.Type$TypeMatcher.match, com.mojang.datafixers.util.Either.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findTypeInChildren(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3) {
        // Байткод инструкций: 6
        // Строковые константы: "No more children"
        // Вызовы методов: com.mojang.datafixers.types.Type$FieldNotFoundException.<init>, com.mojang.datafixers.util.Either.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.OpticFinder finder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.datafixers.DSL.typeFinder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional ifSame(com.mojang.datafixers.Typed arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.Typed.getType, com.mojang.datafixers.Typed.getValue, com.mojang.datafixers.types.Type.ifSame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional ifSame(com.mojang.datafixers.types.Type arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.types.Type.equals, java.util.Optional.of, java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional ifSame(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.types.Type.equals, java.util.Optional.of, java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.types.Type.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean equals(java.lang.Object arg0, boolean arg1, boolean arg2);

    private com.mojang.datafixers.util.Either lambda$findType$15(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3, com.mojang.datafixers.types.Type$FieldNotFoundException arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.datafixers.types.Type.findTypeInChildren, com.mojang.datafixers.util.Either.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.Typed lambda$pointTyped$14(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.Typed.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalArgumentException lambda$findFieldType$13(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Field not found: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$rewrite$12(com.mojang.datafixers.functions.PointFreeRule arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.rewrite, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.RewriteResult lambda$null$11(com.mojang.datafixers.RewriteResult arg0, com.mojang.datafixers.View arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.RewriteResult.recData, com.mojang.datafixers.RewriteResult.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.concurrent.CompletableFuture lambda$rewrite$10(org.apache.commons.lang3.mutable.MutableObject arg0, org.apache.commons.lang3.tuple.Triple arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.CompletableFuture.<init>, org.apache.commons.lang3.mutable.MutableObject.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$readAndWrite$9(com.mojang.serialization.DynamicOps arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.View arg2, com.mojang.datafixers.util.Pair arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.util.Pair.getSecond, com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.types.Type.capWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Pair lambda$read$8(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.functions.PointFreeRule arg1, com.mojang.serialization.DynamicOps arg2, com.mojang.datafixers.util.Pair arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.util.Pair.mapFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional lambda$null$7(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.functions.PointFreeRule arg1, com.mojang.serialization.DynamicOps arg2, java.lang.Object arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.rewrite, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$6(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1, com.mojang.datafixers.RewriteResult arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.function, com.mojang.datafixers.functions.PointFree.evalCached, java.util.function.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Pair lambda$readTyped$5(com.mojang.serialization.DynamicOps arg0, com.mojang.datafixers.util.Pair arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.util.Pair.mapFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.Typed lambda$null$4(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.Typed.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.Dynamic lambda$writeDynamic$3(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Dynamic.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$read$2(com.mojang.serialization.Dynamic arg0, com.mojang.datafixers.util.Pair arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.util.Pair.mapSecond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.Dynamic lambda$null$1(com.mojang.serialization.Dynamic arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Dynamic.getOps, com.mojang.serialization.Dynamic.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$rewriteOrNop$0() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.datafixers.RewriteResult.nop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
