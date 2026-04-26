package org.apache.logging.log4j.core.config.plugins;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/PluginAttribute.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PluginAttribute implements java.lang.annotation.Annotation {

    // ========== МЕТОДЫ ==========

    public abstract boolean defaultBoolean();

    public abstract byte defaultByte();

    public abstract char defaultChar();

    public abstract java.lang.Class defaultClass();

    public abstract double defaultDouble();

    public abstract float defaultFloat();

    public abstract int defaultInt();

    public abstract long defaultLong();

    public abstract short defaultShort();

    public abstract java.lang.String defaultString();

    public abstract java.lang.String value();

    public abstract boolean sensitive();

}
