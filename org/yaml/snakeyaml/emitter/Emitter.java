package org.yaml.snakeyaml.emitter;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/emitter/Emitter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Emitter implements org.yaml.snakeyaml.emitter.Emitable {

    // ========== ПОЛЯ ==========
    public static final int MIN_INDENT = 1;
    public static final int MAX_INDENT = 10;
    private static final char[] SPACE;
    private static final java.util.regex.Pattern SPACES_PATTERN;
    private static final java.util.Set INVALID_ANCHOR;
    private static final java.util.Map ESCAPE_REPLACEMENTS;
    private static final java.util.Map DEFAULT_TAG_PREFIXES;
    private final java.io.Writer stream;
    private final org.yaml.snakeyaml.util.ArrayStack states;
    private org.yaml.snakeyaml.emitter.EmitterState state;
    private final java.util.Queue events;
    private org.yaml.snakeyaml.events.Event event;
    private final org.yaml.snakeyaml.util.ArrayStack indents;
    private java.lang.Integer indent;
    private int flowLevel;
    private boolean rootContext;
    private boolean mappingContext;
    private boolean simpleKeyContext;
    private int column;
    private boolean whitespace;
    private boolean indention;
    private boolean openEnded;
    private final java.lang.Boolean canonical;
    private final java.lang.Boolean prettyFlow;
    private final boolean allowUnicode;
    private int bestIndent;
    private final int indicatorIndent;
    private final boolean indentWithIndicator;
    private int bestWidth;
    private final char[] bestLineBreak;
    private final boolean splitLines;
    private final int maxSimpleKeyLength;
    private final boolean emitComments;
    private java.util.Map tagPrefixes;
    private java.lang.String preparedAnchor;
    private java.lang.String preparedTag;
    private org.yaml.snakeyaml.emitter.ScalarAnalysis analysis;
    private org.yaml.snakeyaml.DumperOptions$ScalarStyle style;
    private final org.yaml.snakeyaml.comments.CommentEventsCollector blockCommentsCollector;
    private final org.yaml.snakeyaml.comments.CommentEventsCollector inlineCommentsCollector;
    private static final java.util.regex.Pattern HANDLE_FORMAT;

    // ========== МЕТОДЫ ==========

    public Emitter(java.io.Writer arg0, org.yaml.snakeyaml.DumperOptions arg1) {
        // Байткод инструкций: 176
        // Вызовы методов: java.lang.Object.<init>, org.yaml.snakeyaml.util.ArrayStack.<init>, org.yaml.snakeyaml.emitter.Emitter$ExpectStreamStart.<init>, java.util.concurrent.ArrayBlockingQueue.<init>, org.yaml.snakeyaml.DumperOptions.isCanonical и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.stream, org.yaml.snakeyaml.emitter.Emitter.states, org.yaml.snakeyaml.emitter.Emitter.state, org.yaml.snakeyaml.emitter.Emitter.events, org.yaml.snakeyaml.emitter.Emitter.event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void emit(org.yaml.snakeyaml.events.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Queue.add, org.yaml.snakeyaml.emitter.Emitter.needMoreEvents, java.util.Queue.poll, org.yaml.snakeyaml.emitter.EmitterState.expect
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.events, org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean needMoreEvents() {
        // Байткод инструкций: 84
        // Вызовы методов: java.util.Queue.isEmpty, java.util.Queue.iterator, java.util.Iterator.next, java.util.Iterator.hasNext, org.yaml.snakeyaml.emitter.Emitter.needEvents и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.events, org.yaml.snakeyaml.emitter.Emitter.emitComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean needEvents(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void increaseIndent(boolean arg0, boolean arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: org.yaml.snakeyaml.util.ArrayStack.push, java.lang.Integer.valueOf, java.lang.Integer.intValue
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.indents, org.yaml.snakeyaml.emitter.Emitter.indent, org.yaml.snakeyaml.emitter.Emitter.bestIndent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expectNode(boolean arg0, boolean arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 106
        // Строковые константы: "&", "expected NodeEvent, but got "
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.expectAlias, org.yaml.snakeyaml.emitter.Emitter.processAnchor, org.yaml.snakeyaml.emitter.Emitter.processTag, org.yaml.snakeyaml.emitter.Emitter.expectScalar, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.rootContext, org.yaml.snakeyaml.emitter.Emitter.mappingContext, org.yaml.snakeyaml.emitter.Emitter.simpleKeyContext, org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.flowLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expectAlias() throws java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: "Alias must be provided", "*"
        // Вызовы методов: org.yaml.snakeyaml.emitter.EmitterException.<init>, org.yaml.snakeyaml.emitter.Emitter.processAnchor, org.yaml.snakeyaml.util.ArrayStack.pop
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.states, org.yaml.snakeyaml.emitter.Emitter.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expectScalar() throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.increaseIndent, org.yaml.snakeyaml.emitter.Emitter.processScalar, org.yaml.snakeyaml.util.ArrayStack.pop
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.indents, org.yaml.snakeyaml.emitter.Emitter.indent, org.yaml.snakeyaml.emitter.Emitter.states, org.yaml.snakeyaml.emitter.Emitter.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expectFlowSequence() throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "["
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.writeIndicator, org.yaml.snakeyaml.emitter.Emitter.increaseIndent, java.lang.Boolean.booleanValue, org.yaml.snakeyaml.emitter.Emitter.writeIndent, org.yaml.snakeyaml.emitter.Emitter$ExpectFirstFlowSequenceItem.<init>
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.flowLevel, org.yaml.snakeyaml.emitter.Emitter.prettyFlow, org.yaml.snakeyaml.emitter.Emitter.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expectFlowMapping() throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "{"
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.writeIndicator, org.yaml.snakeyaml.emitter.Emitter.increaseIndent, java.lang.Boolean.booleanValue, org.yaml.snakeyaml.emitter.Emitter.writeIndent, org.yaml.snakeyaml.emitter.Emitter$ExpectFirstFlowMappingKey.<init>
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.flowLevel, org.yaml.snakeyaml.emitter.Emitter.prettyFlow, org.yaml.snakeyaml.emitter.Emitter.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expectBlockSequence() throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.increaseIndent, org.yaml.snakeyaml.emitter.Emitter$ExpectFirstBlockSequenceItem.<init>
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.mappingContext, org.yaml.snakeyaml.emitter.Emitter.indention, org.yaml.snakeyaml.emitter.Emitter.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void expectBlockMapping() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.increaseIndent, org.yaml.snakeyaml.emitter.Emitter$ExpectFirstBlockMappingKey.<init>
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isFoldedOrLiteral(org.yaml.snakeyaml.events.Event arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: org.yaml.snakeyaml.events.Event.is, org.yaml.snakeyaml.events.ScalarEvent.getScalarStyle
        // Доступ к полям: org.yaml.snakeyaml.events.Event$ID.Scalar, org.yaml.snakeyaml.DumperOptions$ScalarStyle.FOLDED, org.yaml.snakeyaml.DumperOptions$ScalarStyle.LITERAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkEmptySequence() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Queue.isEmpty, java.util.Queue.peek
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkEmptyMapping() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Queue.isEmpty, java.util.Queue.peek
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkEmptyDocument() {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Queue.isEmpty, java.util.Queue.peek, org.yaml.snakeyaml.events.ScalarEvent.getAnchor, org.yaml.snakeyaml.events.ScalarEvent.getTag, org.yaml.snakeyaml.events.ScalarEvent.getImplicit
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.events
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkSimpleKey() {
        // Байткод инструкций: 128
        // Вызовы методов: org.yaml.snakeyaml.events.NodeEvent.getAnchor, org.yaml.snakeyaml.emitter.Emitter.prepareAnchor, java.lang.String.length, org.yaml.snakeyaml.events.ScalarEvent.getTag, org.yaml.snakeyaml.events.CollectionStartEvent.getTag и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.preparedAnchor, org.yaml.snakeyaml.emitter.Emitter.preparedTag, org.yaml.snakeyaml.emitter.Emitter.analysis, org.yaml.snakeyaml.emitter.Emitter.maxSimpleKeyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void processAnchor(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: org.yaml.snakeyaml.events.NodeEvent.getAnchor, org.yaml.snakeyaml.emitter.Emitter.prepareAnchor, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.preparedAnchor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processTag() throws java.io.IOException {
        // Байткод инструкций: 113
        // Строковые константы: "!", "tag is not specified"
        // Вызовы методов: org.yaml.snakeyaml.events.ScalarEvent.getTag, org.yaml.snakeyaml.emitter.Emitter.chooseScalarStyle, java.lang.Boolean.booleanValue, org.yaml.snakeyaml.events.ScalarEvent.getImplicit, org.yaml.snakeyaml.events.ImplicitTuple.canOmitTagInPlainScalar и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.style, org.yaml.snakeyaml.emitter.Emitter.canonical, org.yaml.snakeyaml.emitter.Emitter.preparedTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.yaml.snakeyaml.DumperOptions$ScalarStyle chooseScalarStyle() {
        // Байткод инструкций: 119
        // Вызовы методов: org.yaml.snakeyaml.events.ScalarEvent.getValue, org.yaml.snakeyaml.emitter.Emitter.analyzeScalar, org.yaml.snakeyaml.events.ScalarEvent.isPlain, org.yaml.snakeyaml.events.ScalarEvent.getScalarStyle, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.analysis, org.yaml.snakeyaml.DumperOptions$ScalarStyle.DOUBLE_QUOTED, org.yaml.snakeyaml.emitter.Emitter.canonical, org.yaml.snakeyaml.emitter.Emitter.simpleKeyContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void processScalar() throws java.io.IOException {
        // Байткод инструкций: 104
        // Строковые константы: "Unexpected style: "
        // Вызовы методов: org.yaml.snakeyaml.events.ScalarEvent.getValue, org.yaml.snakeyaml.emitter.Emitter.analyzeScalar, org.yaml.snakeyaml.emitter.Emitter.chooseScalarStyle, org.yaml.snakeyaml.emitter.ScalarAnalysis.getScalar, org.yaml.snakeyaml.emitter.Emitter.writePlain и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event, org.yaml.snakeyaml.emitter.Emitter.analysis, org.yaml.snakeyaml.emitter.Emitter.style, org.yaml.snakeyaml.emitter.Emitter.simpleKeyContext, org.yaml.snakeyaml.emitter.Emitter.splitLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String prepareVersion(org.yaml.snakeyaml.DumperOptions$Version arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "unsupported YAML version: "
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions$Version.major, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.yaml.snakeyaml.emitter.EmitterException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String prepareTagHandle(java.lang.String arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "tag handle must not be empty", "tag handle must start and end ...", "!" и еще 1
        // Вызовы методов: java.lang.String.length, org.yaml.snakeyaml.emitter.EmitterException.<init>, java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.HANDLE_FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String prepareTagPrefix(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "tag prefix must not be empty"
        // Вызовы методов: java.lang.String.length, org.yaml.snakeyaml.emitter.EmitterException.<init>, java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String prepareTag(java.lang.String arg0) {
        // Байткод инструкций: 103
        // Строковые константы: "tag must not be empty", "!", "!" и еще 3
        // Вызовы методов: java.lang.String.length, org.yaml.snakeyaml.emitter.EmitterException.<init>, java.lang.String.equals, java.util.Map.keySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.tagPrefixes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String prepareAnchor(java.lang.String arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "anchor must not be empty", "Invalid character '", "' in the anchor: " и еще 1
        // Вызовы методов: java.lang.String.length, org.yaml.snakeyaml.emitter.EmitterException.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.INVALID_ANCHOR, org.yaml.snakeyaml.emitter.Emitter.SPACES_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.emitter.ScalarAnalysis analyzeScalar(java.lang.String arg0) {
        // Байткод инструкций: 392
        // Строковые константы: "---", "...", "#,[]{}&*!|>'"%@`" и еще 1
        // Числовые константы: 55295, 57344, 65533, 65536, 1114111
        // Вызовы методов: java.lang.String.length, org.yaml.snakeyaml.emitter.ScalarAnalysis.<init>, java.lang.String.startsWith, java.lang.String.codePointAt, org.yaml.snakeyaml.scanner.Constant.has и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.Constant.LINEBR, org.yaml.snakeyaml.emitter.Emitter.allowUnicode, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void flushStream() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Writer.flush
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeStreamStart() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeStreamEnd() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.flushStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeIndicator(java.lang.String arg0, boolean arg1, boolean arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 46
        // Вызовы методов: java.io.Writer.write, java.lang.String.length
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.whitespace, org.yaml.snakeyaml.emitter.Emitter.column, org.yaml.snakeyaml.emitter.Emitter.stream, org.yaml.snakeyaml.emitter.Emitter.SPACE, org.yaml.snakeyaml.emitter.Emitter.indention
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeIndent() throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Integer.intValue, org.yaml.snakeyaml.emitter.Emitter.writeLineBreak, org.yaml.snakeyaml.emitter.Emitter.writeWhitespace
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.indent, org.yaml.snakeyaml.emitter.Emitter.indention, org.yaml.snakeyaml.emitter.Emitter.column, org.yaml.snakeyaml.emitter.Emitter.whitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeWhitespace(int arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.whitespace, org.yaml.snakeyaml.emitter.Emitter.column, org.yaml.snakeyaml.emitter.Emitter.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeLineBreak(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.whitespace, org.yaml.snakeyaml.emitter.Emitter.indention, org.yaml.snakeyaml.emitter.Emitter.column, org.yaml.snakeyaml.emitter.Emitter.stream, org.yaml.snakeyaml.emitter.Emitter.bestLineBreak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeVersionDirective(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Строковые константы: "%YAML "
        // Вызовы методов: java.io.Writer.write, org.yaml.snakeyaml.emitter.Emitter.writeLineBreak
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeTagDirective(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: "%TAG "
        // Вызовы методов: java.io.Writer.write, org.yaml.snakeyaml.emitter.Emitter.writeLineBreak
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.stream, org.yaml.snakeyaml.emitter.Emitter.SPACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeSingleQuoted(java.lang.String arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 213
        // Строковые константы: "'", "  '", "''" и еще 1
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.writeIndicator, java.lang.String.length, java.lang.String.charAt, org.yaml.snakeyaml.emitter.Emitter.writeIndent, java.io.Writer.write и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.column, org.yaml.snakeyaml.emitter.Emitter.bestWidth, org.yaml.snakeyaml.emitter.Emitter.stream, org.yaml.snakeyaml.scanner.Constant.LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeDoubleQuoted(java.lang.String arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 355
        // Строковые константы: """, ""\????", "\" и еще 12
        // Числовые константы: 55296, 56319
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.writeIndicator, java.lang.String.length, java.lang.String.charAt, java.lang.Character.valueOf, java.lang.Character.charValue и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.column, org.yaml.snakeyaml.emitter.Emitter.stream, org.yaml.snakeyaml.emitter.Emitter.ESCAPE_REPLACEMENTS, org.yaml.snakeyaml.emitter.Emitter.allowUnicode, org.yaml.snakeyaml.emitter.Emitter.bestWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean writeCommentLines(java.util.List arg0) throws java.io.IOException {
        // Байткод инструкций: 88
        // Строковые константы: "#", "#"
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.yaml.snakeyaml.comments.CommentLine.getCommentType, org.yaml.snakeyaml.emitter.Emitter.writeIndicator и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.emitComments, org.yaml.snakeyaml.comments.CommentType.BLANK_LINE, org.yaml.snakeyaml.comments.CommentType.IN_LINE, org.yaml.snakeyaml.emitter.Emitter.column, org.yaml.snakeyaml.emitter.Emitter.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeBlockComment() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.comments.CommentEventsCollector.isEmpty, org.yaml.snakeyaml.emitter.Emitter.writeIndent, org.yaml.snakeyaml.comments.CommentEventsCollector.consume, org.yaml.snakeyaml.emitter.Emitter.writeCommentLines
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.blockCommentsCollector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean writeInlineComments() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.comments.CommentEventsCollector.consume, org.yaml.snakeyaml.emitter.Emitter.writeCommentLines
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.inlineCommentsCollector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String determineBlockHints(java.lang.String arg0) {
        // Байткод инструкций: 56
        // Строковые константы: " ", "-", "+"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.charAt, org.yaml.snakeyaml.scanner.Constant.has, java.lang.StringBuilder.append, java.lang.String.length и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.Constant.LINEBR, org.yaml.snakeyaml.emitter.Emitter.bestIndent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void writeFolded(java.lang.String arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 237
        // Строковые константы: ">", "  "
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.determineBlockHints, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.yaml.snakeyaml.emitter.Emitter.writeIndicator и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.openEnded, org.yaml.snakeyaml.scanner.Constant.LINEBR, org.yaml.snakeyaml.emitter.Emitter.column, org.yaml.snakeyaml.emitter.Emitter.bestWidth, org.yaml.snakeyaml.emitter.Emitter.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeLiteral(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 151
        // Строковые константы: "|"
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.determineBlockHints, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.yaml.snakeyaml.emitter.Emitter.writeIndicator и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.openEnded, org.yaml.snakeyaml.scanner.Constant.LINEBR, org.yaml.snakeyaml.emitter.Emitter.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writePlain(java.lang.String arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 212
        // Строковые константы: "  "
        // Вызовы методов: java.lang.String.length, java.io.Writer.write, java.lang.String.charAt, org.yaml.snakeyaml.emitter.Emitter.writeIndent, org.yaml.snakeyaml.scanner.Constant.hasNo и другие...
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.rootContext, org.yaml.snakeyaml.emitter.Emitter.openEnded, org.yaml.snakeyaml.emitter.Emitter.whitespace, org.yaml.snakeyaml.emitter.Emitter.column, org.yaml.snakeyaml.emitter.Emitter.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.yaml.snakeyaml.events.Event access$100(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.emitter.EmitterState access$202(org.yaml.snakeyaml.emitter.Emitter arg0, org.yaml.snakeyaml.emitter.EmitterState arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$400(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.openEnded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String access$500(org.yaml.snakeyaml.emitter.Emitter arg0, org.yaml.snakeyaml.DumperOptions$Version arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.prepareVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$602(org.yaml.snakeyaml.emitter.Emitter arg0, java.util.Map arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.tagPrefixes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$700() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.DEFAULT_TAG_PREFIXES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map access$600(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.tagPrefixes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$800(org.yaml.snakeyaml.emitter.Emitter arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.prepareTagHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$900(org.yaml.snakeyaml.emitter.Emitter arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.prepareTagPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Boolean access$1000(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.canonical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$1100(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.checkEmptyDocument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static org.yaml.snakeyaml.comments.CommentEventsCollector access$1400(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.blockCommentsCollector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$1500(org.yaml.snakeyaml.emitter.Emitter arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.writeBlockComment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.yaml.snakeyaml.events.Event access$102(org.yaml.snakeyaml.emitter.Emitter arg0, org.yaml.snakeyaml.events.Event arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.util.ArrayStack access$1700(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$1800(org.yaml.snakeyaml.emitter.Emitter arg0, boolean arg1, boolean arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.expectNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Integer access$2002(org.yaml.snakeyaml.emitter.Emitter arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.util.ArrayStack access$2100(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.indents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$2210(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.flowLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static org.yaml.snakeyaml.comments.CommentEventsCollector access$2300(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.inlineCommentsCollector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$2400(org.yaml.snakeyaml.emitter.Emitter arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.writeInlineComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$2500(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.column
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$2600(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.bestWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$2700(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.splitLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Boolean access$2800(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.prettyFlow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$3100(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.checkSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$3600(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.indentWithIndicator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$3700(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.indicatorIndent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$3800(org.yaml.snakeyaml.emitter.Emitter arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.writeWhitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Integer access$2000(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$3900(org.yaml.snakeyaml.emitter.Emitter arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.increaseIndent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.yaml.snakeyaml.emitter.ScalarAnalysis access$4002(org.yaml.snakeyaml.emitter.Emitter arg0, org.yaml.snakeyaml.emitter.ScalarAnalysis arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.analysis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.emitter.ScalarAnalysis access$4100(org.yaml.snakeyaml.emitter.Emitter arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.analyzeScalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.yaml.snakeyaml.emitter.ScalarAnalysis access$4000(org.yaml.snakeyaml.emitter.Emitter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.emitter.Emitter.analysis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$4500(org.yaml.snakeyaml.emitter.Emitter arg0, org.yaml.snakeyaml.events.Event arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.isFoldedOrLiteral
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
