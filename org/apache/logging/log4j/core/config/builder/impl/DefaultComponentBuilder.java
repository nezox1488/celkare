package org.apache.logging.log4j.core.config.builder.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/builder/impl/DefaultComponentBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class DefaultComponentBuilder implements org.apache.logging.log4j.core.config.builder.api.ComponentBuilder {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder builder;
    private final java.lang.String type;
    private final java.util.Map attributes;
    private final java.util.List components;
    private final java.lang.String name;
    private final java.lang.String value;

    // ========== МЕТОДЫ ==========

    public DefaultComponentBuilder(org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultComponentBuilder(org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultComponentBuilder(org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedHashMap.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.attributes, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.components, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.type, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.builder, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, java.lang.Enum arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Enum.name, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, org.apache.logging.log4j.Level arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.Level.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.toString, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addComponent(org.apache.logging.log4j.core.config.builder.api.ComponentBuilder arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.ComponentBuilder.build, java.util.List.add
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.Component build() {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.api.Component.<init>, org.apache.logging.log4j.core.config.builder.api.Component.getAttributes, java.util.Map.putAll, org.apache.logging.log4j.core.config.builder.api.Component.getComponents, java.util.List.addAll
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.type, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.name, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.value, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.attributes, org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder getBuilder() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.config.builder.api.ComponentBuilder put(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.config.builder.impl.DefaultComponentBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
