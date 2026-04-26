package com.viaversion.viaversion.libs.kyori.adventure.text.flattener;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/flattener/ComponentFlattenerImpl$BuilderImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ComponentFlattenerImpl$BuilderImpl implements com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder {

    // ========== ПОЛЯ ==========
    private final java.util.Map flatteners;
    private final java.util.Map complexFlatteners;
    private java.util.function.Function unknownHandler;

    // ========== МЕТОДЫ ==========

    ComponentFlattenerImpl$BuilderImpl() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.flatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.complexFlatteners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ComponentFlattenerImpl$BuilderImpl(java.util.Map arg0, java.util.Map arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.flatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.complexFlatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.unknownHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener build() {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.flatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.complexFlatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.unknownHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder mapper(java.lang.Class arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "type", "converter"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.validateNoneInHierarchy, java.util.Map.put, java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.flatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.complexFlatteners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder complexMapper(java.lang.Class arg0, java.util.function.BiConsumer arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "type", "converter"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.validateNoneInHierarchy, java.util.Map.put, java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.complexFlatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.flatteners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void validateNoneInHierarchy(java.lang.Class arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.testHierarchy
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.flatteners, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.complexFlatteners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void testHierarchy(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "Conflict detected between alre...", " and newly registered type ", "! Types in a component flatten..."
        // Вызовы методов: java.lang.Object.equals, java.lang.Class.isAssignableFrom, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder unknownMapper(java.util.function.Function arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.unknownHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
