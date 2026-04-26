package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/TextComponentImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TextComponentImpl extends com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent implements com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent {

    // ========== ПОЛЯ ==========
    private static final boolean WARN_WHEN_LEGACY_FORMATTING_DETECTED;
    static final char SECTION_CHAR = 167;
    static final com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent EMPTY;
    static final com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent NEWLINE;
    static final com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent SPACE;
    private final java.lang.String content;

    // ========== МЕТОДЫ ==========

    static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent create(java.util.List arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1, java.lang.String arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "style", "content"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponents, java.util.List.isEmpty, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.isEmpty, java.lang.String.isEmpty, com.viaversion.viaversion.libs.kyori.adventure.text.Component.empty
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.IS_NOT_EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent createDirect(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collections.emptyList, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TextComponentImpl(java.util.List arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1, java.lang.String arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.warnWhenLegacyFormattingDetected, com.viaversion.viaversion.libs.kyori.adventure.util.Nag.print
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.content, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.WARN_WHEN_LEGACY_FORMATTING_DETECTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final com.viaversion.viaversion.libs.kyori.adventure.text.LegacyFormattingDetected warnWhenLegacyFormattingDetected() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.indexOf, com.viaversion.viaversion.libs.kyori.adventure.text.LegacyFormattingDetected.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String content() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent content(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Objects.equals, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.create
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.content, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.children, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent children(java.util.List arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.create
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.style, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent style(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.create
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.children, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.equals, java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.hashCode, java.lang.String.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.internal.Internals.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder toBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component style(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component children(java.util.List arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.ComponentBuilder toBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.toBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.util.Buildable$Builder toBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponentImpl.toBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
