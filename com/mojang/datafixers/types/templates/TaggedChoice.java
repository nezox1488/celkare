package com.mojang.datafixers.types.templates;

// Декомпилировано с демаппингом из: com/mojang/datafixers/types/templates/TaggedChoice.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class TaggedChoice implements com.mojang.datafixers.types.templates.TypeTemplate {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final com.mojang.datafixers.types.Type keyType;
    private final java.util.Map templates;
    private final java.util.Map types;
    private final int size;

    // ========== МЕТОДЫ ==========

    public TaggedChoice(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, java.util.Map arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Maps.newConcurrentMap, java.util.Map.values, java.util.Collection.stream, java.util.stream.Stream.mapToInt
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice.types, com.mojang.datafixers.types.templates.TaggedChoice.name, com.mojang.datafixers.types.templates.TaggedChoice.keyType, com.mojang.datafixers.types.templates.TaggedChoice.templates, com.mojang.datafixers.types.templates.TaggedChoice.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice.size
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
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.util.Either findFieldOrType(int arg0, java.lang.String arg1, com.mojang.datafixers.types.Type arg2, com.mojang.datafixers.types.Type arg3) {
        // Байткод инструкций: 6
        // Строковые константы: "Not implemented"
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

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice.name, com.mojang.datafixers.types.templates.TaggedChoice.keyType, com.mojang.datafixers.types.templates.TaggedChoice.templates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice.name, com.mojang.datafixers.types.templates.TaggedChoice.keyType, com.mojang.datafixers.types.templates.TaggedChoice.templates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "TaggedChoice[", ", ", ", " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.base.Joiner.on, com.google.common.base.Joiner.withKeyValueSeparator, com.google.common.base.Joiner$MapJoiner.join
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice.name, com.mojang.datafixers.types.templates.TaggedChoice.templates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.RewriteResult lambda$hmap$3(com.mojang.datafixers.types.families.TypeFamily arg0, java.util.function.IntFunction arg1, int arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: com.mojang.datafixers.types.templates.TaggedChoice.apply, com.mojang.datafixers.types.families.TypeFamily.apply, com.mojang.datafixers.RewriteResult.nop, java.util.Map.entrySet, java.util.Set.iterator
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice.templates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.types.Type lambda$apply$2(com.mojang.datafixers.types.families.TypeFamily arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.valueOf, com.mojang.datafixers.util.Pair.of, java.util.Map.computeIfAbsent
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice.types
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.types.Type lambda$null$1(com.mojang.datafixers.util.Pair arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.stream, java.util.stream.Stream.map, com.mojang.datafixers.util.Pair.toMap, java.util.stream.Stream.collect
        // Доступ к полям: com.mojang.datafixers.types.templates.TaggedChoice.name, com.mojang.datafixers.types.templates.TaggedChoice.keyType, com.mojang.datafixers.types.templates.TaggedChoice.templates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$null$0(com.mojang.datafixers.util.Pair arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, com.mojang.datafixers.util.Pair.getFirst, com.mojang.datafixers.types.templates.TypeTemplate.apply, com.mojang.datafixers.util.Pair.getSecond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
