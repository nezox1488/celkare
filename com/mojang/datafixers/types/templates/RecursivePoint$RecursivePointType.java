package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/RecursivePoint$RecursivePointType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class RecursivePoint$RecursivePointType extends com.mojang.datafixers.types.Type {

    // ========== ПОЛЯ ==========
    private final com.mojang.datafixers.types.families.RecursiveTypeFamily family;
    private final int index;
    private final java.util.function.Supplier delegate;
    private volatile com.mojang.datafixers.types.Type type;

    // ========== МЕТОДЫ ==========

    public RecursivePoint$RecursivePointType(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0, int arg1, java.util.function.Supplier arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.types.Type.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.family, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.types.families.RecursiveTypeFamily family() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.family
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int index() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.types.Type unfold() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.function.Supplier.get
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.type, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.serialization.Codec buildCodec() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.RewriteResult all(com.mojang.datafixers.TypeRewriteRule arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.types.Type.all
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional one(com.mojang.datafixers.TypeRewriteRule arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.types.Type.one
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional everywhere(com.mojang.datafixers.TypeRewriteRule arg0, com.mojang.datafixers.functions.PointFreeRule arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: com.mojang.datafixers.types.families.RecursiveTypeFamily.everywhere, java.util.Optional.map, com.mojang.datafixers.RewriteResult.nop, java.util.Optional.of
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.family, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type updateMu(com.mojang.datafixers.types.families.RecursiveTypeFamily arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.families.RecursiveTypeFamily.apply
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate buildTemplate() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.DSL.id
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findChoiceType(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.types.Type.findChoiceType
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findCheckedType(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.types.Type.findCheckedType
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional findFieldTypeOpt(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.types.Type.findFieldTypeOpt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional point(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.types.Type.point
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findTypeInChildren(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type$TypeMatcher arg2, boolean arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.types.families.RecursiveTypeFamily.findType, com.mojang.datafixers.util.Either.mapLeft
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.family, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic wrapOptic(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.TypedOptic.bounds, com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.TypedOptic.aType, com.mojang.datafixers.TypedOptic.bType, com.mojang.datafixers.TypedOptic.optic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Строковые константы: "MuType[", "_", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.datafixers.types.families.RecursiveTypeFamily.name, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.family, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.family, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.family, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.View method3() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.functions.Functions.in, com.mojang.datafixers.View.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.View out() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.functions.Functions.out, com.mojang.datafixers.View.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic lambda$findTypeInChildren$1(com.mojang.datafixers.TypedOptic arg0) {
        // Байткод инструкций: 13
        // Строковые константы: ":/"
        // Вызовы методов: com.mojang.datafixers.TypedOptic.sType, java.util.Objects.equals, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.RewriteResult lambda$everywhere$0(com.mojang.datafixers.RewriteResult arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
