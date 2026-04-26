package org.apache.logging.log4j.core.config.composite;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/composite/MergeStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface MergeStrategy {

    // ========== МЕТОДЫ ==========

    public abstract void mergeRootProperties(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.config.AbstractConfiguration arg1);

    public abstract void mergConfigurations(org.apache.logging.log4j.core.config.Node arg0, org.apache.logging.log4j.core.config.Node arg1, org.apache.logging.log4j.core.config.plugins.util.PluginManager arg2);

}
