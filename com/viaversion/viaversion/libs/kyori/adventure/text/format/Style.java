package com.viaversion.viaversion.libs.kyori.adventure.text.format;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/format/Style.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Style implements com.viaversion.viaversion.libs.kyori.adventure.util.Buildable, com.viaversion.viaversion.libs.kyori.examination.Examinable, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleGetter, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.kyori.adventure.key.Key DEFAULT_FONT;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.Style empty() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder style() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.builder.AbstractBuilder.configureAndBuild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.decoration, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.color, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.decorate, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0, java.util.Set arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.color, java.util.Set.isEmpty, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style(com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleBuilderApplicable[] arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.empty, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleBuilderApplicable.styleApply, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.Style style(java.lang.Iterable arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleBuilderApplicable.styleApply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style edit(java.util.function.Consumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.edit
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy.ALWAYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style edit(java.util.function.Consumer arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.key.Key font();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor color();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0);

    public boolean hasDecoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleGetter.hasDecoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter.decorate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1);

    public java.util.Map decorations() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleGetter.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style decorations(java.util.Map arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent clickEvent();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEvent hoverEvent();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0);

    public abstract java.lang.String insertion();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style insertion(java.lang.String arg0);

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style merge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.all, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style merge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.all, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style merge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collections.singleton, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style merge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collections.singleton, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style merge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.merges, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style merge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge.merges, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.Style merge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0, java.util.Set arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.merge
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy.ALWAYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style merge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy arg1, java.util.Set arg2);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style unmerge(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0);

    public abstract boolean isEmpty();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder toBuilder();

    public com.viaversion.viaversion.libs.kyori.adventure.util.Buildable$Builder toBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.toBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter insertion(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.insertion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter hoverEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.HoverEventSource arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.hoverEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter clickEvent(com.viaversion.viaversion.libs.kyori.adventure.text.event.ClickEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.clickEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorations(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decorations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorationIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decorationIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decoration(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decoration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter decorate(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.decorate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter colorIfAbsent(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.colorIfAbsent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter color(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleSetter font(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$edit$0(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy arg0, java.util.function.Consumer arg1, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.merge, java.util.function.Consumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy.ALWAYS, com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Merge$Strategy.IF_ABSENT_ON_TARGET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
