package org.yaml.snakeyaml.nodes;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/nodes/Node.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Node {

    // ========== ПОЛЯ ==========
    private org.yaml.snakeyaml.nodes.Tag tag;
    private org.yaml.snakeyaml.error.Mark startMark;
    protected org.yaml.snakeyaml.error.Mark endMark;
    private java.lang.Class type;
    private boolean twoStepsConstruction;
    private java.lang.String anchor;
    private java.util.List inLineComments;
    private java.util.List blockComments;
    private java.util.List endComments;
    protected boolean resolved;
    protected java.lang.Boolean useClassConstructor;

    // ========== МЕТОДЫ ==========

    public Node(org.yaml.snakeyaml.nodes.Tag arg0, org.yaml.snakeyaml.error.Mark arg1, org.yaml.snakeyaml.error.Mark arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, org.yaml.snakeyaml.nodes.Node.setTag
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.startMark, org.yaml.snakeyaml.nodes.Node.endMark, org.yaml.snakeyaml.nodes.Node.type, org.yaml.snakeyaml.nodes.Node.twoStepsConstruction, org.yaml.snakeyaml.nodes.Node.resolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.nodes.Tag getTag() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.error.Mark getEndMark() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.endMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract org.yaml.snakeyaml.nodes.NodeId getNodeId();

    public org.yaml.snakeyaml.error.Mark getStartMark() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.startMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTag(org.yaml.snakeyaml.nodes.Tag arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "tag in a Node is required."
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Class getType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setType(java.lang.Class arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Class.isAssignableFrom
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTwoStepsConstruction(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.twoStepsConstruction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTwoStepsConstruction() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.twoStepsConstruction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean useClassConstructor() {
        // Байткод инструкций: 39
        // Вызовы методов: org.yaml.snakeyaml.nodes.Tag.isSecondary, java.lang.Object.equals, org.yaml.snakeyaml.nodes.Tag.equals, org.yaml.snakeyaml.nodes.Node.getType, org.yaml.snakeyaml.nodes.Tag.isCompatible
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.useClassConstructor, org.yaml.snakeyaml.nodes.Node.tag, org.yaml.snakeyaml.nodes.Node.resolved, org.yaml.snakeyaml.nodes.Node.type, org.yaml.snakeyaml.nodes.Tag.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setUseClassConstructor(java.lang.Boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.useClassConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isResolved() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.resolved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getAnchor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.anchor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAnchor(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.anchor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getInLineComments() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.inLineComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInLineComments(java.util.List arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.inLineComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getBlockComments() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.blockComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBlockComments(java.util.List arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.blockComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getEndComments() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.endComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEndComments(java.util.List arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.nodes.Node.endComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
