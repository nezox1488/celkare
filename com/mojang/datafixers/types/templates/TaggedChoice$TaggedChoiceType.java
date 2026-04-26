package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/TaggedChoice$TaggedChoiceType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class TaggedChoice$TaggedChoiceType extends com.mojang.datafixers.types.Type {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final com.mojang.datafixers.types.Type keyType;
    protected final java.util.Map types;
    private final int hashCode;

    // ========== МЕТОДЫ ==========

    public TaggedChoice$TaggedChoiceType(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, java.util.Map arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.mojang.datafixers.types.Type.<init>, java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.keyType, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.RewriteResult all(com.mojang.datafixers.TypeRewriteRule arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 104
        // Строковые константы: "TaggedChoiceTypeRewriteResult "
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.stream, java.util.stream.Stream.map, java.util.stream.Stream.filter, com.mojang.datafixers.util.Pair.toMap и другие...
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.keyType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.RewriteResult elementResult(java.lang.Object arg0, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType arg1, com.mojang.datafixers.RewriteResult arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType, com.mojang.datafixers.TypedOptic.tagged, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.opticView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional one(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type updateMu(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.stream, java.util.stream.Stream.map, com.mojang.datafixers.util.Pair.toMap, java.util.stream.Stream.collect
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.keyType, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate buildTemplate() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.stream, java.util.stream.Stream.map, com.mojang.datafixers.util.Pair.toMap, java.util.stream.Stream.collect
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.keyType, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult encoder(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.getCodec, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.serialization.Codec buildCodec() {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.codecs.KeyDispatchCodec.unsafe, com.mojang.serialization.codecs.KeyDispatchCodec.codec
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.keyType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult getCodec(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.get, java.util.Optional.ofNullable, java.util.Optional.map, java.util.Optional.orElseGet
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findFieldTypeOpt(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.values, java.util.Collection.stream, java.util.stream.Stream.map, java.util.stream.Stream.filter, java.util.stream.Stream.findFirst
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional point(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.stream, java.util.stream.Stream.map, java.util.stream.Stream.filter, java.util.stream.Stream.findFirst
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional point(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.containsKey, java.util.Optional.empty, com.mojang.datafixers.util.Pair.of, com.mojang.datafixers.Typed.<init>, java.util.Optional.of
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findTypeInChildren(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3) {
        // Байткод инструкций: 146
        // Строковые константы: "Not found in any choices", "Could not merge TaggedChoiceTy..."
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.stream, java.util.stream.Stream.map, java.util.stream.Stream.filter, com.mojang.datafixers.util.Pair.toMap и другие...
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types, com.mojang.datafixers.optics.profunctors.Cartesian$Mu.TYPE_TOKEN, com.mojang.datafixers.optics.profunctors.AffineP$Mu.TYPE_TOKEN, com.mojang.datafixers.optics.profunctors.TraversalP$Mu.TYPE_TOKEN, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic cap(com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType arg0, java.lang.Object arg1, com.mojang.datafixers.TypedOptic arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.TypedOptic.sType, com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.TypedOptic.tagged, com.mojang.datafixers.TypedOptic.compose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findChoiceType(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Objects.equals, java.util.Optional.of, java.util.Optional.empty
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findCheckedType(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.values, java.util.Collection.stream, java.util.stream.Stream.map, java.util.stream.Stream.filter, java.util.stream.Stream.findFirst
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 77
        // Вызовы методов: java.util.Objects.equals, com.mojang.datafixers.types.Type.equals, java.util.Map.size, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.keyType, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "TaggedChoiceType[", ", ", ", \n" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.base.Joiner.on, com.google.common.base.Joiner.withKeyValueSeparator, com.google.common.base.Joiner$MapJoiner.join
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type getKeyType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.keyType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasType(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map types() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$findCheckedType$23(int arg0, com.mojang.datafixers.types.Type arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.types.Type.findCheckedType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$findTypeInChildren$22(java.util.Map arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map.containsKey, java.util.Map.get, com.mojang.datafixers.TypedOptic.tType, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$findTypeInChildren$21(java.util.Set arg0, com.mojang.datafixers.TypedOptic arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.TypedOptic.bounds, java.util.Set.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.mojang.datafixers.util.Pair lambda$findTypeInChildren$20(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Pair.mapSecond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.TypedOptic lambda$null$19(com.mojang.datafixers.util.Either arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.util.Either.left, java.util.Optional.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$findTypeInChildren$18(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.util.Pair.getSecond, com.mojang.datafixers.util.Either.left, java.util.Optional.isPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.mojang.datafixers.util.Pair lambda$findTypeInChildren$17(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3, java.util.Map$Entry arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.mojang.datafixers.types.Type.findType, com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$point$16(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$point$15(com.mojang.serialization.DynamicOps arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getValue, com.mojang.datafixers.types.Type.point, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$null$14(java.util.Map$Entry arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map$Entry.getKey, com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$findFieldTypeOpt$13(java.lang.String arg0, com.mojang.datafixers.types.Type arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.types.Type.findFieldTypeOpt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$getCodec$12(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Unsupported key: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$getCodec$11(com.mojang.datafixers.types.Type arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.DataResult.success
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$buildCodec$10(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.getCodec, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.Decoder lambda$null$9(java.lang.Object arg0, com.mojang.serialization.Codec arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Codec.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$null$8(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$buildCodec$7(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.util.Pair.getFirst, com.mojang.serialization.DataResult.success
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.Encoder lambda$encoder$6(com.mojang.serialization.Codec arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Encoder.comap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$5(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.datafixers.util.Pair.getSecond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$buildTemplate$4(java.util.Map$Entry arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.mojang.datafixers.types.Type.template, com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$updateMu$3(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.mojang.datafixers.types.Type.updateMu, com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$all$2(java.util.Optional arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Optional.isPresent, java.util.Optional.get, com.mojang.datafixers.util.Pair.getSecond, com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.util.Optional lambda$all$1(com.mojang.datafixers.TypeRewriteRule arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map$Entry.getValue, com.mojang.datafixers.TypeRewriteRule.rewrite, java.util.Optional.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$null$0(java.util.Map$Entry arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map$Entry.getKey, com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
