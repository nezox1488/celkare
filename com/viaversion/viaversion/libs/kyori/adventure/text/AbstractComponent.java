package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/AbstractComponent.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractComponent implements com.viaversion.viaversion.libs.kyori.adventure.text.Component {

    // ========== ПОЛЯ ==========
    protected final java.util.List children;
    protected final com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style;

    // ========== МЕТОДЫ ==========

    protected AbstractComponent(java.util.List arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponents
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.IS_NOT_EMPTY, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.children, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.List children() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.children, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.List.hashCode, java.lang.Object.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.children, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract java.lang.String toString();

    private java.lang.String debuggerString() {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.examinableProperties, java.util.stream.Stream.filter, com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.simpleEscaping, com.viaversion.viaversion.libs.kyori.adventure.text.AbstractComponent.examinableName, com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$debuggerString$0(com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "children"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.name, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
