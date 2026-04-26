package org.apache.logging.log4j.core.config.builder.api;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/builder/api/ComponentBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ComponentBuilder implements org.apache.logging.log4j.core.util.Builder {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, java.lang.String arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, org.apache.logging.log4j.Level arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, java.lang.Enum arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, int arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, boolean arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addAttribute(java.lang.String arg0, java.lang.Object arg1);

    public abstract org.apache.logging.log4j.core.config.builder.api.ComponentBuilder addComponent(org.apache.logging.log4j.core.config.builder.api.ComponentBuilder arg0);

    public abstract java.lang.String getName();

    public abstract org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder getBuilder();

}
