package com.viaversion.viaversion.libs.kyori.adventure.text.format;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/format/StyleImpl$BuilderImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class StyleImpl$BuilderImpl implements com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder {

    // ========== ПОЛЯ ==========
    com.viaversion.viaversion.libs.kyori.adventure.key.Key font;
    com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor color;
    final java.util.Map decorations;
    com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent clickEvent;
    com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent hoverEvent;
    java.lang.String insertion;

    // ========== МЕТОДЫ ==========

    StyleImpl$BuilderImpl() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.DecorationMap.EMPTY, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    StyleImpl$BuilderImpl(com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl.color, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.color, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl.decorations, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.decorations, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "state", "decoration"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "state", "unknown decoration '%s'"
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, java.util.Map.put, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.decorations, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.NOT_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource.unbox
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.hoverEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder insertion(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder merge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy arg1, java.util.Set arg2) {
        // Байткод инструкций: 184
        // Строковые константы: "style", "strategy", "merges"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl.nothingToMerge, java.util.Set.contains, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.color, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.color и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.COLOR, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy.ALWAYS, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy.IF_ABSENT_ON_TARGET, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.color, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.DECORATIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl build() {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.isEmpty, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl.EMPTY, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.font, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.color, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.decorations, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isEmpty() {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Map.values, java.util.Collection.stream, java.util.stream.Stream.allMatch
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.color, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.decorations, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.clickEvent, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.hoverEvent, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style build() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter insertion(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.hoverEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.decorationIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.colorIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$isEmpty$0(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.NOT_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
