package org.yaml.snakeyaml.representer;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/representer/Representer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Representer extends org.yaml.snakeyaml.representer.SafeRepresenter {

    // ========== ПОЛЯ ==========
    protected java.util.Map typeDefinitions;

    // ========== МЕТОДЫ ==========

    public Representer() {
        // Байткод инструкций: 15
        // Вызовы методов: org.yaml.snakeyaml.representer.SafeRepresenter.<init>, java.util.Collections.emptyMap, org.yaml.snakeyaml.representer.Representer$RepresentJavaBean.<init>, java.util.Map.put
        // Доступ к полям: org.yaml.snakeyaml.representer.Representer.typeDefinitions, org.yaml.snakeyaml.representer.Representer.representers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Representer(org.yaml.snakeyaml.DumperOptions arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.yaml.snakeyaml.representer.SafeRepresenter.<init>, java.util.Collections.emptyMap, org.yaml.snakeyaml.representer.Representer$RepresentJavaBean.<init>, java.util.Map.put
        // Доступ к полям: org.yaml.snakeyaml.representer.Representer.typeDefinitions, org.yaml.snakeyaml.representer.Representer.representers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.TypeDescription addTypeDescription(org.yaml.snakeyaml.TypeDescription arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.HashMap.<init>, org.yaml.snakeyaml.TypeDescription.getTag, org.yaml.snakeyaml.TypeDescription.getType, org.yaml.snakeyaml.representer.Representer.addClassTag, org.yaml.snakeyaml.representer.Representer.getPropertyUtils
        // Доступ к полям: java.util.Collections.EMPTY_MAP, org.yaml.snakeyaml.representer.Representer.typeDefinitions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPropertyUtils(org.yaml.snakeyaml.introspector.PropertyUtils arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.yaml.snakeyaml.representer.SafeRepresenter.setPropertyUtils, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.yaml.snakeyaml.representer.Representer.typeDefinitions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.yaml.snakeyaml.nodes.MappingNode representJavaBean(java.util.Set arg0, java.lang.Object arg1) {
        // Байткод инструкций: 123
        // Вызовы методов: java.util.Set.size, java.util.ArrayList.<init>, java.lang.Object.getClass, java.util.Map.get, org.yaml.snakeyaml.nodes.Tag.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.representer.Representer.classTags, org.yaml.snakeyaml.DumperOptions$FlowStyle.AUTO, org.yaml.snakeyaml.representer.Representer.representedObjects, org.yaml.snakeyaml.DumperOptions$FlowStyle.FLOW, org.yaml.snakeyaml.DumperOptions$FlowStyle.BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.nodes.NodeTuple representJavaBeanProperty(java.lang.Object arg0, org.yaml.snakeyaml.introspector.Property arg1, java.lang.Object arg2, org.yaml.snakeyaml.nodes.Tag arg3) {
        // Байткод инструкций: 71
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.getName, org.yaml.snakeyaml.representer.Representer.representData, java.util.Map.containsKey, org.yaml.snakeyaml.nodes.Node.getNodeId, org.yaml.snakeyaml.introspector.Property.getType и другие...
        // Доступ к полям: org.yaml.snakeyaml.representer.Representer.representedObjects, org.yaml.snakeyaml.nodes.NodeId.scalar, org.yaml.snakeyaml.nodes.Tag.STR, org.yaml.snakeyaml.nodes.NodeId.mapping, org.yaml.snakeyaml.nodes.Tag.SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void checkGlobalTag(org.yaml.snakeyaml.introspector.Property arg0, org.yaml.snakeyaml.nodes.Node arg1, java.lang.Object arg2) {
        // Байткод инструкций: 177
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isArray, java.lang.Class.getComponentType, java.lang.Class.isPrimitive, org.yaml.snakeyaml.introspector.Property.getActualTypeArguments и другие...
        // Доступ к полям: org.yaml.snakeyaml.nodes.NodeId.sequence, java.util.Collections.EMPTY_LIST, org.yaml.snakeyaml.nodes.NodeId.mapping, org.yaml.snakeyaml.nodes.Tag.MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetTag(java.lang.Class arg0, org.yaml.snakeyaml.nodes.Node arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getTag, org.yaml.snakeyaml.nodes.Tag.matches, java.lang.Class.isAssignableFrom, org.yaml.snakeyaml.nodes.Node.setTag
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.STR, org.yaml.snakeyaml.nodes.Tag.MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Set getProperties(java.lang.Class arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.TypeDescription.getProperties, org.yaml.snakeyaml.representer.Representer.getPropertyUtils, org.yaml.snakeyaml.introspector.PropertyUtils.getProperties
        // Доступ к полям: org.yaml.snakeyaml.representer.Representer.typeDefinitions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTimeZone(java.util.TimeZone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.representer.SafeRepresenter.setTimeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.representer.SafeRepresenter.getTimeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.nodes.Tag addClassTag(java.lang.Class arg0, org.yaml.snakeyaml.nodes.Tag arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.representer.SafeRepresenter.addClassTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
