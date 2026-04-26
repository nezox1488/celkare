package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/CssLexer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class CssLexer {

    // ========== ПОЛЯ ==========
    static final int STRING = 10;
    static final int IDENT = 11;
    static final int FUNCTION = 12;
    static final int NUMBER = 13;
    static final int CM = 14;
    static final int EMS = 15;
    static final int EXS = 16;
    static final int IN = 17;
    static final int MM = 18;
    static final int PC = 19;
    static final int PT = 20;
    static final int PX = 21;
    static final int PERCENTAGE = 22;
    static final int DEG = 23;
    static final int GRAD = 24;
    static final int RAD = 25;
    static final int TURN = 26;
    static final int GREATER = 27;
    static final int LBRACE = 28;
    static final int RBRACE = 29;
    static final int SEMI = 30;
    static final int COLON = 31;
    static final int SOLIDUS = 32;
    static final int STAR = 33;
    static final int LPAREN = 34;
    static final int RPAREN = 35;
    static final int COMMA = 36;
    static final int HASH = 37;
    static final int DOT = 38;
    static final int IMPORTANT_SYM = 39;
    static final int WS = 40;
    static final int NL = 41;
    static final int FONT_FACE = 42;
    static final int URL = 43;
    static final int IMPORT = 44;
    static final int SECONDS = 45;
    static final int MS = 46;
    static final int AT_KEYWORD = 47;
    private final com.sun.javafx.css.parser.Recognizer field60;
    private final com.sun.javafx.css.parser.Recognizer field61;
    private final com.sun.javafx.css.parser.Recognizer field99;
    private final com.sun.javafx.css.parser.Recognizer field100;
    private final com.sun.javafx.css.parser.Recognizer field68;
    private final com.sun.javafx.css.parser.Recognizer field48;
    private final com.sun.javafx.css.parser.Recognizer field101;
    private final com.sun.javafx.css.parser.Recognizer field80;
    private final com.sun.javafx.css.parser.Recognizer field102;
    private final com.sun.javafx.css.parser.Recognizer field200;
    private final com.sun.javafx.css.parser.Recognizer field196;
    private final com.sun.javafx.css.parser.Recognizer field65;
    private final com.sun.javafx.css.parser.Recognizer field47;
    private final com.sun.javafx.css.parser.Recognizer field49;
    private final com.sun.javafx.css.parser.Recognizer field201;
    private final com.sun.javafx.css.parser.Recognizer field202;
    private final com.sun.javafx.css.parser.Recognizer field203;
    private final com.sun.javafx.css.parser.Recognizer field70;
    private final com.sun.javafx.css.parser.Recognizer field71;
    private final com.sun.javafx.css.parser.Recognizer field66;
    private final com.sun.javafx.css.parser.Recognizer field204;
    private final com.sun.javafx.css.parser.Recognizer field67;
    private final com.sun.javafx.css.parser.Recognizer field205;
    private final com.sun.javafx.css.parser.Recognizer field189;
    private final com.sun.javafx.css.parser.Recognizer field190;
    private final com.sun.javafx.css.parser.Recognizer field191;
    private final com.sun.javafx.css.parser.Recognizer ALPHA;
    private final com.sun.javafx.css.parser.Recognizer NON_ASCII;
    private final com.sun.javafx.css.parser.Recognizer DOT_CHAR;
    private final com.sun.javafx.css.parser.Recognizer GREATER_CHAR;
    private final com.sun.javafx.css.parser.Recognizer LBRACE_CHAR;
    private final com.sun.javafx.css.parser.Recognizer RBRACE_CHAR;
    private final com.sun.javafx.css.parser.Recognizer SEMI_CHAR;
    private final com.sun.javafx.css.parser.Recognizer COLON_CHAR;
    private final com.sun.javafx.css.parser.Recognizer SOLIDUS_CHAR;
    private final com.sun.javafx.css.parser.Recognizer MINUS_CHAR;
    private final com.sun.javafx.css.parser.Recognizer PLUS_CHAR;
    private final com.sun.javafx.css.parser.Recognizer STAR_CHAR;
    private final com.sun.javafx.css.parser.Recognizer LPAREN_CHAR;
    private final com.sun.javafx.css.parser.Recognizer RPAREN_CHAR;
    private final com.sun.javafx.css.parser.Recognizer COMMA_CHAR;
    private final com.sun.javafx.css.parser.Recognizer UNDERSCORE_CHAR;
    private final com.sun.javafx.css.parser.Recognizer HASH_CHAR;
    private final com.sun.javafx.css.parser.Recognizer WS_CHARS;
    private final com.sun.javafx.css.parser.Recognizer NL_CHARS;
    private final com.sun.javafx.css.parser.Recognizer DIGIT;
    private final com.sun.javafx.css.parser.Recognizer HEX_DIGIT;
    final com.sun.javafx.css.parser.LexerState initState;
    final com.sun.javafx.css.parser.LexerState hashState;
    final com.sun.javafx.css.parser.LexerState minusState;
    final com.sun.javafx.css.parser.LexerState plusState;
    final com.sun.javafx.css.parser.LexerState dotState;
    final com.sun.javafx.css.parser.LexerState nmStartState;
    final com.sun.javafx.css.parser.LexerState nmCharState;
    final com.sun.javafx.css.parser.LexerState hashNameCharState;
    final com.sun.javafx.css.parser.LexerState lparenState;
    final com.sun.javafx.css.parser.LexerState leadingDigitsState;
    final com.sun.javafx.css.parser.LexerState decimalMarkState;
    final com.sun.javafx.css.parser.LexerState trailingDigitsState;
    final com.sun.javafx.css.parser.LexerState unitsState;
    private int pos;
    private int offset;
    private int line;
    private int lastc;
    private int field129;
    private boolean charNotConsumed;
    private java.io.Reader reader;
    private com.sun.javafx.css.parser.Token token;
    private final java.util.Map stateMap;
    private com.sun.javafx.css.parser.LexerState currentState;
    private final java.lang.StringBuilder text;

    // ========== МЕТОДЫ ==========

    private java.util.Map createStateMap() {
        // Байткод инструкций: 215
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put и другие...
        // Доступ к полям: javafx.css.CssLexer.initState, javafx.css.CssLexer.hashState, javafx.css.CssLexer.minusState, javafx.css.CssLexer.nmStartState, javafx.css.CssLexer.plusState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CssLexer() {
        // Байткод инструкций: 342
        // Строковые константы: "initState", "hashState", "minusState" и еще 9
        // Вызовы методов: java.lang.Object.<init>, javafx.css.CssLexer$1.<init>, com.sun.javafx.css.parser.LexerState.<init>, javafx.css.CssLexer$2.<init>, javafx.css.CssLexer$UnitsState.<init> и другие...
        // Доступ к полям: javafx.css.CssLexer.A, javafx.css.CssLexer.B, javafx.css.CssLexer.C, javafx.css.CssLexer.D, javafx.css.CssLexer.E
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setReader(java.io.Reader arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.css.CssLexer.readChar
        // Доступ к полям: javafx.css.CssLexer.reader, javafx.css.CssLexer.lastc, javafx.css.CssLexer.offset, javafx.css.CssLexer.pos, javafx.css.CssLexer.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.css.parser.Token scanImportant() throws java.io.IOException {
        // Байткод инструкций: 225
        // Строковые константы: "!important"
        // Вызовы методов: java.lang.StringBuilder.append, javafx.css.CssLexer.readChar, javafx.css.CssLexer.skipComment, javafx.css.CssLexer.skipEOL, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: javafx.css.CssLexer.I, javafx.css.CssLexer.M, javafx.css.CssLexer.P, javafx.css.CssLexer.O, javafx.css.CssLexer.R
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int consumeUrl() throws java.io.IOException {
        // Байткод инструкций: 306
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.delete, com.sun.javafx.css.parser.Recognizer.recognize, javafx.css.CssLexer.readChar, java.lang.StringBuilder.append и другие...
        // Доступ к полям: javafx.css.CssLexer.text, javafx.css.CssLexer.WS_CHARS, javafx.css.CssLexer.ch, javafx.css.CssLexer.NL_CHARS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void skipComment() throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.css.CssLexer.readChar
        // Доступ к полям: javafx.css.CssLexer.ch, javafx.css.CssLexer.pos, javafx.css.CssLexer.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void skipEOL() throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.css.CssLexer.readChar
        // Доступ к полям: javafx.css.CssLexer.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readChar() throws java.io.IOException {
        // Байткод инструкций: 42
        // Вызовы методов: java.io.Reader.read
        // Доступ к полям: javafx.css.CssLexer.reader, javafx.css.CssLexer.lastc, javafx.css.CssLexer.pos, javafx.css.CssLexer.offset, javafx.css.CssLexer.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.sun.javafx.css.parser.Token nextToken() {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, javafx.css.CssLexer.getToken, com.sun.javafx.css.parser.Token.equals, java.lang.StringBuilder.length, java.lang.StringBuilder.delete
        // Доступ к полям: javafx.css.CssLexer.token, com.sun.javafx.css.parser.Token.SKIP_TOKEN, javafx.css.CssLexer.text, javafx.css.CssLexer.initState, javafx.css.CssLexer.currentState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.parser.Token getToken() {
        // Байткод инструкций: 618
        // Строковые константы: "/", ">", "{" и еще 12
        // Вызовы методов: java.util.Map.get, com.sun.javafx.css.parser.LexerState.accepts, java.lang.StringBuilder.append, javafx.css.CssLexer.readChar, com.sun.javafx.css.parser.LexerState.getType и другие...
        // Доступ к полям: javafx.css.CssLexer.charNotConsumed, javafx.css.CssLexer.currentState, javafx.css.CssLexer.stateMap, javafx.css.CssLexer.ch, javafx.css.CssLexer.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$new$46(int arg0) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$45(int arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$44(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$43(int arg0) {
        // Байткод инструкций: 22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$42(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$41(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$40(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$39(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$38(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$37(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$36(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$35(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$34(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$33(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$32(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$31(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$30(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$29(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$28(int arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$27(int arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 65535
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$26(int arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$25(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$24(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$23(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$22(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$21(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$20(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$19(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$18(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$17(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$16(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$15(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$14(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$13(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$12(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$11(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$10(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$9(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$8(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$7(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$6(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$5(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$4(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$3(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$2(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$1(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$new$0(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
