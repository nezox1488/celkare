package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/CompoundList$CompoundListType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CompoundList$CompoundListType extends com.mojang.datafixers.types.Type {

    // ========== ПОЛЯ ==========
    protected final com.mojang.datafixers.types.Type key;
    protected final com.mojang.datafixers.types.Type element;

    // ========== МЕТОДЫ ==========

    public CompoundList$CompoundListType(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.RewriteResult all(com.mojang.datafixers.TypeRewriteRule arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.Type.rewriteOrNop, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.mergeViews
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.RewriteResult mergeViews(com.mojang.datafixers.RewriteResult arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.fixKeys, com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.newType, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.fixValues, com.mojang.datafixers.RewriteResult.compose
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional one(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.rewrite, java.util.Optional.map, com.mojang.datafixers.DataFixUtils.or
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.RewriteResult fixKeys(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.RewriteResult arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.newType, com.mojang.datafixers.TypedOptic.compoundListKeys, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.opticView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.RewriteResult fixValues(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.RewriteResult arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.newType, com.mojang.datafixers.TypedOptic.compoundListElements, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.opticView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type updateMu(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.types.Type.updateMu, com.mojang.datafixers.DSL.compoundList
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate buildTemplate() {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.types.Type.template, com.mojang.datafixers.types.templates.CompoundList.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional point(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableList.of, java.util.Optional.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findTypeInChildren(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: com.mojang.datafixers.types.Type.findType, com.mojang.datafixers.util.Either.map
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Either capLeft(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.TypedOptic.sType, com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.TypedOptic.compoundListKeys, com.mojang.datafixers.TypedOptic.compose, com.mojang.datafixers.util.Either.left
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic capRight(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.TypedOptic.sType, com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.TypedOptic.compoundListElements, com.mojang.datafixers.TypedOptic.compose
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.serialization.Codec buildCodec() {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.Codec.compoundList
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "CompoundList[", " -> ", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.mojang.datafixers.types.Type.equals
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.types.Type getKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type getElement() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Either lambda$findTypeInChildren$3(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3, com.mojang.datafixers.types.Type$FieldNotFoundException arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.types.Type.findType, com.mojang.datafixers.util.Either.mapLeft
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional lambda$one$2(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.rewrite, java.util.Optional.map
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$null$1(com.mojang.datafixers.RewriteResult arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.fixValues
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$one$0(com.mojang.datafixers.RewriteResult arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.fixKeys
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.key, com.mojang.datafixers.types.templates.CompoundList$CompoundListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
