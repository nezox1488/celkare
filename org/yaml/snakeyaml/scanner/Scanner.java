package org.yaml.snakeyaml.scanner;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/scanner/Scanner.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Scanner {

    // ========== МЕТОДЫ ==========

    public abstract boolean checkToken(org.yaml.snakeyaml.tokens.Token$ID[] arg0);

    public abstract org.yaml.snakeyaml.tokens.Token peekToken();

    public abstract org.yaml.snakeyaml.tokens.Token getToken();

}
