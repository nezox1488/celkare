package org.yaml.snakeyaml.extensions.compactnotation;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/extensions/compactnotation/CompactConstructor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CompactConstructor extends org.yaml.snakeyaml.constructor.Constructor {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern GUESS_COMPACT;
    private static final java.util.regex.Pattern FIRST_PATTERN;
    private static final java.util.regex.Pattern PROPERTY_NAME_PATTERN;
    private org.yaml.snakeyaml.constructor.Construct compactConstruct;

    // ========== МЕТОДЫ ==========

    public CompactConstructor() {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object constructCompactFormat(org.yaml.snakeyaml.nodes.ScalarNode arg0, org.yaml.snakeyaml.extensions.compactnotation.CompactData arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.createInstance, org.yaml.snakeyaml.extensions.compactnotation.CompactData.getProperties, java.util.HashMap.<init>, org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.setProperties, org.yaml.snakeyaml.error.YAMLException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object createInstance(org.yaml.snakeyaml.nodes.ScalarNode arg0, org.yaml.snakeyaml.extensions.compactnotation.CompactData arg1) throws java.lang.Exception {
        // Байткод инструкций: 37
        // Вызовы методов: org.yaml.snakeyaml.extensions.compactnotation.CompactData.getPrefix, org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.getClassForName, org.yaml.snakeyaml.extensions.compactnotation.CompactData.getArguments, java.util.List.size, java.lang.Class.getDeclaredConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setProperties(java.lang.Object arg0, java.util.Map arg1) throws java.lang.Exception {
        // Байткод инструкций: 74
        // Строковые константы: "Data for Compact Object Notati...", "Cannot set property='", "' with value='" и еще 2
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.extensions.compactnotation.CompactData getCompactData(java.lang.String arg0) {
        // Байткод инструкций: 102
        // Строковые константы: ")", "\s*,\s*"
        // Вызовы методов: java.lang.String.endsWith, java.lang.String.indexOf, java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.util.regex.Matcher.group и другие...
        // Доступ к полям: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.FIRST_PATTERN, org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.PROPERTY_NAME_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.constructor.Construct getCompactConstruct() {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.createCompactConstruct
        // Доступ к полям: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.compactConstruct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.constructor.Construct createCompactConstruct() {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor$ConstructCompactObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.yaml.snakeyaml.constructor.Construct getConstructor(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: org.yaml.snakeyaml.nodes.MappingNode.getValue, java.util.List.size, java.util.List.get, org.yaml.snakeyaml.nodes.NodeTuple.getKeyNode, org.yaml.snakeyaml.nodes.ScalarNode.getValue и другие...
        // Доступ к полям: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.GUESS_COMPACT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void applySequence(java.lang.Object arg0, java.util.List arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.getPropertyUtils, java.lang.Object.getClass, org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.getSequencePropertyName, org.yaml.snakeyaml.introspector.PropertyUtils.getProperty, org.yaml.snakeyaml.introspector.Property.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getSequencePropertyName(java.lang.Class arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "No list property found in ", "Many list properties found in ", "; Please override getSequenceP..."
        // Вызовы методов: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.getPropertyUtils, org.yaml.snakeyaml.introspector.PropertyUtils.getProperties, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List access$000(org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor arg0, org.yaml.snakeyaml.nodes.SequenceNode arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.constructSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$100(org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor arg0, org.yaml.snakeyaml.nodes.ScalarNode arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor.constructScalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
