package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/Check.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Check implements com.mojang.datafixers.types.templates.TypeTemplate {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final int index;
    private final com.mojang.datafixers.types.templates.TypeTemplate element;

    // ========== МЕТОДЫ ==========

    public Check(java.lang.String arg0, int arg1, com.mojang.datafixers.types.templates.TypeTemplate arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.name, com.mojang.datafixers.types.templates.Check.index, com.mojang.datafixers.types.templates.Check.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.size, java.lang.Math.max
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.index, com.mojang.datafixers.types.templates.Check.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.types.families.TypeFamily apply(com.mojang.datafixers.types.families.TypeFamily arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.types.templates.Check$1.<init>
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

    public com.mojang.datafixers.util.Either findFieldOrType(int arg0, java.lang.String arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.types.Type arg3) {
        // Байткод инструкций: 19
        // Строковые константы: "Not a matching index"
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.findFieldOrType, com.mojang.datafixers.types.Type$FieldNotFoundException.<init>, com.mojang.datafixers.util.Either.right
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.index, com.mojang.datafixers.types.templates.Check.element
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

    private com.mojang.datafixers.RewriteResult cap(com.mojang.datafixers.types.families.TypeFamily arg0, int arg1, com.mojang.datafixers.RewriteResult arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.templates.Check.apply, com.mojang.datafixers.types.families.TypeFamily.apply, com.mojang.datafixers.types.templates.Check$CheckType.fix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.name, com.mojang.datafixers.types.templates.Check.index, com.mojang.datafixers.types.templates.Check.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.name, com.mojang.datafixers.types.templates.Check.index, com.mojang.datafixers.types.templates.Check.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "Tag[", ", ", ": " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.name, com.mojang.datafixers.types.templates.Check.index, com.mojang.datafixers.types.templates.Check.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$hmap$1(com.mojang.datafixers.types.families.TypeFamily arg0, java.util.function.IntFunction arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.hmap, java.util.function.IntFunction.apply, com.mojang.datafixers.types.templates.Check.cap
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.OpticParts lambda$applyO$0(com.mojang.datafixers.FamilyOptic arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.types.templates.TypeTemplate.applyO, com.mojang.datafixers.FamilyOptic.apply
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(com.mojang.datafixers.types.templates.Check arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.mojang.datafixers.types.templates.Check arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.mojang.datafixers.types.templates.TypeTemplate access$200(com.mojang.datafixers.types.templates.Check arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.Check.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
