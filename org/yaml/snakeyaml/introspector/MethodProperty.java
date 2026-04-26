package org.yaml.snakeyaml.introspector;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/introspector/MethodProperty.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MethodProperty extends org.yaml.snakeyaml.introspector.GenericProperty {

    // ========== ПОЛЯ ==========
    private final java.beans.PropertyDescriptor property;
    private final boolean readable;
    private final boolean writable;

    // ========== МЕТОДЫ ==========

    private static java.lang.reflect.Type discoverGenericType(java.beans.PropertyDescriptor arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.beans.PropertyDescriptor.getReadMethod, java.lang.reflect.Method.getGenericReturnType, java.beans.PropertyDescriptor.getWriteMethod, java.lang.reflect.Method.getGenericParameterTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public MethodProperty(java.beans.PropertyDescriptor arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.beans.PropertyDescriptor.getName, java.beans.PropertyDescriptor.getPropertyType, org.yaml.snakeyaml.introspector.MethodProperty.discoverGenericType, org.yaml.snakeyaml.introspector.GenericProperty.<init>, java.beans.PropertyDescriptor.getReadMethod
        // Доступ к полям: org.yaml.snakeyaml.introspector.MethodProperty.property, org.yaml.snakeyaml.introspector.MethodProperty.readable, org.yaml.snakeyaml.introspector.MethodProperty.writable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.Object arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Строковые константы: "No writable property '", "' on class: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.yaml.snakeyaml.introspector.MethodProperty.getName, java.lang.Object.getClass, java.lang.Class.getName
        // Доступ к полям: org.yaml.snakeyaml.introspector.MethodProperty.writable, org.yaml.snakeyaml.introspector.MethodProperty.property
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "Unable to find getter for prop...", "' on object ", ":"
        // Вызовы методов: java.beans.PropertyDescriptor.getReadMethod, java.lang.reflect.Method.setAccessible, java.lang.reflect.Method.invoke, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.yaml.snakeyaml.introspector.MethodProperty.property
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAnnotations() {
        // Байткод инструкций: 38
        // Вызовы методов: org.yaml.snakeyaml.introspector.MethodProperty.isReadable, org.yaml.snakeyaml.introspector.MethodProperty.isWritable, java.beans.PropertyDescriptor.getReadMethod, java.lang.reflect.Method.getAnnotations, java.beans.PropertyDescriptor.getWriteMethod
        // Доступ к полям: org.yaml.snakeyaml.introspector.MethodProperty.property
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.annotation.Annotation getAnnotation(java.lang.Class arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: org.yaml.snakeyaml.introspector.MethodProperty.isReadable, java.beans.PropertyDescriptor.getReadMethod, java.lang.reflect.Method.getAnnotation, org.yaml.snakeyaml.introspector.MethodProperty.isWritable, java.beans.PropertyDescriptor.getWriteMethod
        // Доступ к полям: org.yaml.snakeyaml.introspector.MethodProperty.property
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isWritable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.introspector.MethodProperty.writable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReadable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.introspector.MethodProperty.readable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
