package org.apache.logging.log4j.core.config.plugins.visitors;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/visitors/PluginVisitor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PluginVisitor {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setAnnotation(java.lang.annotation.Annotation arg0);

    public abstract org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setAliases(java.lang.String[] arg0);

    public abstract org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setConversionType(java.lang.Class arg0);

    public abstract org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setStrSubstitutor(org.apache.logging.log4j.core.lookup.StrSubstitutor arg0);

    public abstract org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setMember(java.lang.reflect.Member arg0);

    public abstract java.lang.Object visit(org.apache.logging.log4j.core.config.Configuration arg0, org.apache.logging.log4j.core.config.Node arg1, org.apache.logging.log4j.core.LogEvent arg2, java.lang.StringBuilder arg3);

}
