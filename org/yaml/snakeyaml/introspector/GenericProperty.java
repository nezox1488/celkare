package org.yaml.snakeyaml.introspector;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/introspector/GenericProperty.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class GenericProperty extends org.yaml.snakeyaml.introspector.Property {

    // ========== ПОЛЯ ==========
    private java.lang.reflect.Type genType;
    private boolean actualClassesChecked;
    private java.lang.Class[] actualClasses;

    // ========== МЕТОДЫ ==========

    public GenericProperty(java.lang.String arg0, java.lang.Class arg1, java.lang.reflect.Type arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.<init>
        // Доступ к полям: org.yaml.snakeyaml.introspector.GenericProperty.genType, org.yaml.snakeyaml.introspector.GenericProperty.actualClassesChecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class[] getActualTypeArguments() {
        // Байткод инструкций: 157
        // Вызовы методов: java.lang.reflect.ParameterizedType.getActualTypeArguments, java.lang.reflect.ParameterizedType.getRawType, java.lang.reflect.GenericArrayType.getGenericComponentType, java.lang.reflect.Array.newInstance, java.lang.Object.getClass и другие...
        // Доступ к полям: org.yaml.snakeyaml.introspector.GenericProperty.actualClassesChecked, org.yaml.snakeyaml.introspector.GenericProperty.genType, org.yaml.snakeyaml.introspector.GenericProperty.actualClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
