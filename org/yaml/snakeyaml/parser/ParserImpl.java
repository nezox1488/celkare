package org.yaml.snakeyaml.parser;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/parser/ParserImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ParserImpl implements org.yaml.snakeyaml.parser.Parser {

    // ========== ПОЛЯ ==========
    private static final java.util.Map DEFAULT_TAGS;
    protected final org.yaml.snakeyaml.scanner.Scanner scanner;
    private org.yaml.snakeyaml.events.Event currentEvent;
    private final org.yaml.snakeyaml.util.ArrayStack states;
    private final org.yaml.snakeyaml.util.ArrayStack marks;
    private org.yaml.snakeyaml.parser.Production state;
    private org.yaml.snakeyaml.parser.VersionTagsTuple directives;

    // ========== МЕТОДЫ ==========

    public ParserImpl(org.yaml.snakeyaml.reader.StreamReader arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.<init>, org.yaml.snakeyaml.parser.ParserImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParserImpl(org.yaml.snakeyaml.reader.StreamReader arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.<init>, org.yaml.snakeyaml.scanner.ScannerImpl.setParseComments, org.yaml.snakeyaml.parser.ParserImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParserImpl(org.yaml.snakeyaml.scanner.Scanner arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, org.yaml.snakeyaml.parser.VersionTagsTuple.<init>, org.yaml.snakeyaml.util.ArrayStack.<init>, org.yaml.snakeyaml.parser.ParserImpl$ParseStreamStart.<init>
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.scanner, org.yaml.snakeyaml.parser.ParserImpl.currentEvent, org.yaml.snakeyaml.parser.ParserImpl.DEFAULT_TAGS, org.yaml.snakeyaml.parser.ParserImpl.directives, org.yaml.snakeyaml.parser.ParserImpl.states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean checkEvent(org.yaml.snakeyaml.events.Event$ID arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.peekEvent, org.yaml.snakeyaml.events.Event.is
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.currentEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.events.Event peekEvent() {
        // Байткод инструкций: 15
        // Вызовы методов: org.yaml.snakeyaml.parser.Production.produce
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.currentEvent, org.yaml.snakeyaml.parser.ParserImpl.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.events.Event getEvent() {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.peekEvent
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.currentEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.events.CommentEvent produceCommentEvent(org.yaml.snakeyaml.tokens.CommentToken arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.yaml.snakeyaml.tokens.CommentToken.getStartMark, org.yaml.snakeyaml.tokens.CommentToken.getEndMark, org.yaml.snakeyaml.tokens.CommentToken.getValue, org.yaml.snakeyaml.tokens.CommentToken.getCommentType, org.yaml.snakeyaml.events.CommentEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.parser.VersionTagsTuple processDirectives() {
        // Байткод инструкций: 169
        // Строковые константы: "YAML", "found duplicate YAML directive", "found incompatible YAML docume..." и еще 2
        // Вызовы методов: java.util.HashMap.<init>, org.yaml.snakeyaml.scanner.Scanner.checkToken, org.yaml.snakeyaml.scanner.Scanner.getToken, org.yaml.snakeyaml.tokens.DirectiveToken.getName, java.lang.String.equals и другие...
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.scanner, org.yaml.snakeyaml.tokens.Token$ID.Directive, org.yaml.snakeyaml.DumperOptions$Version.V1_0, org.yaml.snakeyaml.DumperOptions$Version.V1_1, org.yaml.snakeyaml.parser.ParserImpl.DEFAULT_TAGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.events.Event parseFlowNode() {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.parseNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.events.Event parseBlockNodeOrIndentlessSequence() {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.parseNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.events.Event parseNode(boolean arg0, boolean arg1) {
        // Байткод инструкций: 540
        // Строковые константы: "while parsing a node", "found undefined tag handle ", "!" и еще 8
        // Вызовы методов: org.yaml.snakeyaml.scanner.Scanner.checkToken, org.yaml.snakeyaml.scanner.Scanner.getToken, org.yaml.snakeyaml.tokens.AliasToken.getValue, org.yaml.snakeyaml.tokens.AliasToken.getStartMark, org.yaml.snakeyaml.tokens.AliasToken.getEndMark и другие...
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.scanner, org.yaml.snakeyaml.tokens.Token$ID.Alias, org.yaml.snakeyaml.parser.ParserImpl.states, org.yaml.snakeyaml.parser.ParserImpl.state, org.yaml.snakeyaml.tokens.Token$ID.Anchor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.events.Event processEmptyScalar(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 15
        // Строковые константы: ""
        // Вызовы методов: org.yaml.snakeyaml.events.ImplicitTuple.<init>, org.yaml.snakeyaml.events.ScalarEvent.<init>
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions$ScalarStyle.PLAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.parser.Production access$102(org.yaml.snakeyaml.parser.ParserImpl arg0, org.yaml.snakeyaml.parser.Production arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.events.CommentEvent access$300(org.yaml.snakeyaml.parser.ParserImpl arg0, org.yaml.snakeyaml.tokens.CommentToken arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.produceCommentEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.parser.VersionTagsTuple access$402(org.yaml.snakeyaml.parser.ParserImpl arg0, org.yaml.snakeyaml.parser.VersionTagsTuple arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.directives
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.DEFAULT_TAGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.util.ArrayStack access$700(org.yaml.snakeyaml.parser.ParserImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.parser.VersionTagsTuple access$1000(org.yaml.snakeyaml.parser.ParserImpl arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.processDirectives
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.util.ArrayStack access$1200(org.yaml.snakeyaml.parser.ParserImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.marks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.events.Event access$1300(org.yaml.snakeyaml.parser.ParserImpl arg0, org.yaml.snakeyaml.error.Mark arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.processEmptyScalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.events.Event access$1400(org.yaml.snakeyaml.parser.ParserImpl arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.parseNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.events.Event access$2300(org.yaml.snakeyaml.parser.ParserImpl arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.parseBlockNodeOrIndentlessSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.parser.Production access$100(org.yaml.snakeyaml.parser.ParserImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.parser.ParserImpl.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.events.Event access$2600(org.yaml.snakeyaml.parser.ParserImpl arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.parser.ParserImpl.parseFlowNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
