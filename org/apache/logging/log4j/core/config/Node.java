package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/Node.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Node {

    // ========== ПОЛЯ ==========
    public static final java.lang.String CATEGORY = "Core";
    private final org.apache.logging.log4j.core.config.Node parent;
    private final java.lang.String name;
    private java.lang.String value;
    private final org.apache.logging.log4j.core.config.plugins.util.PluginType type;
    private final java.util.Map attributes;
    private final java.util.List children;
    private java.lang.Object object;

    // ========== МЕТОДЫ ==========

    public Node(org.apache.logging.log4j.core.config.Node arg0, java.lang.String arg1, org.apache.logging.log4j.core.config.plugins.util.PluginType arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.attributes, org.apache.logging.log4j.core.config.Node.children, org.apache.logging.log4j.core.config.Node.parent, org.apache.logging.log4j.core.config.Node.name, org.apache.logging.log4j.core.config.Node.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Node() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.attributes, org.apache.logging.log4j.core.config.Node.children, org.apache.logging.log4j.core.config.Node.parent, org.apache.logging.log4j.core.config.Node.name, org.apache.logging.log4j.core.config.Node.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Node(org.apache.logging.log4j.core.config.Node arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init>, org.apache.logging.log4j.core.config.Node.getAttributes, java.util.Map.putAll и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.attributes, org.apache.logging.log4j.core.config.Node.children, org.apache.logging.log4j.core.config.Node.parent, org.apache.logging.log4j.core.config.Node.name, org.apache.logging.log4j.core.config.Node.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getAttributes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getChildren() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasChildren() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.Node getParent() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRoot() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setObject(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getObject() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getObject(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Class.cast
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInstanceOf(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Class.isInstance
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.config.plugins.util.PluginType getType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Строковые константы: "null", " with name "
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.util.PluginType.isObjectPrintable, java.lang.Object.toString, java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.config.plugins.util.PluginType.getPluginClass, java.lang.Class.getName
        // Доступ к полям: org.apache.logging.log4j.core.config.Node.object, org.apache.logging.log4j.core.config.Node.type, org.apache.logging.log4j.core.config.Node.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
