package org.apache.logging.log4j.core.config.plugins.convert;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/convert/TypeConverterRegistry.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TypeConverterRegistry {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static volatile org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry INSTANCE;
    private static final java.lang.Object INSTANCE_LOCK;
    private final java.util.concurrent.ConcurrentMap registry;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry getInstance() {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.INSTANCE, org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.INSTANCE_LOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.plugins.convert.TypeConverter findCompatibleConverter(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "No type was provided", "Found compatible TypeConverter..."
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.concurrent.ConcurrentMap.get, java.lang.Class.isEnum, java.lang.Class.asSubclass, org.apache.logging.log4j.core.config.plugins.convert.EnumConverter.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.registry, org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private TypeConverterRegistry() {
        // Байткод инструкций: 25
        // Строковые константы: "TypeConverterRegistry initiali...", "TypeConverter"
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.config.plugins.util.PluginManager.<init>, org.apache.logging.log4j.core.config.plugins.util.PluginManager.collectPlugins
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.registry, org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void loadKnownTypeConverters(java.util.Collection arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "Found a TypeConverter [{}] for..."
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.plugins.util.PluginType.getPluginClass, java.lang.Class.isAssignableFrom
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.registry, org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.reflect.Type getTypeConverterSupportedType(java.lang.Class arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Class.getGenericInterfaces, java.lang.reflect.ParameterizedType.getRawType, java.lang.Object.equals, java.lang.reflect.ParameterizedType.getActualTypeArguments
        // Доступ к полям: java.lang.Void.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void registerPrimitiveTypes() {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.registerTypeAlias
        // Доступ к полям: java.lang.Boolean.TYPE, java.lang.Byte.TYPE, java.lang.Character.TYPE, java.lang.Double.TYPE, java.lang.Float.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void registerTypeAlias(java.lang.reflect.Type arg0, java.lang.reflect.Type arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.convert.TypeConverterRegistry.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
