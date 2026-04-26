package org.yaml.snakeyaml.scanner;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/scanner/ScannerImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ScannerImpl implements org.yaml.snakeyaml.scanner.Scanner {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern NOT_HEXA;
    public static final java.util.Map ESCAPE_REPLACEMENTS;
    public static final java.util.Map ESCAPE_CODES;
    private final org.yaml.snakeyaml.reader.StreamReader reader;
    private boolean done;
    private int flowLevel;
    private java.util.List tokens;
    private org.yaml.snakeyaml.tokens.Token lastToken;
    private int tokensTaken;
    private int indent;
    private org.yaml.snakeyaml.util.ArrayStack indents;
    private boolean parseComments;
    private boolean allowSimpleKey;
    private java.util.Map possibleSimpleKeys;

    // ========== МЕТОДЫ ==========

    public ScannerImpl(org.yaml.snakeyaml.reader.StreamReader arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, org.yaml.snakeyaml.util.ArrayStack.<init>, java.util.LinkedHashMap.<init>, org.yaml.snakeyaml.scanner.ScannerImpl.fetchStreamStart
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.done, org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.tokensTaken, org.yaml.snakeyaml.scanner.ScannerImpl.indent, org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.yaml.snakeyaml.scanner.ScannerImpl setParseComments(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.parseComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isParseComments() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.parseComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean checkToken(org.yaml.snakeyaml.tokens.Token$ID[] arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.needMoreTokens, org.yaml.snakeyaml.scanner.ScannerImpl.fetchMoreTokens, java.util.List.isEmpty, java.util.List.get, org.yaml.snakeyaml.tokens.Token.getTokenId
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.tokens.Token peekToken() {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.needMoreTokens, org.yaml.snakeyaml.scanner.ScannerImpl.fetchMoreTokens, java.util.List.get
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.tokens.Token getToken() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.tokensTaken, org.yaml.snakeyaml.scanner.ScannerImpl.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addToken(org.yaml.snakeyaml.tokens.Token arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.List.add
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.lastToken, org.yaml.snakeyaml.scanner.ScannerImpl.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addToken(int arg0, org.yaml.snakeyaml.tokens.Token arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.List.size, java.util.List.add
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.tokens, org.yaml.snakeyaml.scanner.ScannerImpl.lastToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addAllTokens(java.util.List arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.List.size, java.util.List.get, java.util.List.addAll
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.lastToken, org.yaml.snakeyaml.scanner.ScannerImpl.tokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean needMoreTokens() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.List.isEmpty, org.yaml.snakeyaml.scanner.ScannerImpl.stalePossibleSimpleKeys, org.yaml.snakeyaml.scanner.ScannerImpl.nextPossibleSimpleKey
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.done, org.yaml.snakeyaml.scanner.ScannerImpl.tokens, org.yaml.snakeyaml.scanner.ScannerImpl.tokensTaken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void fetchMoreTokens() {
        // Байткод инструкций: 197
        // Строковые константы: "\", "(TAB)", "found character '%s' that cann..." и еще 1
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.scanToNextToken, org.yaml.snakeyaml.scanner.ScannerImpl.stalePossibleSimpleKeys, org.yaml.snakeyaml.reader.StreamReader.getColumn, org.yaml.snakeyaml.scanner.ScannerImpl.unwindIndent, org.yaml.snakeyaml.reader.StreamReader.peek и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.ESCAPE_REPLACEMENTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int nextPossibleSimpleKey() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.isEmpty, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.next, org.yaml.snakeyaml.scanner.SimpleKey.getTokenNumber
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.possibleSimpleKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void stalePossibleSimpleKeys() {
        // Байткод инструкций: 53
        // Строковые константы: "while scanning a simple key", "could not find expected ':'"
        // Вызовы методов: java.util.Map.isEmpty, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.possibleSimpleKeys, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void savePossibleSimpleKey() {
        // Байткод инструкций: 68
        // Строковые константы: "A simple key is required only ..."
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getColumn, org.yaml.snakeyaml.error.YAMLException.<init>, org.yaml.snakeyaml.scanner.ScannerImpl.removePossibleSimpleKey, java.util.List.size, org.yaml.snakeyaml.reader.StreamReader.getIndex и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.indent, org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.tokensTaken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removePossibleSimpleKey() {
        // Байткод инструкций: 26
        // Строковые константы: "while scanning a simple key", "could not find expected ':'"
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove, org.yaml.snakeyaml.scanner.SimpleKey.isRequired, org.yaml.snakeyaml.scanner.SimpleKey.getMark, org.yaml.snakeyaml.reader.StreamReader.getMark
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.possibleSimpleKeys, org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void unwindIndent(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.util.ArrayStack.pop, java.lang.Integer.intValue, org.yaml.snakeyaml.tokens.BlockEndToken.<init>, org.yaml.snakeyaml.scanner.ScannerImpl.addToken
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.indent, org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.ScannerImpl.indents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean addIndent(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Integer.valueOf, org.yaml.snakeyaml.util.ArrayStack.push
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.indent, org.yaml.snakeyaml.scanner.ScannerImpl.indents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void fetchStreamStart() {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.tokens.StreamStartToken.<init>, org.yaml.snakeyaml.scanner.ScannerImpl.addToken
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchStreamEnd() {
        // Байткод инструкций: 28
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.unwindIndent, org.yaml.snakeyaml.scanner.ScannerImpl.removePossibleSimpleKey, java.util.Map.clear, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.tokens.StreamEndToken.<init>
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.possibleSimpleKeys, org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.ScannerImpl.done
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchDirective() {
        // Байткод инструкций: 15
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.unwindIndent, org.yaml.snakeyaml.scanner.ScannerImpl.removePossibleSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.scanDirective, org.yaml.snakeyaml.scanner.ScannerImpl.addAllTokens
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchDocumentStart() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchDocumentIndicator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchDocumentEnd() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchDocumentIndicator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchDocumentIndicator(boolean arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.unwindIndent, org.yaml.snakeyaml.scanner.ScannerImpl.removePossibleSimpleKey, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.tokens.DocumentStartToken.<init>
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchFlowSequenceStart() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchFlowCollectionStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchFlowMappingStart() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchFlowCollectionStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchFlowCollectionStart(boolean arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.savePossibleSimpleKey, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.tokens.FlowMappingStartToken.<init>, org.yaml.snakeyaml.tokens.FlowSequenceStartToken.<init>
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchFlowSequenceEnd() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchFlowCollectionEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchFlowMappingEnd() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchFlowCollectionEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchFlowCollectionEnd(boolean arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.removePossibleSimpleKey, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.tokens.FlowMappingEndToken.<init>, org.yaml.snakeyaml.tokens.FlowSequenceEndToken.<init>
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchFlowEntry() {
        // Байткод инструкций: 26
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.removePossibleSimpleKey, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.tokens.FlowEntryToken.<init>, org.yaml.snakeyaml.scanner.ScannerImpl.addToken
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchBlockEntry() {
        // Байткод инструкций: 61
        // Строковые константы: "sequence entries are not allow..."
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.scanner.ScannerException.<init>, org.yaml.snakeyaml.reader.StreamReader.getColumn, org.yaml.snakeyaml.scanner.ScannerImpl.addIndent, org.yaml.snakeyaml.tokens.BlockSequenceStartToken.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchKey() {
        // Байткод инструкций: 68
        // Строковые константы: "mapping keys are not allowed h..."
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.scanner.ScannerException.<init>, org.yaml.snakeyaml.reader.StreamReader.getColumn, org.yaml.snakeyaml.scanner.ScannerImpl.addIndent, org.yaml.snakeyaml.tokens.BlockMappingStartToken.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchValue() {
        // Байткод инструкций: 124
        // Строковые константы: "mapping values are not allowed..."
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove, org.yaml.snakeyaml.scanner.SimpleKey.getTokenNumber, org.yaml.snakeyaml.scanner.SimpleKey.getMark, org.yaml.snakeyaml.tokens.KeyToken.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.possibleSimpleKeys, org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.tokensTaken, org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchAlias() {
        // Байткод инструкций: 13
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.savePossibleSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.scanAnchor, org.yaml.snakeyaml.scanner.ScannerImpl.addToken
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchAnchor() {
        // Байткод инструкций: 13
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.savePossibleSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.scanAnchor, org.yaml.snakeyaml.scanner.ScannerImpl.addToken
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchTag() {
        // Байткод инструкций: 12
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.savePossibleSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.scanTag, org.yaml.snakeyaml.scanner.ScannerImpl.addToken
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchLiteral() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchBlockScalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchFolded() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchBlockScalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchBlockScalar(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.removePossibleSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.scanBlockScalar, org.yaml.snakeyaml.scanner.ScannerImpl.addAllTokens
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchSingle() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchFlowScalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchDouble() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.fetchFlowScalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchFlowScalar(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.savePossibleSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.scanFlowScalar, org.yaml.snakeyaml.scanner.ScannerImpl.addToken
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fetchPlain() {
        // Байткод инструкций: 12
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.savePossibleSimpleKey, org.yaml.snakeyaml.scanner.ScannerImpl.scanPlain, org.yaml.snakeyaml.scanner.ScannerImpl.addToken
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean checkDirective() {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getColumn
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkDocumentStart() {
        // Байткод инструкций: 23
        // Строковые константы: "---"
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getColumn, org.yaml.snakeyaml.reader.StreamReader.prefix, java.lang.String.equals, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkDocumentEnd() {
        // Байткод инструкций: 23
        // Строковые константы: "..."
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getColumn, org.yaml.snakeyaml.reader.StreamReader.prefix, java.lang.String.equals, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkBlockEntry() {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has
        // Доступ к полям: org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkKey() {
        // Байткод инструкций: 13
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkValue() {
        // Байткод инструкций: 13
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean checkPlain() {
        // Байткод инструкций: 34
        // Строковые константы: "-?:,[]{}#&*!|>'"%@`", "?:"
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.hasNo, java.lang.String.indexOf
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void scanToNextToken() {
        // Байткод инструкций: 141
        // Числовые константы: 65279
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getIndex, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.getColumn и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.ScannerImpl.lastToken, org.yaml.snakeyaml.tokens.Token$ID.BlockEntry, org.yaml.snakeyaml.comments.CommentType.IN_LINE, org.yaml.snakeyaml.comments.CommentType.BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.yaml.snakeyaml.tokens.CommentToken scanComment(org.yaml.snakeyaml.comments.CommentType arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.hasNo, org.yaml.snakeyaml.reader.StreamReader.prefixForward
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_OR_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List scanDirective() {
        // Байткод инструкций: 90
        // Строковые константы: "YAML", "TAG"
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.scanner.ScannerImpl.scanDirectiveName, java.lang.String.equals, org.yaml.snakeyaml.scanner.ScannerImpl.scanYamlDirectiveValue и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_OR_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanDirectiveName(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 93
        // Строковые константы: "while scanning a directive", "expected alphabetic or numeric...", "(" и еще 5
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has, java.lang.Character.toChars, java.lang.String.valueOf, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.ALPHA, org.yaml.snakeyaml.scanner.Constant.NULL_BL_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List scanYamlDirectiveValue(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 108
        // Строковые константы: "while scanning a directive", "expected a digit or '.', but f...", "(" и еще 5
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.scanner.ScannerImpl.scanYamlDirectiveNumber, java.lang.Character.toChars, java.lang.String.valueOf и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_BL_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Integer scanYamlDirectiveNumber(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "while scanning a directive", "expected a digit, but found ", "(" и еще 1
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, java.lang.Character.isDigit, java.lang.Character.toChars, java.lang.String.valueOf, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List scanTagDirectiveValue(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.scanner.ScannerImpl.scanTagDirectiveHandle, org.yaml.snakeyaml.scanner.ScannerImpl.scanTagDirectivePrefix, java.util.ArrayList.<init>
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanTagDirectiveHandle(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "directive", "while scanning a directive", "expected ' ', but found " и еще 2
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.scanTagHandle, org.yaml.snakeyaml.reader.StreamReader.peek, java.lang.Character.toChars, java.lang.String.valueOf, java.lang.StringBuilder.<init>
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanTagDirectivePrefix(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "directive", "while scanning a directive", "expected ' ', but found " и еще 2
        // Вызовы методов: org.yaml.snakeyaml.scanner.ScannerImpl.scanTagUri, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.hasNo, java.lang.Character.toChars, java.lang.String.valueOf
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_BL_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.tokens.CommentToken scanDirectiveIgnoredLine(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "while scanning a directive", "expected a comment or a line b...", "(" и еще 1
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.scanner.ScannerImpl.scanComment, org.yaml.snakeyaml.scanner.ScannerImpl.scanLineBreak, java.lang.String.length и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.comments.CommentType.IN_LINE, org.yaml.snakeyaml.scanner.ScannerImpl.parseComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.tokens.Token scanAnchor(boolean arg0) {
        // Байткод инструкций: 152
        // Строковые константы: "alias", "anchor", ":,[]{}/.*&" и еще 9
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.scanner.Constant.hasNo, java.lang.Character.toChars и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.tokens.Token scanTag() {
        // Байткод инструкций: 174
        // Строковые константы: "tag", "while scanning a tag", "expected '>', but found '" и еще 10
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.scanner.ScannerImpl.scanTagUri, java.lang.Character.toChars и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.Constant.NULL_BL_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List scanBlockScalar(char arg0) {
        // Байткод инструкций: 257
        // Строковые константы: "", " 	", "\n" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.scanner.ScannerImpl.scanBlockScalarIndicators, org.yaml.snakeyaml.scanner.ScannerImpl$Chomping.getIncrement и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.ScannerImpl.indent, org.yaml.snakeyaml.scanner.Constant.NULL_OR_LINEBR, org.yaml.snakeyaml.scanner.ScannerImpl.parseComments, org.yaml.snakeyaml.comments.CommentType.BLANK_LINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.scanner.ScannerImpl$Chomping scanBlockScalarIndicators(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 153
        // Строковые константы: "while scanning a block scalar", "expected indentation indicator...", "while scanning a block scalar" и еще 5
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, java.lang.Character.isDigit, java.lang.Character.toChars, java.lang.String.valueOf и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, java.lang.Boolean.TRUE, java.lang.Boolean.FALSE, org.yaml.snakeyaml.scanner.Constant.NULL_BL_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.tokens.CommentToken scanBlockScalarIgnoredLine(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "while scanning a block scalar", "expected a comment or a line b...", "(" и еще 1
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.scanner.ScannerImpl.scanComment, org.yaml.snakeyaml.scanner.ScannerImpl.scanLineBreak, java.lang.String.length и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.comments.CommentType.IN_LINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object[] scanBlockScalarIndentation() {
        // Байткод инструкций: 65
        // Строковые константы: " "
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has, org.yaml.snakeyaml.scanner.ScannerImpl.scanLineBreak и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object[] scanBlockScalarBreaks(int arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.getColumn, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.tokens.Token scanFlowScalar(char arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.scanner.ScannerImpl.scanFlowScalarNonSpaces и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanFlowScalarNonSpaces(boolean arg0, org.yaml.snakeyaml.error.Mark arg1) {
        // Байткод инструкций: 229
        // Строковые константы: "'"\", "'", ""\" и еще 7
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.hasNo, org.yaml.snakeyaml.reader.StreamReader.prefixForward, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.ScannerImpl.ESCAPE_REPLACEMENTS, org.yaml.snakeyaml.scanner.ScannerImpl.ESCAPE_CODES, org.yaml.snakeyaml.scanner.ScannerImpl.NOT_HEXA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanFlowScalarSpaces(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 82
        // Строковые константы: " 	", "while scanning a quoted scalar", "found unexpected end of stream" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.reader.StreamReader.peek, java.lang.String.indexOf, org.yaml.snakeyaml.reader.StreamReader.prefixForward, org.yaml.snakeyaml.reader.StreamReader.getMark и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanFlowScalarBreaks(org.yaml.snakeyaml.error.Mark arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "---", "...", "while scanning a quoted scalar" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.reader.StreamReader.prefix, java.lang.String.equals, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.yaml.snakeyaml.tokens.Token scanPlain() {
        // Байткод инструкций: 124
        // Строковые константы: "", ",[]{}", "" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.reader.StreamReader.getMark, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has, java.lang.String.indexOf и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.ScannerImpl.indent, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean atEndOfPlain() {
        // Байткод инструкций: 110
        // Числовые константы: 65279
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.getColumn, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.Constant.LINEBR, org.yaml.snakeyaml.scanner.ScannerImpl.flowLevel, org.yaml.snakeyaml.scanner.ScannerImpl.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String scanPlainSpaces() {
        // Байткод инструкций: 143
        // Строковые константы: "---", "...", "" и еще 6
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.prefixForward, org.yaml.snakeyaml.scanner.ScannerImpl.scanLineBreak, java.lang.String.length, org.yaml.snakeyaml.reader.StreamReader.prefix и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.ScannerImpl.allowSimpleKey, org.yaml.snakeyaml.scanner.Constant.NULL_BL_T_LINEBR, org.yaml.snakeyaml.scanner.ScannerImpl.parseComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanTagHandle(java.lang.String arg0, org.yaml.snakeyaml.error.Mark arg1) {
        // Байткод инструкций: 116
        // Строковые константы: "while scanning a ", "expected '!', but found ", "(" и еще 5
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, java.lang.Character.toChars, java.lang.String.valueOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanTagUri(java.lang.String arg0, org.yaml.snakeyaml.error.Mark arg1) {
        // Байткод инструкций: 97
        // Строковые константы: "while scanning a ", "expected URI, but found ", "(" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.scanner.Constant.has, org.yaml.snakeyaml.reader.StreamReader.prefixForward, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader, org.yaml.snakeyaml.scanner.Constant.URI_CHARS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanUriEscapes(java.lang.String arg0, org.yaml.snakeyaml.error.Mark arg1) {
        // Байткод инструкций: 142
        // Строковые константы: "while scanning a ", "expected URI escape sequence o...", "(" и еще 5
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.getMark, java.nio.ByteBuffer.allocate, org.yaml.snakeyaml.reader.StreamReader.forward, org.yaml.snakeyaml.reader.StreamReader.prefix и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String scanLineBreak() {
        // Байткод инструкций: 53
        // Строковые константы: "\n", ""
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.peek, org.yaml.snakeyaml.reader.StreamReader.forward, java.lang.Character.toChars, java.lang.String.valueOf и другие...
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List makeTokenList(org.yaml.snakeyaml.tokens.Token[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add
        // Доступ к полям: org.yaml.snakeyaml.scanner.ScannerImpl.parseComments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
