package org.yaml.snakeyaml.introspector;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/introspector/PropertySubstitute.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PropertySubstitute extends org.yaml.snakeyaml.introspector.Property {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger log;
    protected java.lang.Class targetType;
    private final java.lang.String readMethod;
    private final java.lang.String writeMethod;
    private transient java.lang.reflect.Method read;
    private transient java.lang.reflect.Method write;
    private java.lang.reflect.Field field;
    protected java.lang.Class[] parameters;
    private org.yaml.snakeyaml.introspector.Property delegate;
    private boolean filler;

    // ========== МЕТОДЫ ==========

    public PropertySubstitute(java.lang.String arg0, java.lang.Class arg1, java.lang.String arg2, java.lang.String arg3, java.lang.Class[] arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.<init>, org.yaml.snakeyaml.introspector.PropertySubstitute.setActualTypeArguments
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.readMethod, org.yaml.snakeyaml.introspector.PropertySubstitute.writeMethod, org.yaml.snakeyaml.introspector.PropertySubstitute.filler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PropertySubstitute(java.lang.String arg0, java.lang.Class arg1, java.lang.Class[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertySubstitute.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class[] getActualTypeArguments() {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.getActualTypeArguments
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.parameters, org.yaml.snakeyaml.introspector.PropertySubstitute.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setActualTypeArguments(java.lang.Class[] arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.lang.Object arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 159
        // Строковые константы: "No setter/delegate for '", "' on object "
        // Вызовы методов: java.lang.reflect.Method.invoke, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map.entrySet и другие...
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.write, org.yaml.snakeyaml.introspector.PropertySubstitute.filler, org.yaml.snakeyaml.introspector.PropertySubstitute.field, org.yaml.snakeyaml.introspector.PropertySubstitute.delegate, org.yaml.snakeyaml.introspector.PropertySubstitute.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Строковые константы: "Unable to find getter for prop...", "' on object ", ":" и еще 2
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.reflect.Field.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.yaml.snakeyaml.introspector.PropertySubstitute.getName и другие...
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.read, org.yaml.snakeyaml.introspector.PropertySubstitute.field, org.yaml.snakeyaml.introspector.PropertySubstitute.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAnnotations() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.reflect.Method.getAnnotations, java.lang.reflect.Field.getAnnotations, java.util.Arrays.asList, org.yaml.snakeyaml.introspector.Property.getAnnotations
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.read, org.yaml.snakeyaml.introspector.PropertySubstitute.field, org.yaml.snakeyaml.introspector.PropertySubstitute.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.annotation.Annotation getAnnotation(java.lang.Class arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.reflect.Method.getAnnotation, java.lang.reflect.Field.getAnnotation, org.yaml.snakeyaml.introspector.Property.getAnnotation
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.read, org.yaml.snakeyaml.introspector.PropertySubstitute.field, org.yaml.snakeyaml.introspector.PropertySubstitute.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTargetType(java.lang.Class arg0) {
        // Байткод инструкций: 138
        // Строковые константы: "Failed to find field for %s.%s"
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertySubstitute.getName, java.lang.Class.getDeclaredFields, java.lang.reflect.Field.getName, java.lang.String.equals, java.lang.reflect.Field.getModifiers и другие...
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.targetType, org.yaml.snakeyaml.introspector.PropertySubstitute.field, org.yaml.snakeyaml.introspector.PropertySubstitute.log, java.util.logging.Level.FINE, org.yaml.snakeyaml.introspector.PropertySubstitute.readMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.reflect.Method discoverMethod(java.lang.Class arg0, java.lang.String arg1, java.lang.Class[] arg2) {
        // Байткод инструкций: 109
        // Строковые константы: "Failed to find [%s(%d args)] f..."
        // Вызовы методов: java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.getName, java.lang.String.equals, java.lang.reflect.Method.getParameterTypes, java.lang.Class.isAssignableFrom и другие...
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.log, java.util.logging.Level.FINE, org.yaml.snakeyaml.introspector.PropertySubstitute.targetType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 19
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.getName
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class getType() {
        // Байткод инструкций: 19
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.getType
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReadable() {
        // Байткод инструкций: 20
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.isReadable
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.read, org.yaml.snakeyaml.introspector.PropertySubstitute.field, org.yaml.snakeyaml.introspector.PropertySubstitute.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWritable() {
        // Байткод инструкций: 20
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.isWritable
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.write, org.yaml.snakeyaml.introspector.PropertySubstitute.field, org.yaml.snakeyaml.introspector.PropertySubstitute.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDelegate(org.yaml.snakeyaml.introspector.Property arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertySubstitute.getActualTypeArguments, org.yaml.snakeyaml.introspector.PropertySubstitute.discoverMethod
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertySubstitute.delegate, org.yaml.snakeyaml.introspector.PropertySubstitute.writeMethod, org.yaml.snakeyaml.introspector.PropertySubstitute.write, org.yaml.snakeyaml.introspector.PropertySubstitute.filler, org.yaml.snakeyaml.introspector.PropertySubstitute.targetType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
