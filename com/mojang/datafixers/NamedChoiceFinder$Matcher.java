package com.mojang.datafixers;

// Декомпилировано с демаппингом из: com/mojang/datafixers/NamedChoiceFinder$Matcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class NamedChoiceFinder$Matcher implements com.mojang.datafixers.types.Type$TypeMatcher {

    // ========== ПОЛЯ ==========
    private final com.mojang.datafixers.types.Type resultType;
    private final java.lang.String name;
    private final com.mojang.datafixers.types.Type type;

    // ========== МЕТОДЫ ==========

    public NamedChoiceFinder$Matcher(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.datafixers.NamedChoiceFinder$Matcher.resultType, com.mojang.datafixers.NamedChoiceFinder$Matcher.name, com.mojang.datafixers.NamedChoiceFinder$Matcher.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.util.Either match(com.mojang.datafixers.types.Type arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "Type error for choice type "%s...", "in tag"
        // Вызовы методов: com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types, java.util.Map.get, java.util.Objects.equals, java.lang.String.format, com.mojang.datafixers.types.Type$FieldNotFoundException.<init> и другие...
        // Доступ к полям: com.mojang.datafixers.NamedChoiceFinder$Matcher.name, com.mojang.datafixers.NamedChoiceFinder$Matcher.type, com.mojang.datafixers.NamedChoiceFinder$Matcher.resultType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.mojang.datafixers.NamedChoiceFinder$Matcher.resultType, com.mojang.datafixers.NamedChoiceFinder$Matcher.name, com.mojang.datafixers.NamedChoiceFinder$Matcher.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.mojang.datafixers.NamedChoiceFinder$Matcher.resultType, com.mojang.datafixers.NamedChoiceFinder$Matcher.name, com.mojang.datafixers.NamedChoiceFinder$Matcher.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
