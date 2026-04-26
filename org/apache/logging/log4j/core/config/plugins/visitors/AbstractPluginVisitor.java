package org.apache.logging.log4j.core.config.plugins.visitors;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/visitors/AbstractPluginVisitor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractPluginVisitor implements org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    protected final java.lang.Class clazz;
    protected java.lang.annotation.Annotation annotation;
    protected java.lang.String[] aliases;
    protected java.lang.Class conversionType;
    protected org.apache.logging.log4j.core.lookup.StrSubstitutor substitutor;
    protected java.lang.reflect.Member member;

    // ========== МЕТОДЫ ==========

    protected AbstractPluginVisitor(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.visitors.AbstractPluginVisitor.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setAnnotation(java.lang.annotation.Annotation arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "No annotation was provided"
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.Class.isInstance
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.visitors.AbstractPluginVisitor.clazz, org.apache.logging.log4j.core.config.plugins.visitors.AbstractPluginVisitor.annotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setAliases(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.visitors.AbstractPluginVisitor.aliases
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setConversionType(java.lang.Class arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "No conversion type class was p..."
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.visitors.AbstractPluginVisitor.conversionType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setStrSubstitutor(org.apache.logging.log4j.core.lookup.StrSubstitutor arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "No StrSubstitutor was provided"
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.visitors.AbstractPluginVisitor.substitutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.plugins.visitors.PluginVisitor setMember(java.lang.reflect.Member arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.visitors.AbstractPluginVisitor.member
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.String removeAttributeValue(java.util.Map arg0, java.lang.String arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object convert(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.util.Strings.trimToNull, org.apache.logging.log4j.core.config.plugins.convert.TypeConverters.convert
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.visitors.AbstractPluginVisitor.conversionType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
