package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/Named$NamedType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Named$NamedType extends com.mojang.datafixers.types.Type {

    // ========== ПОЛЯ ==========
    protected final java.lang.String name;
    protected final com.mojang.datafixers.types.Type element;

    // ========== МЕТОДЫ ==========

    public Named$NamedType(java.lang.String arg0, com.mojang.datafixers.types.Type arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name, com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.datafixers.RewriteResult fix(com.mojang.datafixers.types.templates.Named$NamedType arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.function, com.mojang.datafixers.functions.Functions.id, java.util.Objects.equals, com.mojang.datafixers.RewriteResult.nop
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.RewriteResult all(com.mojang.datafixers.TypeRewriteRule arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.rewriteOrNop, com.mojang.datafixers.types.templates.Named$NamedType.fix
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional one(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.rewrite, java.util.Optional.map
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type updateMu(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.updateMu, com.mojang.datafixers.DSL.named
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name, com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate buildTemplate() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.Type.template, com.mojang.datafixers.DSL.named
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name, com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findChoiceType(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.types.Type.findChoiceType
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findCheckedType(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.Type.findCheckedType
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.serialization.Codec buildCodec() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.templates.Named$NamedType$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "NamedType["", "", ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name, com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type element() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.Objects.equals, com.mojang.datafixers.types.Type.equals
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name, com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name, com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Optional findFieldTypeOpt(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.Type.findFieldTypeOpt
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional point(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.point, java.util.Optional.map
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findTypeInChildren(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.Type.findType, com.mojang.datafixers.util.Either.mapLeft
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static com.mojang.datafixers.TypedOptic wrapOptic(java.lang.String arg0, com.mojang.datafixers.TypedOptic arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.collect.ImmutableSet.builder, com.mojang.datafixers.TypedOptic.bounds, com.google.common.collect.ImmutableSet$Builder.addAll, com.google.common.collect.ImmutableSet$Builder.add, com.google.common.collect.ImmutableSet$Builder.build
        // Доступ к полям: com.mojang.datafixers.optics.profunctors.Cartesian$Mu.TYPE_TOKEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic lambda$findTypeInChildren$2(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.templates.Named$NamedType.wrapOptic
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Pair lambda$point$1(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.util.Pair.of
        // Доступ к полям: com.mojang.datafixers.types.templates.Named$NamedType.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$one$0(com.mojang.datafixers.RewriteResult arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.types.templates.Named$NamedType.fix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
