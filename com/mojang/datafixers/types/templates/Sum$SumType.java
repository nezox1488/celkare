package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/Sum$SumType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Sum$SumType extends com.mojang.datafixers.types.Type {

    // ========== ПОЛЯ ==========
    protected final com.mojang.datafixers.types.Type first;
    protected final com.mojang.datafixers.types.Type second;
    private int hashCode;

    // ========== МЕТОДЫ ==========

    public Sum$SumType(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.RewriteResult all(com.mojang.datafixers.TypeRewriteRule arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.Type.rewriteOrNop, com.mojang.datafixers.types.templates.Sum$SumType.mergeViews
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.RewriteResult mergeViews(com.mojang.datafixers.RewriteResult arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.mojang.datafixers.types.templates.Sum$SumType.fixLeft, com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.newType, com.mojang.datafixers.types.templates.Sum$SumType.fixRight, com.mojang.datafixers.RewriteResult.compose
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional one(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.rewrite, java.util.Optional.map, com.mojang.datafixers.DataFixUtils.or
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.RewriteResult fixLeft(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.RewriteResult arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.newType, com.mojang.datafixers.TypedOptic.inj1, com.mojang.datafixers.types.templates.Sum$SumType.opticView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.RewriteResult fixRight(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.RewriteResult arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.newType, com.mojang.datafixers.TypedOptic.inj2, com.mojang.datafixers.types.templates.Sum$SumType.opticView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type updateMu(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.types.Type.updateMu, com.mojang.datafixers.DSL.or
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate buildTemplate() {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.template, com.mojang.datafixers.DSL.or
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findChoiceType(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.Type.findChoiceType, com.mojang.datafixers.DataFixUtils.or
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findCheckedType(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.findCheckedType, com.mojang.datafixers.DataFixUtils.or
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.serialization.Codec buildCodec() {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.Codec.either
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "(", " | ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.mojang.datafixers.types.Type.equals
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.hashCode, com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Optional findFieldTypeOpt(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.findFieldTypeOpt, com.mojang.datafixers.DataFixUtils.or
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional point(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.Type.point, java.util.Optional.map, com.mojang.datafixers.DataFixUtils.or
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.TypedOptic mergeOptics(com.mojang.datafixers.TypedOptic arg0, com.mojang.datafixers.TypedOptic arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.mojang.datafixers.TypedOptic.sType, com.mojang.datafixers.DSL.or, com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.TypedOptic.aType, com.mojang.datafixers.TypedOptic.bType
        // Доступ к полям: com.mojang.datafixers.optics.profunctors.TraversalP$Mu.TYPE_TOKEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findTypeInChildren(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3) {
        // Байткод инструкций: 51
        // Вызовы методов: com.mojang.datafixers.types.Type.findType, com.mojang.datafixers.util.Either.left, java.util.Optional.isPresent, java.util.Optional.get, com.mojang.datafixers.types.templates.Sum$SumType.mergeOptics и другие...
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic capLeft(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.TypedOptic.sType, com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.TypedOptic.inj1, com.mojang.datafixers.TypedOptic.compose
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic capRight(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.TypedOptic.sType, com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.TypedOptic.inj2, com.mojang.datafixers.TypedOptic.compose
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional lambda$point$6(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.Type.point, java.util.Optional.map
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional lambda$findFieldTypeOpt$5(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.Type.findFieldTypeOpt
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional lambda$findCheckedType$4(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.Type.findCheckedType
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional lambda$findChoiceType$3(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.types.Type.findChoiceType
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional lambda$one$2(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.rewrite, java.util.Optional.map
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$null$1(com.mojang.datafixers.RewriteResult arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.templates.Sum$SumType.fixRight
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$one$0(com.mojang.datafixers.RewriteResult arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.templates.Sum$SumType.fixLeft
        // Доступ к полям: com.mojang.datafixers.types.templates.Sum$SumType.first, com.mojang.datafixers.types.templates.Sum$SumType.second
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
