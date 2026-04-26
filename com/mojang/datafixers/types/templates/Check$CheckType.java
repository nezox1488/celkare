package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/Check$CheckType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Check$CheckType extends com.mojang.datafixers.types.Type {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final int index;
    private final int expectedIndex;
    private final com.mojang.datafixers.types.Type delegate;

    // ========== МЕТОДЫ ==========

    public Check$CheckType(java.lang.String arg0, int arg1, int arg2, com.mojang.datafixers.types.Type arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.types.Type.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.name, com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.mojang.serialization.Codec buildCodec() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.Codec.of
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult read(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Index mismatch: ", " != "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.mojang.serialization.DataResult.error, com.mojang.datafixers.types.Type.codec
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.RewriteResult fix(com.mojang.datafixers.types.templates.Check$CheckType arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.function, com.mojang.datafixers.functions.Functions.id, java.util.Objects.equals, com.mojang.datafixers.RewriteResult.nop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.RewriteResult all(com.mojang.datafixers.TypeRewriteRule arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.mojang.datafixers.RewriteResult.nop, com.mojang.datafixers.types.Type.rewriteOrNop, com.mojang.datafixers.types.templates.Check$CheckType.fix
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional everywhere(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.functions.PointFreeRule arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Optional.empty, com.mojang.datafixers.types.Type.everywhere
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional one(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.rewrite, java.util.Optional.map
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type updateMu(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.datafixers.types.Type.updateMu, com.mojang.datafixers.types.templates.Check$CheckType.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.name, com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate buildTemplate() {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.template, com.mojang.datafixers.DSL.check
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.name, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findChoiceType(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.types.Type.findChoiceType, java.util.Optional.empty
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findCheckedType(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Optional.of, java.util.Optional.empty
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findFieldTypeOpt(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.types.Type.findFieldTypeOpt, java.util.Optional.empty
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional point(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.types.Type.point, java.util.Optional.empty
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findTypeInChildren(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3) {
        // Байткод инструкций: 23
        // Строковые константы: "Incorrect index in CheckType"
        // Вызовы методов: com.mojang.datafixers.types.Type$FieldNotFoundException.<init>, com.mojang.datafixers.util.Either.right, com.mojang.datafixers.types.Type.findType, com.mojang.datafixers.util.Either.mapLeft
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static com.mojang.datafixers.TypedOptic wrapOptic(com.mojang.datafixers.types.templates.Check$CheckType arg0, com.mojang.datafixers.TypedOptic arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.mojang.datafixers.TypedOptic.bounds, com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.types.templates.Check$CheckType.<init>, com.mojang.datafixers.TypedOptic.aType, com.mojang.datafixers.TypedOptic.bType
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.name, com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "TypeTag[", "~", "][" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.name, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: com.mojang.datafixers.types.Type.equals
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.Check$CheckType.index, com.mojang.datafixers.types.templates.Check$CheckType.expectedIndex, com.mojang.datafixers.types.templates.Check$CheckType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.mojang.datafixers.TypedOptic lambda$findTypeInChildren$1(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.types.templates.Check$CheckType.wrapOptic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$one$0(com.mojang.datafixers.RewriteResult arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.types.templates.Check$CheckType.fix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
