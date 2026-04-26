package org.yaml.snakeyaml.constructor;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/constructor/SafeConstructor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SafeConstructor extends org.yaml.snakeyaml.constructor.BaseConstructor {

    // ========== ПОЛЯ ==========
    public static final org.yaml.snakeyaml.constructor.SafeConstructor$ConstructUndefined undefinedConstructor;
    private static final java.util.Map BOOL_VALUES;
    private static final int[][] RADIX_MAX;
    private static final java.util.regex.Pattern TIMESTAMP_REGEXP;
    private static final java.util.regex.Pattern YMD_REGEXP;

    // ========== МЕТОДЫ ==========

    public SafeConstructor() {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.LoaderOptions.<init>, org.yaml.snakeyaml.constructor.SafeConstructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SafeConstructor(org.yaml.snakeyaml.LoaderOptions arg0) {
        // Байткод инструкций: 135
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.<init>, org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlNull.<init>, java.util.Map.put, org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlBool.<init>, org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlInt.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.SafeConstructor.yamlConstructors, org.yaml.snakeyaml.nodes.Tag.NULL, org.yaml.snakeyaml.nodes.Tag.BOOL, org.yaml.snakeyaml.nodes.Tag.INT, org.yaml.snakeyaml.nodes.Tag.FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void flattenMapping(org.yaml.snakeyaml.nodes.MappingNode arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.yaml.snakeyaml.constructor.SafeConstructor.processDuplicateKeys, org.yaml.snakeyaml.nodes.MappingNode.isMerged, java.util.HashMap.<init>, java.util.ArrayList.<init>, org.yaml.snakeyaml.constructor.SafeConstructor.mergeNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void processDuplicateKeys(org.yaml.snakeyaml.nodes.MappingNode arg0) {
        // Байткод инструкций: 119
        // Строковые константы: "while constructing a mapping", "found unacceptable key "
        // Вызовы методов: org.yaml.snakeyaml.nodes.MappingNode.getValue, java.util.List.size, java.util.HashMap.<init>, java.util.TreeSet.<init>, java.util.List.iterator и другие...
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.MERGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List mergeNode(org.yaml.snakeyaml.nodes.MappingNode arg0, boolean arg1, java.util.Map arg2, java.util.List arg3) {
        // Байткод инструкций: 157
        // Строковые константы: "while constructing a mapping", "expected a mapping for merging...", "while constructing a mapping" и еще 1
        // Вызовы методов: org.yaml.snakeyaml.nodes.MappingNode.getValue, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.nodes.NodeTuple.getKeyNode и другие...
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.MERGE, org.yaml.snakeyaml.constructor.SafeConstructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void constructMapping2ndStep(org.yaml.snakeyaml.nodes.MappingNode arg0, java.util.Map arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.constructor.SafeConstructor.flattenMapping, org.yaml.snakeyaml.constructor.BaseConstructor.constructMapping2ndStep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void constructSet2ndStep(org.yaml.snakeyaml.nodes.MappingNode arg0, java.util.Set arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.constructor.SafeConstructor.flattenMapping, org.yaml.snakeyaml.constructor.BaseConstructor.constructSet2ndStep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int maxLen(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.toString, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int maxLen(long arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Long.toString, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.Number createNumber(int arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 80
        // Строковые константы: "-"
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.math.BigInteger.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.SafeConstructor.RADIX_MAX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.Number createLongOrBigInteger(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Long.valueOf, java.math.BigInteger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.constructor.SafeConstructor.BOOL_VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Number access$100(org.yaml.snakeyaml.constructor.SafeConstructor arg0, int arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.constructor.SafeConstructor.createNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.regex.Pattern access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.constructor.SafeConstructor.YMD_REGEXP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.regex.Pattern access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.constructor.SafeConstructor.TIMESTAMP_REGEXP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
