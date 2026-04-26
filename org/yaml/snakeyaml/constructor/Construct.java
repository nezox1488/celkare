package org.yaml.snakeyaml.constructor;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/constructor/Construct.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Construct {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object construct(org.yaml.snakeyaml.nodes.Node arg0);

    public abstract void construct2ndStep(org.yaml.snakeyaml.nodes.Node arg0, java.lang.Object arg1);

}
