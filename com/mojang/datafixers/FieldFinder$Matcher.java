package com.mojang.datafixers;

// Декомпилировано с демаппингом из: com/mojang/datafixers/FieldFinder$Matcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class FieldFinder$Matcher implements com.mojang.datafixers.types.Type$TypeMatcher {

    // ========== ПОЛЯ ==========
    private final com.mojang.datafixers.types.Type resultType;
    private final java.lang.String name;
    private final com.mojang.datafixers.types.Type type;

    // ========== МЕТОДЫ ==========

    public FieldFinder$Matcher(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.datafixers.FieldFinder$Matcher.resultType, com.mojang.datafixers.FieldFinder$Matcher.name, com.mojang.datafixers.FieldFinder$Matcher.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.util.Either match(com.mojang.datafixers.types.Type arg0) {
        // Байткод инструкций: 171
        // Строковые константы: "Not found: "%s" (in type: %s)", "Type error for field "%s": exp...", "Type error for field "%s": exp..." и еще 1
        // Вызовы методов: com.mojang.datafixers.types.Type.equals, com.mojang.datafixers.optics.Optics.id, com.mojang.datafixers.TypedOptic.<init>, com.mojang.datafixers.util.Either.left, com.mojang.datafixers.types.templates.Tag$TagType.name и другие...
        // Доступ к полям: com.mojang.datafixers.FieldFinder$Matcher.name, com.mojang.datafixers.FieldFinder$Matcher.type, com.mojang.datafixers.optics.profunctors.Profunctor$Mu.TYPE_TOKEN, com.mojang.datafixers.FieldFinder$Matcher.resultType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypedOptic capChoice(com.mojang.datafixers.types.Type arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.datafixers.optics.Proj1.<init>, com.mojang.datafixers.TypedOptic.<init>
        // Доступ к полям: com.mojang.datafixers.optics.profunctors.Cartesian$Mu.TYPE_TOKEN, com.mojang.datafixers.FieldFinder$Matcher.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.datafixers.FieldFinder$Matcher.resultType, com.mojang.datafixers.FieldFinder$Matcher.name, com.mojang.datafixers.FieldFinder$Matcher.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.FieldFinder$Matcher.resultType, com.mojang.datafixers.FieldFinder$Matcher.name, com.mojang.datafixers.FieldFinder$Matcher.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
