package com.mojang.datafixers.types.families;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/families/RecursiveTypeFamily.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class RecursiveTypeFamily implements com.mojang.datafixers.types.families.TypeFamily {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final com.mojang.datafixers.types.templates.TypeTemplate template;
    private final int size;
    private final it.unimi.dsi.fastutil.ints.Int2ObjectMap types;
    private final int hashCode;

    // ========== МЕТОДЫ ==========

    public RecursiveTypeFamily(java.lang.String arg0, com.mojang.datafixers.types.templates.TypeTemplate arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap.<init>, it.unimi.dsi.fastutil.ints.Int2ObjectMaps.synchronize, com.mojang.datafixers.types.templates.TypeTemplate.size, java.util.Objects.hashCode
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.types, com.mojang.datafixers.types.families.RecursiveTypeFamily.name, com.mojang.datafixers.types.families.RecursiveTypeFamily.template, com.mojang.datafixers.types.families.RecursiveTypeFamily.size, com.mojang.datafixers.types.families.RecursiveTypeFamily.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.datafixers.View viewUnchecked(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.functions.PointFree arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.View.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType buildMuType(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.families.RecursiveTypeFamily arg1) {
        // Байткод инструкций: 68
        // Строковые константы: "ruled ", "Couldn't determine the new typ..."
        // Вызовы методов: com.mojang.datafixers.types.Type.template, java.util.Objects.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.template, com.mojang.datafixers.types.families.RecursiveTypeFamily.name, com.mojang.datafixers.types.families.RecursiveTypeFamily.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String name() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate template() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.template
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.function.IntFunction fold(com.mojang.datafixers.types.families.Algebra arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType apply(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, java.lang.Integer.valueOf, it.unimi.dsi.fastutil.ints.Int2ObjectMap.computeIfAbsent
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findType(int arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.types.Type$TypeMatcher arg3, boolean arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: com.mojang.datafixers.types.families.RecursiveTypeFamily.apply, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.types.Type.findType, com.mojang.datafixers.util.Either.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic mkOptic(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.types.Type arg3, com.mojang.datafixers.OpticParts arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.datafixers.OpticParts.bounds, com.mojang.datafixers.OpticParts.optic, com.mojang.datafixers.TypedOptic.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Either mkSimpleOptic(com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType arg0, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.types.Type arg3, com.mojang.datafixers.types.Type$TypeMatcher arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.types.Type.findType, com.mojang.datafixers.util.Either.mapLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional everywhere(int arg0, com.mojang.datafixers.TypeRewriteRule arg1, com.mojang.datafixers.functions.PointFreeRule arg2) {
        // Байткод инструкций: 128
        // Строковые константы: "everywhere"
        // Вызовы методов: com.mojang.datafixers.types.families.RecursiveTypeFamily.apply, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold, com.mojang.datafixers.types.Type.everywhere, com.mojang.datafixers.RewriteResult.nop, com.mojang.datafixers.DataFixUtils.orElse и другие...
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean cap2(java.util.List arg0, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType arg1, com.mojang.datafixers.TypeRewriteRule arg2, com.mojang.datafixers.functions.PointFreeRule arg3, boolean arg4, com.mojang.datafixers.RewriteResult arg5, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType arg6) {
        // Байткод инструкций: 49
        // Вызовы методов: com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.in, java.util.BitSet.<init>, com.mojang.datafixers.RewriteResult.create, com.mojang.datafixers.RewriteResult.compose, com.mojang.datafixers.RewriteResult.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "Mu[", ", ", ", " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.name, com.mojang.datafixers.types.families.RecursiveTypeFamily.size, com.mojang.datafixers.types.families.RecursiveTypeFamily.template
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.template
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.types.Type apply(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.types.families.RecursiveTypeFamily.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic lambda$mkSimpleOptic$5(com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType arg0, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType arg1, com.mojang.datafixers.TypedOptic arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.datafixers.TypedOptic.aType, com.mojang.datafixers.TypedOptic.bType, com.mojang.datafixers.TypedOptic.bounds, com.mojang.datafixers.TypedOptic.optic, com.mojang.datafixers.OpticParts.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.util.Either lambda$findType$4(int arg0, boolean arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.types.Type arg3, com.mojang.datafixers.types.Type$TypeMatcher arg4, com.mojang.datafixers.TypedOptic arg5) {
        // Байткод инструкций: 60
        // Вызовы методов: com.mojang.datafixers.TypedOptic.tType, com.mojang.datafixers.types.Type.template, com.google.common.collect.Lists.newArrayList, com.mojang.datafixers.types.families.RecursiveTypeFamily.<init>, com.mojang.datafixers.types.families.RecursiveTypeFamily.apply и другие...
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.name, com.mojang.datafixers.types.families.RecursiveTypeFamily.template
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.OpticParts lambda$null$3(java.util.List arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.List.get, com.mojang.datafixers.FamilyOptic.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType lambda$apply$2(java.lang.Integer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.intValue, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.types.Type lambda$null$1(java.lang.Integer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.apply, java.lang.Integer.intValue, com.mojang.datafixers.types.families.TypeFamily.apply
        // Доступ к полям: com.mojang.datafixers.types.families.RecursiveTypeFamily.template
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$fold$0(com.mojang.datafixers.types.families.Algebra arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.mojang.datafixers.types.families.Algebra.apply, com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.type, com.mojang.datafixers.View.newType, com.mojang.datafixers.types.families.RecursiveTypeFamily.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
