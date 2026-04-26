package org.yaml.snakeyaml.representer;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/representer/BaseRepresenter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class BaseRepresenter {

    // ========== ПОЛЯ ==========
    protected final java.util.Map representers;
    protected org.yaml.snakeyaml.representer.Represent nullRepresenter;
    protected final java.util.Map multiRepresenters;
    protected org.yaml.snakeyaml.DumperOptions$ScalarStyle defaultScalarStyle;
    protected org.yaml.snakeyaml.DumperOptions$FlowStyle defaultFlowStyle;
    protected final java.util.Map representedObjects;
    protected java.lang.Object objectToRepresent;
    private org.yaml.snakeyaml.introspector.PropertyUtils propertyUtils;
    private boolean explicitPropertyUtils;

    // ========== МЕТОДЫ ==========

    public BaseRepresenter() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.LinkedHashMap.<init>, org.yaml.snakeyaml.representer.BaseRepresenter$1.<init>
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.representers, org.yaml.snakeyaml.representer.BaseRepresenter.multiRepresenters, org.yaml.snakeyaml.representer.BaseRepresenter.defaultScalarStyle, org.yaml.snakeyaml.DumperOptions$FlowStyle.AUTO, org.yaml.snakeyaml.representer.BaseRepresenter.defaultFlowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.nodes.Node represent(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.yaml.snakeyaml.representer.BaseRepresenter.representData, java.util.Map.clear
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.representedObjects, org.yaml.snakeyaml.representer.BaseRepresenter.objectToRepresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final org.yaml.snakeyaml.nodes.Node representData(java.lang.Object arg0) {
        // Байткод инструкций: 113
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.representer.Represent.representData, java.lang.Object.getClass, java.util.Map.keySet и другие...
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.objectToRepresent, org.yaml.snakeyaml.representer.BaseRepresenter.representedObjects, org.yaml.snakeyaml.representer.BaseRepresenter.nullRepresenter, org.yaml.snakeyaml.representer.BaseRepresenter.representers, org.yaml.snakeyaml.representer.BaseRepresenter.multiRepresenters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.nodes.Node representScalar(org.yaml.snakeyaml.nodes.Tag arg0, java.lang.String arg1, org.yaml.snakeyaml.DumperOptions$ScalarStyle arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.yaml.snakeyaml.nodes.ScalarNode.<init>
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.defaultScalarStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.nodes.Node representScalar(org.yaml.snakeyaml.nodes.Tag arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.representer.BaseRepresenter.representScalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.nodes.Node representSequence(org.yaml.snakeyaml.nodes.Tag arg0, java.lang.Iterable arg1, org.yaml.snakeyaml.DumperOptions$FlowStyle arg2) {
        // Байткод инструкций: 81
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, org.yaml.snakeyaml.nodes.SequenceNode.<init>, java.util.Map.put, java.lang.Iterable.iterator и другие...
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.representedObjects, org.yaml.snakeyaml.representer.BaseRepresenter.objectToRepresent, org.yaml.snakeyaml.DumperOptions$FlowStyle.FLOW, org.yaml.snakeyaml.DumperOptions$FlowStyle.BLOCK, org.yaml.snakeyaml.DumperOptions$FlowStyle.AUTO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.nodes.Node representMapping(org.yaml.snakeyaml.nodes.Tag arg0, java.util.Map arg1, org.yaml.snakeyaml.DumperOptions$FlowStyle arg2) {
        // Байткод инструкций: 95
        // Вызовы методов: java.util.Map.size, java.util.ArrayList.<init>, org.yaml.snakeyaml.nodes.MappingNode.<init>, java.util.Map.put, java.util.Map.entrySet и другие...
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.representedObjects, org.yaml.snakeyaml.representer.BaseRepresenter.objectToRepresent, org.yaml.snakeyaml.DumperOptions$FlowStyle.FLOW, org.yaml.snakeyaml.DumperOptions$FlowStyle.BLOCK, org.yaml.snakeyaml.DumperOptions$FlowStyle.AUTO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDefaultScalarStyle(org.yaml.snakeyaml.DumperOptions$ScalarStyle arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.defaultScalarStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.DumperOptions$ScalarStyle getDefaultScalarStyle() {
        // Байткод инструкций: 9
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.defaultScalarStyle, org.yaml.snakeyaml.DumperOptions$ScalarStyle.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDefaultFlowStyle(org.yaml.snakeyaml.DumperOptions$FlowStyle arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.defaultFlowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.DumperOptions$FlowStyle getDefaultFlowStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.defaultFlowStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPropertyUtils(org.yaml.snakeyaml.introspector.PropertyUtils arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.propertyUtils, org.yaml.snakeyaml.representer.BaseRepresenter.explicitPropertyUtils
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.yaml.snakeyaml.introspector.PropertyUtils getPropertyUtils() {
        // Байткод инструкций: 12
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertyUtils.<init>
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.propertyUtils
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isExplicitPropertyUtils() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.representer.BaseRepresenter.explicitPropertyUtils
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
