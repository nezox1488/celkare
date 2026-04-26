package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/TranslatableComponentImpl$BuilderImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TranslatableComponentImpl$BuilderImpl extends com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder implements com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder {

    // ========== ПОЛЯ ==========
    private java.lang.String key;
    private java.util.List args;

    // ========== МЕТОДЫ ==========

    TranslatableComponentImpl$BuilderImpl() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.<init>, java.util.Collections.emptyList
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    TranslatableComponentImpl$BuilderImpl(com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponentBuilder.<init>, java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent.key, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent.args
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.args, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder key(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "arg"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.build, java.util.Collections.singletonList, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder[] arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "args"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.args, java.util.stream.Stream.of, java.util.stream.Stream.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "arg"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Collections.singletonList, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "args"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.args, java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder args(java.util.List arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "args"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponents
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent build() {
        // Байткод инструкций: 19
        // Строковые константы: "key must be set"
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.buildStyle, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl.create
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.key, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.children, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.BuildableComponent build() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
