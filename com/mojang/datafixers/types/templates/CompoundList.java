package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/CompoundList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CompoundList implements com.mojang.datafixers.types.templates.TypeTemplate {

    // ========== ПОЛЯ ==========
    private final com.mojang.datafixers.types.templates.TypeTemplate key;
    private final com.mojang.datafixers.types.templates.TypeTemplate element;

    // ========== МЕТОДЫ ==========

    public CompoundList(com.mojang.datafixers.types.templates.TypeTemplate arg0, com.mojang.datafixers.types.templates.TypeTemplate arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.key, com.mojang.datafixers.types.templates.CompoundList.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.size, java.lang.Math.max
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.key, com.mojang.datafixers.types.templates.CompoundList.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.types.families.TypeFamily apply(com.mojang.datafixers.types.families.TypeFamily arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.FamilyOptic applyO(com.mojang.datafixers.FamilyOptic arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.families.TypeFamily.familyOptic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.optics.Optic cap(com.mojang.datafixers.optics.Optic arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.optics.ListTraversal.<init>, com.mojang.datafixers.optics.Optics.proj2, com.mojang.datafixers.optics.ListTraversal.compose, com.mojang.datafixers.optics.Optic.composeUnchecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findFieldOrType(int arg0, java.lang.String arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.types.Type arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.findFieldOrType, com.mojang.datafixers.util.Either.mapLeft
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.IntFunction hmap(com.mojang.datafixers.types.families.TypeFamily arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult cap(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.RewriteResult arg1, com.mojang.datafixers.RewriteResult arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.types.templates.CompoundList$CompoundListType.mergeViews
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "CompoundList[", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$hmap$3(com.mojang.datafixers.types.families.TypeFamily arg0, java.util.function.IntFunction arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.hmap, java.util.function.IntFunction.apply, com.mojang.datafixers.types.templates.CompoundList.apply, com.mojang.datafixers.types.families.TypeFamily.apply, com.mojang.datafixers.types.templates.CompoundList.cap
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.key, com.mojang.datafixers.types.templates.CompoundList.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.types.templates.TypeTemplate lambda$findFieldOrType$2(com.mojang.datafixers.types.templates.TypeTemplate arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.types.templates.CompoundList.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.OpticParts lambda$applyO$1(com.mojang.datafixers.FamilyOptic arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, int arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.applyO, com.mojang.datafixers.FamilyOptic.apply, com.mojang.datafixers.OpticParts.bounds, com.google.common.collect.Sets.newHashSet, java.util.Set.add
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.element, com.mojang.datafixers.optics.profunctors.TraversalP$Mu.TYPE_TOKEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.types.Type lambda$apply$0(com.mojang.datafixers.types.families.TypeFamily arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.apply, com.mojang.datafixers.types.families.TypeFamily.apply, com.mojang.datafixers.DSL.compoundList
        // Доступ к полям: com.mojang.datafixers.types.templates.CompoundList.key, com.mojang.datafixers.types.templates.CompoundList.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
