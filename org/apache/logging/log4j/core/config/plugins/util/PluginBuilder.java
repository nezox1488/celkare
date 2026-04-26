package org.apache.logging.log4j.core.config.plugins.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/util/PluginBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluginBuilder implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final org.apache.logging.log4j.core.config.plugins.util.PluginType pluginType;
    private final java.lang.Class clazz;
    private org.apache.logging.log4j.core.config.Configuration configuration;
    private org.apache.logging.log4j.core.config.Node node;
    private org.apache.logging.log4j.core.LogEvent event;

    // ========== МЕТОДЫ ==========

    public PluginBuilder(org.apache.logging.log4j.core.config.plugins.util.PluginType arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.config.plugins.util.PluginType.getPluginClass
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.pluginType, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.plugins.util.PluginBuilder withConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.plugins.util.PluginBuilder withConfigurationNode(org.apache.logging.log4j.core.config.Node arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.plugins.util.PluginBuilder forLogEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 67
        // Строковые константы: "Building Plugin[name={}, class...", "Unable to inject fields into b...", "Unable to invoke factory metho..."
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.verify, org.apache.logging.log4j.core.config.plugins.util.PluginType.getElementName, org.apache.logging.log4j.core.config.plugins.util.PluginType.getPluginClass, java.lang.Class.getName, org.apache.logging.log4j.Logger.debug и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.LOGGER, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.pluginType, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.clazz, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void verify() {
        // Байткод инструкций: 11
        // Строковые константы: "No Configuration object was se...", "No Node object was set."
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.configuration, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.logging.log4j.core.util.Builder createBuilder(java.lang.Class arg0) throws java.lang.reflect.InvocationTargetException, java.lang.IllegalAccessException {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.isAnnotationPresent, java.lang.reflect.Method.getModifiers, java.lang.reflect.Modifier.isStatic, java.lang.reflect.Method.getReturnType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void injectFields(org.apache.logging.log4j.core.util.Builder arg0) throws java.lang.IllegalAccessException {
        // Байткод инструкций: 191
        // Строковые константы: "(", ", ", "()" и еще 3
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.core.util.TypeUtil.getAllDeclaredFields, java.util.List.toArray, java.lang.reflect.AccessibleObject.setAccessible, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.configuration, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.node, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.event, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String simpleName(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "null"
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName, java.lang.String.lastIndexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Method findFactoryMethod(java.lang.Class arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "No factory method found for cl..."
        // Вызовы методов: java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.isAnnotationPresent, java.lang.reflect.Method.getModifiers, java.lang.reflect.Modifier.isStatic, org.apache.logging.log4j.core.util.ReflectionUtil.makeAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object[] generateParameters(java.lang.reflect.Method arg0) {
        // Байткод инструкций: 206
        // Строковые константы: "(", ", ", "arg[" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.reflect.Method.getParameterTypes, java.lang.reflect.Method.getParameterAnnotations, java.lang.StringBuilder.length, java.lang.reflect.Method.getName и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.configuration, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.node, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.event, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String[] extractPluginAliases(java.lang.annotation.Annotation[] arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.PluginAliases.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkForRemainingAttributes() {
        // Байткод инструкций: 69
        // Строковые константы: " contains ", "an invalid element or attribut...", "invalid attributes " и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getAttributes, java.util.Map.isEmpty, java.lang.StringBuilder.<init>, java.util.Map.keySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.node, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyNodeChildrenUsed() {
        // Байткод инструкций: 61
        // Строковые константы: "{} has no parameter that match..."
        // Вызовы методов: org.apache.logging.log4j.core.config.Node.getChildren, org.apache.logging.log4j.core.config.plugins.util.PluginType.isDeferChildren, java.util.List.isEmpty, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.node, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.pluginType, org.apache.logging.log4j.core.config.plugins.util.PluginBuilder.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
