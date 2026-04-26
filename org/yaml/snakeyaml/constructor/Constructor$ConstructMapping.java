package org.yaml.snakeyaml.constructor;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/constructor/Constructor$ConstructMapping.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Constructor$ConstructMapping implements org.yaml.snakeyaml.constructor.Construct {

    // ========== ПОЛЯ ==========
    final org.yaml.snakeyaml.constructor.Constructor this$0;

    // ========== МЕТОДЫ ==========

    protected Constructor$ConstructMapping(org.yaml.snakeyaml.constructor.Constructor arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor$ConstructMapping.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object construct(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getType, java.lang.Class.isAssignableFrom, org.yaml.snakeyaml.nodes.Node.isTwoStepsConstruction, org.yaml.snakeyaml.constructor.Constructor.newMap, org.yaml.snakeyaml.constructor.Constructor.constructMapping и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor$ConstructMapping.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void construct2ndStep(org.yaml.snakeyaml.nodes.Node arg0, java.lang.Object arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getType, java.lang.Class.isAssignableFrom, org.yaml.snakeyaml.constructor.Constructor.constructMapping2ndStep, org.yaml.snakeyaml.constructor.Constructor.constructSet2ndStep, org.yaml.snakeyaml.constructor.Constructor$ConstructMapping.constructJavaBean2ndStep
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor$ConstructMapping.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object constructJavaBean2ndStep(org.yaml.snakeyaml.nodes.MappingNode arg0, java.lang.Object arg1) {
        // Байткод инструкций: 292
        // Строковые константы: "Keys must be scalars but found...", "No writable property '", "' on class: " и еще 2
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.flattenMapping, org.yaml.snakeyaml.nodes.MappingNode.getType, org.yaml.snakeyaml.nodes.MappingNode.getValue, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor$ConstructMapping.this$0, org.yaml.snakeyaml.constructor.Constructor.typeDefinitions, org.yaml.snakeyaml.nodes.NodeId.scalar, org.yaml.snakeyaml.nodes.NodeId.sequence, java.lang.Float.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object newInstance(org.yaml.snakeyaml.TypeDescription arg0, java.lang.String arg1, org.yaml.snakeyaml.nodes.Node arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: org.yaml.snakeyaml.TypeDescription.newInstance, java.util.Map.put, org.yaml.snakeyaml.constructor.Constructor.constructObjectNoCheck, org.yaml.snakeyaml.constructor.Constructor.constructObject
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor$ConstructMapping.this$0, org.yaml.snakeyaml.constructor.Constructor.constructedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.introspector.Property getProperty(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.getPropertyUtils, org.yaml.snakeyaml.introspector.PropertyUtils.getProperty
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor$ConstructMapping.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
