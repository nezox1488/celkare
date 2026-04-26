package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/Component.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Component implements com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilderApplicable, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike, com.viaversion.viaversion.libs.kyori.examination.Examinable, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleGetter, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter {

    // ========== ПОЛЯ ==========
    public static final java.util.function.BiPredicate EQUALS;
    public static final java.util.function.BiPredicate EQUALS_IDENTITY;
    public static final java.util.function.Predicate IS_NOT_EMPTY;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent empty() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent newline() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent space() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.SPACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent join(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, com.viaversion.viaversion.libs.kyori.adventure.text.Component.join
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent join(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration.separator, com.viaversion.viaversion.libs.kyori.adventure.text.Component.join, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.append, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.Component join(com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, com.viaversion.viaversion.libs.kyori.adventure.text.Component.join
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.Component join(com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfiguration arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.JoinConfigurationImpl.join
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toComponent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.toComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Collector toComponent(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.stream.Collector.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$Builder blockNBT() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponentImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent blockNBT(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.blockNBT, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent blockNBT(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$Pos arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.blockNBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent blockNBT(java.lang.String arg0, boolean arg1, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$Pos arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.blockNBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent blockNBT(java.lang.String arg0, boolean arg1, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg2, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$Pos arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent$Builder entityNBT() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponentImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent entityNBT(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.entityNBT, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent entityNBT(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.entityNBT, com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent$Builder.nbtPath, com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent$Builder.selector, com.viaversion.viaversion.libs.kyori.adventure.text.EntityNBTComponent$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$Builder keybind() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponentImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "keybind"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike.asKeybind, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "style"
        // Вызовы методов: java.util.Collections.emptyList, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "style", "keybind"
        // Вызовы методов: java.util.Collections.emptyList, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike.asKeybind, com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 9
        // Строковые константы: "keybind"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike.asKeybind, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 10
        // Строковые константы: "keybind"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike.asKeybind, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent keybind(com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 10
        // Строковые константы: "keybind"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.KeybindComponent$KeybindLike.asKeybind, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.keybind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent$Builder score() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponentImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent score(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.score, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent score(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.score
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponent score(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.ScoreComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponent$Builder selector() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponentImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponent selector(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.selector, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponent selector(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponent selector(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.SelectorComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponent$Builder storageNBT() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponentImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponent storageNBT(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.storageNBT, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponent storageNBT(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.key.Key arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.storageNBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponent storageNBT(java.lang.String arg0, boolean arg1, com.viaversion.viaversion.libs.kyori.adventure.key.Key arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.storageNBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponent storageNBT(java.lang.String arg0, boolean arg1, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg2, com.viaversion.viaversion.libs.kyori.adventure.key.Key arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.StorageNBTComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder text() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent textOfChildren(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg0) {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, java.util.Arrays.asList, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.text, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.isEmpty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "style"
        // Вызовы методов: java.util.Collections.emptyList, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(boolean arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(boolean arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(boolean arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(boolean arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(char arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.newline, com.viaversion.viaversion.libs.kyori.adventure.text.Component.space, java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(char arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(char arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(char arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(char arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(double arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(double arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(double arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(double arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(float arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(float arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(float arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(float arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(int arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(int arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(int arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(int arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(long arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(long arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(long arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent text(long arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent$Builder translatable() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 9
        // Строковые константы: "style"
        // Вызовы методов: java.util.Collections.emptyList, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg2) {
        // Байткод инструкций: 9
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2) {
        // Байткод инструкций: 9
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg2) {
        // Байткод инструкций: 12
        // Строковые константы: "style", "args"
        // Вызовы методов: java.util.Collections.emptyList, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg2) {
        // Байткод инструкций: 9
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg2) {
        // Байткод инструкций: 9
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike[] arg3) {
        // Байткод инструкций: 10
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 9
        // Строковые константы: "args"
        // Вызовы методов: java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, java.util.List arg1) {
        // Байткод инструкций: 8
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1, java.util.List arg2) {
        // Байткод инструкций: 12
        // Строковые константы: "style", "args"
        // Вызовы методов: java.util.Collections.emptyList, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponentImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1, java.util.List arg2) {
        // Байткод инструкций: 9
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.List arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.List arg2) {
        // Байткод инструкций: 9
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2, java.util.List arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.TranslatableComponent translatable(com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg1, java.util.Set arg2, java.util.List arg3) {
        // Байткод инструкций: 10
        // Строковые константы: "translatable"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.translation.Translatable.translationKey, com.viaversion.viaversion.libs.kyori.adventure.text.Component.translatable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.List children();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component children(java.util.List arg0);

    public boolean contains(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.contains
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.Component.EQUALS_IDENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, java.util.function.BiPredicate arg1) {
        // Байткод инструкций: 93
        // Вызовы методов: java.util.function.BiPredicate.test, com.viaversion.viaversion.libs.kyori.adventure.text.Component.children, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void detectCycle(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Component cycle detected betwe...", " and "
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.contains, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component append(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component append(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "like", "component"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.children, com.viaversion.viaversion.libs.kyori.adventure.util.MonkeyBars.addOne
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component append(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.build, com.viaversion.viaversion.libs.kyori.adventure.text.Component.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component appendNewline() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.newline, com.viaversion.viaversion.libs.kyori.adventure.text.Component.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component appendSpace() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.space, com.viaversion.viaversion.libs.kyori.adventure.text.Component.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component applyFallbackStyle(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "style"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.merge
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy.IF_ABSENT_ON_TARGET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component applyFallbackStyle(com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleBuilderApplicable[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.Component.applyFallbackStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component style(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component style(java.util.function.Consumer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.edit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component style(java.util.function.Consumer arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.edit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component style(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.build, com.viaversion.viaversion.libs.kyori.adventure.text.Component.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component mergeStyle(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.all, com.viaversion.viaversion.libs.kyori.adventure.text.Component.mergeStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component mergeStyle(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.merges, com.viaversion.viaversion.libs.kyori.adventure.text.Component.mergeStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component mergeStyle(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, java.util.Set arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.key.Key font() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor color() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasDecoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleGetter.hasDecoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter.decorate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "state"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.Component.decoration, com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decoration
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.NOT_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map decorations() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component decorations(java.util.Map arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent clickEvent() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent hoverEvent() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.hoverEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.hoverEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String insertion() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component insertion(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasStyling() {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceText(java.util.function.Consumer arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "configurer"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig.builder, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild, com.viaversion.viaversion.libs.kyori.adventure.text.Component.replaceText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceText(com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "replacement", "Provided replacement was a cus..."
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfigImpl.createState, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementRenderer.render
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementRenderer.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component compact() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentCompaction.compact
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable iterable(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorType arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorFlag[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collections.emptySet, com.viaversion.viaversion.libs.kyori.adventure.util.MonkeyBars.enumSet, com.viaversion.viaversion.libs.kyori.adventure.text.Component.iterable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable iterable(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorType arg0, java.util.Set arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "type", "flags"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.util.ForwardingIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorType arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorFlag[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collections.emptySet, com.viaversion.viaversion.libs.kyori.adventure.util.MonkeyBars.enumSet, com.viaversion.viaversion.libs.kyori.adventure.text.Component.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorType arg0, java.util.Set arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "type", "flags"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorType arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorFlag[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Collections.emptySet, com.viaversion.viaversion.libs.kyori.adventure.util.MonkeyBars.enumSet, com.viaversion.viaversion.libs.kyori.adventure.text.Component.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorType arg0, java.util.Set arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.iterator, java.util.Spliterators.spliteratorUnknownSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceText(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.replaceText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceText(java.util.regex.Pattern arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.replaceText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceFirstText(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.replaceText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceFirstText(java.util.regex.Pattern arg0, java.util.function.Function arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.replaceText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceText(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.replaceText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceText(java.util.regex.Pattern arg0, java.util.function.Function arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.replaceText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceText(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1, com.viaversion.viaversion.libs.kyori.adventure.util.IntFunction2 arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.replaceText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component replaceText(java.util.regex.Pattern arg0, java.util.function.Function arg1, com.viaversion.viaversion.libs.kyori.adventure.util.IntFunction2 arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.replaceText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void componentBuilderApply(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component asComponent() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent asHoverEvent(java.util.function.UnaryOperator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.function.UnaryOperator.apply, com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent.showText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 18
        // Строковые константы: "style", "children"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.style, com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, com.viaversion.viaversion.libs.kyori.adventure.text.Component.children, java.util.stream.Stream.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter insertion(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.hoverEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorations(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.decorationIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.decorate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.colorIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$replaceText$13(java.util.regex.Pattern arg0, java.util.function.Function arg1, com.viaversion.viaversion.libs.kyori.adventure.util.IntFunction2 arg2, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.match, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.replacement, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.condition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$replaceText$12(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1, com.viaversion.viaversion.libs.kyori.adventure.util.IntFunction2 arg2, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.matchLiteral, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.replacement, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.condition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$replaceText$11(java.util.regex.Pattern arg0, int arg1, java.util.function.Function arg2, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.match, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.times, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.replacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$replaceText$10(java.lang.String arg0, int arg1, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg2, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.matchLiteral, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.times, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.replacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$replaceFirstText$9(java.util.regex.Pattern arg0, java.util.function.Function arg1, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.match, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.once, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.replacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$replaceFirstText$8(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.matchLiteral, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.once, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.replacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$replaceText$7(java.util.regex.Pattern arg0, java.util.function.Function arg1, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.match, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.replacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$replaceText$6(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg1, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.matchLiteral, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig$Builder.replacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Spliterator lambda$iterable$5(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorType arg0, java.util.Set arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.spliterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Iterator lambda$iterable$4(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentIteratorType arg0, java.util.Set arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder lambda$toComponent$3(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder arg1, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.children, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.append, java.util.List.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$toComponent$2(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder arg1, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.children, java.util.List.isEmpty, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$static$1(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$static$0(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, com.viaversion.viaversion.libs.kyori.adventure.text.Component arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
