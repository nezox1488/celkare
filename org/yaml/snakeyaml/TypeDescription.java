package org.yaml.snakeyaml;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/TypeDescription.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TypeDescription {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger log;
    private final java.lang.Class type;
    private java.lang.Class impl;
    private org.yaml.snakeyaml.nodes.Tag tag;
    private transient java.util.Set dumpProperties;
    private transient org.yaml.snakeyaml.introspector.PropertyUtils propertyUtils;
    private transient boolean delegatesChecked;
    private java.util.Map properties;
    protected java.util.Set excludes;
    protected java.lang.String[] includes;
    protected org.yaml.snakeyaml.introspector.BeanAccess beanAccess;

    // ========== МЕТОДЫ ==========

    public TypeDescription(java.lang.Class arg0, org.yaml.snakeyaml.nodes.Tag arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.TypeDescription.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TypeDescription(java.lang.Class arg0, org.yaml.snakeyaml.nodes.Tag arg1, java.lang.Class arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.emptyMap, java.util.Collections.emptySet
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.properties, org.yaml.snakeyaml.TypeDescription.excludes, org.yaml.snakeyaml.TypeDescription.includes, org.yaml.snakeyaml.TypeDescription.type, org.yaml.snakeyaml.TypeDescription.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TypeDescription(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.yaml.snakeyaml.nodes.Tag.<init>, org.yaml.snakeyaml.TypeDescription.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TypeDescription(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.TypeDescription.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TypeDescription(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.TypeDescription.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.nodes.Tag getTag() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTag(org.yaml.snakeyaml.nodes.Tag arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTag(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.nodes.Tag.<init>, org.yaml.snakeyaml.TypeDescription.setTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class getType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putListPropertyType(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.TypeDescription.addPropertyParameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class getListPropertyType(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.introspector.PropertySubstitute.getActualTypeArguments
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putMapPropertyType(java.lang.String arg0, java.lang.Class arg1, java.lang.Class arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.TypeDescription.addPropertyParameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class getMapKeyType(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.introspector.PropertySubstitute.getActualTypeArguments
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class getMapValueType(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.introspector.PropertySubstitute.getActualTypeArguments
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addPropertyParameters(java.lang.String arg0, java.lang.Class[] arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Map.containsKey, org.yaml.snakeyaml.TypeDescription.substituteProperty, java.util.Map.get, org.yaml.snakeyaml.introspector.PropertySubstitute.setActualTypeArguments
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "TypeDescription for ", " (tag='", "')"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.yaml.snakeyaml.TypeDescription.getType, org.yaml.snakeyaml.TypeDescription.getTag, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkDelegates() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.introspector.PropertySubstitute.getName
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.properties, org.yaml.snakeyaml.TypeDescription.delegatesChecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.yaml.snakeyaml.introspector.Property discoverProperty(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertyUtils.getProperty
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.propertyUtils, org.yaml.snakeyaml.TypeDescription.beanAccess, org.yaml.snakeyaml.TypeDescription.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.introspector.Property getProperty(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.yaml.snakeyaml.TypeDescription.checkDelegates, java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.TypeDescription.discoverProperty
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.delegatesChecked, org.yaml.snakeyaml.TypeDescription.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void substituteProperty(java.lang.String arg0, java.lang.Class arg1, java.lang.String arg2, java.lang.String arg3, java.lang.Class[] arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertySubstitute.<init>, org.yaml.snakeyaml.TypeDescription.substituteProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void substituteProperty(org.yaml.snakeyaml.introspector.PropertySubstitute arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.LinkedHashMap.<init>, org.yaml.snakeyaml.introspector.PropertySubstitute.setTargetType, org.yaml.snakeyaml.introspector.PropertySubstitute.getName, java.util.Map.put
        // Доступ к полям: java.util.Collections.EMPTY_MAP, org.yaml.snakeyaml.TypeDescription.properties, org.yaml.snakeyaml.TypeDescription.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPropertyUtils(org.yaml.snakeyaml.introspector.PropertyUtils arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.propertyUtils
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIncludes(java.lang.String[] arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.includes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setExcludes(java.lang.String[] arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.HashSet.<init>, java.util.Set.add, java.util.Collections.emptySet
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.excludes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getProperties() {
        // Байткод инструкций: 193
        // Вызовы методов: java.util.LinkedHashSet.<init>, java.util.Set.contains, org.yaml.snakeyaml.TypeDescription.getProperty, java.util.Set.add, org.yaml.snakeyaml.introspector.PropertyUtils.getProperties и другие...
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.dumpProperties, org.yaml.snakeyaml.TypeDescription.propertyUtils, org.yaml.snakeyaml.TypeDescription.includes, org.yaml.snakeyaml.TypeDescription.excludes, org.yaml.snakeyaml.TypeDescription.beanAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setupPropertyType(java.lang.String arg0, org.yaml.snakeyaml.nodes.Node arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setProperty(java.lang.Object arg0, java.lang.String arg1, java.lang.Object arg2) throws java.lang.Exception {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object newInstance(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Class.getDeclaredConstructor, java.lang.reflect.Constructor.setAccessible, java.lang.reflect.Constructor.newInstance, java.lang.Exception.getLocalizedMessage, java.util.logging.Logger.fine
        // Доступ к полям: org.yaml.snakeyaml.TypeDescription.impl, org.yaml.snakeyaml.TypeDescription.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object newInstance(java.lang.String arg0, org.yaml.snakeyaml.nodes.Node arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object finalizeConstruction(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
