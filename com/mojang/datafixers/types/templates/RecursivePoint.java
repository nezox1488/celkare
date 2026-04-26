package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/RecursivePoint.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class RecursivePoint implements com.mojang.datafixers.types.templates.TypeTemplate {

    // ========== ПОЛЯ ==========
    private final int index;

    // ========== МЕТОДЫ ==========

    public RecursivePoint(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 5
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.types.families.TypeFamily apply(com.mojang.datafixers.types.families.TypeFamily arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.types.families.TypeFamily.apply, com.mojang.datafixers.types.templates.RecursivePoint$1.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.FamilyOptic applyO(com.mojang.datafixers.FamilyOptic arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.types.families.TypeFamily.familyOptic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findFieldOrType(int arg0, java.lang.String arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.types.Type arg3) {
        // Байткод инструкций: 6
        // Строковые константы: "Recursion point"
        // Вызовы методов: com.mojang.datafixers.types.Type$FieldNotFoundException.<init>, com.mojang.datafixers.util.Either.right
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

    public com.mojang.datafixers.RewriteResult cap(com.mojang.datafixers.types.families.TypeFamily arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "Type error: Recursive point te...", "Type error: hmap function inpu..."
        // Вызовы методов: com.mojang.datafixers.types.families.TypeFamily.apply, java.lang.IllegalArgumentException.<init>, com.mojang.datafixers.RewriteResult.view, com.mojang.datafixers.View.type, com.mojang.datafixers.types.templates.RecursivePoint$RecursivePointType.unfold и другие...
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Id[", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int index() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.mojang.datafixers.RewriteResult lambda$hmap$1(java.util.function.IntFunction arg0, com.mojang.datafixers.types.families.TypeFamily arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.function.IntFunction.apply, com.mojang.datafixers.types.templates.RecursivePoint.cap
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.OpticParts lambda$applyO$0(com.mojang.datafixers.FamilyOptic arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.FamilyOptic.apply
        // Доступ к полям: com.mojang.datafixers.types.templates.RecursivePoint.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
