package org.yaml.snakeyaml.parser;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/parser/Parser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Parser {

    // ========== МЕТОДЫ ==========

    public abstract boolean checkEvent(org.yaml.snakeyaml.events.Event$ID arg0);

    public abstract org.yaml.snakeyaml.events.Event peekEvent();

    public abstract org.yaml.snakeyaml.events.Event getEvent();

}
