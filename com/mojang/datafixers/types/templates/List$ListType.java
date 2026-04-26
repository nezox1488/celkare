package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/List$ListType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class List$ListType extends com.mojang.datafixers.types.Type {

    // ========== ПОЛЯ ==========
    protected final com.mojang.datafixers.types.Type element;

    // ========== МЕТОДЫ ==========

    public List$ListType(com.mojang.datafixers.types.Type arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.types.Type.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.RewriteResult all(com.mojang.datafixers.TypeRewriteRule arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.Type.rewriteOrNop, com.mojang.datafixers.types.templates.List$ListType.fix
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional one(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.rewrite, java.util.Optional.map
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type updateMu(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.types.Type.updateMu, com.mojang.datafixers.DSL.list
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate buildTemplate() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.Type.template, com.mojang.datafixers.DSL.list
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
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
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.types.Type.findType, com.mojang.datafixers.util.Either.mapLeft
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic capLeft(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.TypedOptic.sType, com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.TypedOptic.list, com.mojang.datafixers.TypedOptic.compose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.RewriteResult fix(com.mojang.datafixers.RewriteResult arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.newType, com.mojang.datafixers.TypedOptic.list, com.mojang.datafixers.types.templates.List$ListType.opticView
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Codec buildCodec() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.Type.codec, com.mojang.serialization.Codec.list
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "List[", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.mojang.datafixers.types.Type.equals
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.types.Type getElement() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.List$ListType.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
