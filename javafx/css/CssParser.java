package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/CssParser.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class CssParser {

    // ========== ПОЛЯ ==========
    private java.lang.String stylesheetAsText;
    private java.lang.String sourceOfStylesheet;
    private javafx.css.Styleable sourceOfInlineStyle;
    private static final com.sun.javafx.logging.PlatformLogger LOGGER;
    private final java.util.Map properties;
    private static final com.sun.javafx.css.ParsedValueImpl ZERO_PERCENT;
    private static final com.sun.javafx.css.ParsedValueImpl FIFTY_PERCENT;
    private static final com.sun.javafx.css.ParsedValueImpl ONE_HUNDRED_PERCENT;
    private static final java.lang.String SPECIAL_REGION_URL_PREFIX = "SPECIAL-REGION-URL:";
    com.sun.javafx.css.parser.Token currentToken;
    private static java.util.Stack imports;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CssParser() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: javafx.css.CssParser.currentToken, javafx.css.CssParser.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setInputSource(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Доступ к полям: javafx.css.CssParser.stylesheetAsText, javafx.css.CssParser.sourceOfStylesheet, javafx.css.CssParser.sourceOfInlineStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setInputSource(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: javafx.css.CssParser.stylesheetAsText, javafx.css.CssParser.sourceOfStylesheet, javafx.css.CssParser.sourceOfInlineStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setInputSource(javafx.css.Styleable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.css.Styleable.getStyle
        // Доступ к полям: javafx.css.CssParser.stylesheetAsText, javafx.css.CssParser.sourceOfStylesheet, javafx.css.CssParser.sourceOfInlineStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.css.Stylesheet parse(java.lang.String arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.css.Stylesheet.<init>, java.lang.String.trim, java.lang.String.isEmpty, javafx.css.CssParser.setInputSource, java.lang.String.toCharArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.Stylesheet parse(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.css.Stylesheet.<init>, java.lang.String.trim, java.lang.String.isEmpty, javafx.css.CssParser.setInputSource, java.lang.String.toCharArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.Stylesheet parse(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 56
        // Вызовы методов: java.net.URL.toExternalForm, javafx.css.Stylesheet.<init>, javafx.css.CssParser.setInputSource, java.net.URL.openStream, java.io.InputStreamReader.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void parse(javafx.css.Stylesheet arg0, java.io.Reader arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.css.CssLexer.<init>, javafx.css.CssLexer.setReader, javafx.css.CssParser.parse, javafx.css.CssParser.reportException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.css.Stylesheet parseInlineStyle(javafx.css.Styleable arg0) {
        // Байткод инструкций: 110
        // Вызовы методов: javafx.css.Stylesheet.<init>, javafx.css.Styleable.getStyle, java.lang.String.trim, java.lang.String.isEmpty, javafx.css.CssParser.setInputSource и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.css.ParsedValue parseExpr(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 113
        // Вызовы методов: javafx.css.CssParser.setInputSource, java.lang.String.length, java.lang.String.toCharArray, java.lang.System.arraycopy, java.io.CharArrayReader.<init> и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.css.CssParser$ParseError createError(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.css.CssParser$ParseError$StylesheetParsingError.<init>, javafx.css.CssParser$ParseError$InlineStyleParsingError.<init>, javafx.css.CssParser$ParseError$StringParsingError.<init>
        // Доступ к полям: javafx.css.CssParser.sourceOfStylesheet, javafx.css.CssParser.sourceOfInlineStyle, javafx.css.CssParser.stylesheetAsText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void reportError(javafx.css.CssParser$ParseError arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.css.StyleManager.getErrors, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void error(javafx.css.CssParser$Term arg0, java.lang.String arg1) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.css.CssParser$ParseException.<init>, javafx.css.CssParser$ParseException.toString, javafx.css.CssParser.createError, javafx.css.CssParser.reportError
        // Доступ к полям: javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reportException(java.lang.Exception arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "Please report ", " at:", "\n	"
        // Вызовы методов: com.sun.javafx.logging.PlatformLogger.isLoggable, java.lang.Exception.getStackTrace, java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName и другие...
        // Доступ к полям: javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String formatDeprecatedMessage(javafx.css.CssParser$Term arg0, java.lang.String arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "Using deprecated syntax for ", " at ", "[" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.sun.javafx.css.parser.Token.getLine, com.sun.javafx.css.parser.Token.getOffset, java.lang.StringBuilder.toString
        // Доступ к полям: javafx.css.CssParser.sourceOfStylesheet, javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl colorValueOfString(java.lang.String arg0) {
        // Байткод инструкций: 102
        // Строковые константы: "#", "0x", "#"
        // Числовые константы: 15.0, 255.0
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.length, java.lang.String.substring, java.lang.Integer.parseInt, javafx.scene.paint.Color.web и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String stripQuotes(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.util.Utils.stripQuotes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double clamp(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private boolean isSize(com.sun.javafx.css.parser.Token arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javafx.css.Size size(com.sun.javafx.css.parser.Token arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 131
        // Строковые константы: "Expected '<number>'", "Expected '<number>'"
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.trim, java.lang.String.length, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.logging.PlatformLogger.isLoggable и другие...
        // Доступ к полям: javafx.css.SizeUnits.PX, javafx.css.SizeUnits.PERCENT, javafx.css.SizeUnits.EM, javafx.css.SizeUnits.EX, javafx.css.SizeUnits.CM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int numberOfTerms(javafx.css.CssParser$Term arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int numberOfLayers(javafx.css.CssParser$Term arg0) {
        // Байткод инструкций: 27
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser$Term.nextLayer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int numberOfArgs(javafx.css.CssParser$Term arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private javafx.css.CssParser$Term nextLayer(javafx.css.CssParser$Term arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser$Term.nextLayer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.css.ParsedValueImpl valueFor(java.lang.String arg0, javafx.css.CssParser$Term arg1, javafx.css.CssLexer arg2) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 496
        // Строковые константы: "inherit", "inherit", "null" и еще 40
        // Вызовы методов: java.lang.String.toLowerCase, java.util.Map.put, javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText и другие...
        // Доступ к полям: java.util.Locale.ROOT, javafx.css.CssParser.properties, javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parse(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 281
        // Строковые константы: "Parse error", "ladder", "linear" и еще 7
        // Числовые константы: 1.7976931348623157E308, Infinity
        // Вызовы методов: javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.size, com.sun.javafx.css.ParsedValueImpl.<init>, javafx.css.converter.SizeConverter.getInstance и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.nextInSeries, java.util.Locale.ROOT, javafx.css.SizeUnits.PX, javafx.css.CssParser.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseSize(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 48
        // Строковые константы: "Expected '<size>'"
        // Вызовы методов: javafx.css.CssParser.isSize, javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.size, com.sun.javafx.css.ParsedValueImpl.<init>
        // Доступ к полям: javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseColor(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 34
        // Строковые константы: "Expected '<color>'"
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.parse, javafx.css.CssParser.error
        // Доступ к полям: javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl rgb(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 294
        // Строковые константы: "rgb", "Expected 'rgb' or 'rgba'", "Expected '<number>' or '<perce..." и еще 7
        // Числовые константы: 255.0, 255.0, 255.0, 100.0, 100.0 и еще 1
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, java.lang.Double.parseDouble и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl hsb(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 196
        // Строковые константы: "hsb", "Expected 'hsb' or 'hsba'", "Expected '<number>'" и еще 6
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.size и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl derive(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 76
        // Строковые константы: "derive", "Expected 'derive'", "Expected '<color>'" и еще 1
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, javafx.css.CssParser.parseColor, javafx.css.CssParser.parseSize и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl ladder(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 176
        // Строковые константы: "ladder", "Expected 'ladder'", "ladder" и еще 5
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, com.sun.javafx.logging.PlatformLogger.isLoggable, javafx.css.CssParser.formatDeprecatedMessage и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING, javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser$Term.nextLayer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseLadder(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 82
        // Строковые константы: "ladder", "Expected 'ladder'", "Expected '<color>'" и еще 1
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, javafx.css.CssParser.parse, javafx.css.CssParser.parseColorStops и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl stop(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 72
        // Строковые константы: "(", "Expected '('", "Expected '<number>'" и еще 1
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.equals, javafx.css.CssParser.error, javafx.css.CssParser.parseSize, javafx.css.CssParser.parseColor и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl[] parseColorStops(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 309
        // Строковые константы: "Expected '<color-stop>'", "Parser unable to handle mixed ...", "Expected '<percent>' or '<leng..."
        // Числовые константы: 100.0
        // Вызовы методов: javafx.css.CssParser.error, java.util.Arrays.fill, javafx.css.CssParser.parseColor, javafx.css.CssParser.isSize, javafx.css.CssParser.size и другие...
        // Доступ к полям: javafx.css.CssParser$Term.nextArg, javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser$Term.token, javafx.css.SizeUnits.PERCENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl[] point(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 73
        // Строковые константы: "Expected '(<number>, <number>)...", "(", "Expected '('" и еще 2
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getText, java.lang.String.equalsIgnoreCase, javafx.css.CssParser.parseSize и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseFunction(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 170
        // Строковые константы: "Expected function name", "rgb", "hsb" и еще 9
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, javafx.css.CssParser.error, java.lang.String.regionMatches, javafx.css.CssParser.rgb, javafx.css.CssParser.hsb и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl blurType(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 83
        // Строковые константы: "Expected 'gaussian', 'one-pass...", "gaussian", "one-pass-box" и еще 3
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, javafx.css.CssParser.error, java.lang.String.toLowerCase и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, java.util.Locale.ROOT, javafx.scene.effect.BlurType.THREE_PASS_BOX, javafx.scene.effect.BlurType.GAUSSIAN, javafx.scene.effect.BlurType.ONE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl innershadow(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 151
        // Строковые константы: "innershadow", "Expected 'innershadow'", "Expected '<blur-type>'" и еще 5
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, javafx.css.CssParser.blurType, javafx.css.CssParser.parseColor и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl dropshadow(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 151
        // Строковые константы: "dropshadow", "Expected 'dropshadow'", "Expected '<blur-type>'" и еще 5
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, javafx.css.CssParser.blurType, javafx.css.CssParser.parseColor и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl cycleMethod(javafx.css.CssParser$Term arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "repeat", "reflect", "no-cycle"
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.toLowerCase, java.lang.String.equals, javafx.scene.paint.CycleMethod.name и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, java.util.Locale.ROOT, javafx.scene.paint.CycleMethod.REPEAT, javafx.scene.paint.CycleMethod.REFLECT, javafx.scene.paint.CycleMethod.NO_CYCLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl linearGradient(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 322
        // Строковые константы: "linear", "Expected 'linear'", "linear gradient" и еще 9
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.equalsIgnoreCase, javafx.css.CssParser.error, com.sun.javafx.logging.PlatformLogger.isLoggable, javafx.css.CssParser.formatDeprecatedMessage и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING, javafx.css.CssParser$Term.nextInSeries, javafx.scene.paint.CycleMethod.NO_CYCLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseLinearGradient(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 652
        // Строковые константы: "linear-gradient", "Expected 'linear-gradient'", "Expected 'from <point> to <poi..." и еще 25
        // Числовые константы: 100.0
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, java.lang.String.isEmpty, java.lang.String.equalsIgnoreCase и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser$Term.nextArg, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl radialGradient(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 467
        // Строковые константы: "radial", "Expected 'radial'", "radial gradient" и еще 22
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.equalsIgnoreCase, javafx.css.CssParser.error, com.sun.javafx.logging.PlatformLogger.isLoggable, javafx.css.CssParser.formatDeprecatedMessage и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING, javafx.css.CssParser$Term.nextInSeries, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseRadialGradient(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 412
        // Строковые константы: "radial-gradient", "Expected 'radial-gradient'", "Expected 'focus-angle <angle>'..." и еще 18
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, java.lang.String.isEmpty, java.lang.String.equalsIgnoreCase и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser$1.$SwitchMap$javafx$css$SizeUnits, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseImagePattern(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 248
        // Строковые константы: "image-pattern", "Expected 'image-pattern'", "Expected '<uri-string>'" и еще 6
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, java.lang.String.isEmpty, javafx.css.converter.StringConverter.getInstance и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseRepeatingImagePattern(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 81
        // Строковые константы: "repeating-image-pattern", "Expected 'repeating-image-patt...", "Expected '<uri-string>'"
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, java.lang.String.isEmpty, javafx.css.converter.StringConverter.getInstance и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parsePaintLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 49
        // Строковые константы: "Expected '<paint>'"
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, javafx.css.CssParser.error, javafx.css.CssParser.parse
        // Доступ к полям: javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl[] parseSize1to4(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.css.CssParser.parseSize и другие...
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseInsetsLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseSize1to4, javafx.css.converter.InsetsConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>, javafx.css.CssParser.nextLayer
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseInsetsLayer(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.css.CssParser.parseSize1to4, javafx.css.converter.InsetsConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>, javafx.css.CssParser.nextLayer
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseMarginsLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseSize1to4, com.sun.javafx.scene.layout.region.Margins$Converter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>, javafx.css.CssParser.nextLayer
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl[] parseSizeSeries(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 57
        // Строковые константы: "Parse error", "expected series of <size>"
        // Вызовы методов: javafx.css.CssParser.error, java.util.ArrayList.<init>, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.size, com.sun.javafx.css.ParsedValueImpl.<init> и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseCornerRadius(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 442
        // Строковые константы: "unexpected SOLIDUS", "expected [<length>|<percentage..."
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.error, javafx.css.Size.<init>, com.sun.javafx.css.ParsedValueImpl.<init> и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.nextInSeries, javafx.css.SizeUnits.PX, javafx.css.CssParser.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isPositionKeyWord(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "center", "top", "bottom" и еще 2
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBackgroundPosition(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 975
        // Строковые константы: "Expected '<bg-position>'", "top", "bottom" и еще 60
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, javafx.css.CssParser.error, java.lang.String.equals, javafx.css.CssParser.parseSize и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser.ZERO_PERCENT, javafx.css.CssParser.FIFTY_PERCENT, javafx.css.CssParser.ONE_HUNDRED_PERCENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBackgroundPositionLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseBackgroundPosition, javafx.css.CssParser.nextLayer, com.sun.javafx.scene.layout.region.LayeredBackgroundPositionConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl[] parseRepeatStyle(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 231
        // Строковые константы: "Expected '<repeat-style>'", "repeat-x", "repeat-y" и еще 15
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, javafx.css.CssParser.error, java.lang.String.toLowerCase и другие...
        // Доступ к полям: javafx.scene.layout.BackgroundRepeat.NO_REPEAT, javafx.css.CssParser$Term.token, java.util.Locale.ROOT, javafx.scene.layout.BackgroundRepeat.REPEAT, javafx.scene.layout.BackgroundRepeat.SPACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderImageRepeatStyleLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseRepeatStyle, javafx.css.CssParser.nextLayer, com.sun.javafx.scene.layout.region.RepeatStructConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBackgroundRepeatStyleLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseRepeatStyle, javafx.css.CssParser.nextLayer, com.sun.javafx.scene.layout.region.RepeatStructConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBackgroundSize(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 232
        // Строковые константы: "Expected '<bg-size>'", "auto", "cover" и еще 17
        // Вызовы методов: javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.toLowerCase, java.lang.String.equals и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, java.util.Locale.ROOT, javafx.css.CssParser.ONE_HUNDRED_PERCENT, javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBackgroundSizeLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseBackgroundSize, javafx.css.CssParser.nextLayer, com.sun.javafx.scene.layout.region.LayeredBackgroundSizeConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderPaint(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 71
        // Строковые константы: "Expected '<paint>'"
        // Вызовы методов: javafx.css.CssParser.error, javafx.css.CssParser.parse, com.sun.javafx.scene.layout.region.StrokeBorderPaintConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init> и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderPaintLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseBorderPaint, javafx.css.CssParser.nextLayer, com.sun.javafx.scene.layout.region.LayeredBorderPaintConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderStyleSeries(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 58
        // Вызовы методов: javafx.css.CssParser.parseBorderStyle, com.sun.javafx.scene.layout.region.BorderStrokeStyleSequenceConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init> и другие...
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderStyleLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseBorderStyleSeries, javafx.css.CssParser.nextLayer, com.sun.javafx.scene.layout.region.LayeredBorderStyleConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getKeyword(javafx.css.CssParser$Term arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, java.lang.String.toLowerCase
        // Доступ к полям: javafx.css.CssParser$Term.token, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderStyle(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 198
        // Строковые константы: "phase", "Expected '<size>'", "line-join" и еще 3
        // Вызовы методов: javafx.css.CssParser.dashStyle, javafx.css.CssParser.getKeyword, java.lang.String.equals, javafx.css.CssParser.isSize, javafx.css.CssParser.error и другие...
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.nextLayer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.css.ParsedValue dashStyle(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 39
        // Строковые константы: "Expected '<dash-style>'", "Expected '<dash-style>'"
        // Вызовы методов: javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.borderStyle, javafx.css.CssParser.segments
        // Доступ к полям: javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.css.ParsedValue borderStyle(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 122
        // Строковые константы: "Expected '<border-style>'", "none", "hidden" и еще 13
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, javafx.css.CssParser.error, java.lang.String.toLowerCase и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, java.util.Locale.ROOT, com.sun.javafx.scene.layout.region.BorderStyleConverter.NONE, com.sun.javafx.scene.layout.region.BorderStyleConverter.DOTTED, com.sun.javafx.scene.layout.region.BorderStyleConverter.DASHED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl segments(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 64
        // Строковые константы: "segments", "Expected 'segments'", "Expected '<size>'"
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, javafx.css.CssParser.numberOfArgs, javafx.css.CssParser.parseSize и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseStrokeType(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 29
        // Строковые константы: "centered", "inside", "outside"
        // Вызовы методов: javafx.css.CssParser.getKeyword, java.lang.String.equals, javafx.css.converter.EnumConverter.<init>, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl[] parseStrokeLineJoin(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 74
        // Строковые константы: "miter", "bevel", "round" и еще 1
        // Вызовы методов: javafx.css.CssParser.getKeyword, java.lang.String.equals, javafx.css.converter.EnumConverter.<init>, com.sun.javafx.css.ParsedValueImpl.<init>, javafx.css.CssParser.isSize и другие...
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseStrokeLineCap(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 29
        // Строковые константы: "square", "butt", "round"
        // Вызовы методов: javafx.css.CssParser.getKeyword, java.lang.String.equals, javafx.css.converter.EnumConverter.<init>, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderImageSlice(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 114
        // Строковые константы: "Expected '<size>'", "fill"
        // Вызовы методов: javafx.css.CssParser.isSize, javafx.css.CssParser.error, javafx.css.CssParser.parseSize, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, java.lang.Boolean.FALSE, javafx.css.CssParser$Term.nextInSeries, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderImageSliceLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseBorderImageSlice, javafx.css.CssParser.nextLayer, com.sun.javafx.scene.layout.region.SliceSequenceConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderImageWidth(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 85
        // Строковые константы: "Expected '<size>'"
        // Вызовы методов: javafx.css.CssParser.isSize, javafx.css.CssParser.error, javafx.css.CssParser.parseSize, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.scene.layout.region.BorderImageWidthConverter.getInstance и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseBorderImageWidthLayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseBorderImageWidth, javafx.css.CssParser.nextLayer, com.sun.javafx.scene.layout.region.BorderImageWidthsSequenceConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseRegion(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 69
        // Строковые константы: "region", "Expected 'region'", "Expected 'region("<styleclass-..." и еще 1
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.regionMatches, javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, java.lang.String.isEmpty и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, javafx.css.CssParser$Term.firstArg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseURI(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 55
        // Строковые константы: "Expected 'url("<uri-string>")'", "Expected 'url("<uri-string>")'"
        // Вызовы методов: javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, javafx.css.converter.StringConverter.getInstance и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseURILayers(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.css.CssParser.numberOfLayers, javafx.css.CssParser.parseURI, javafx.css.CssParser.nextLayer, javafx.css.converter.URLConverter$SequenceConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseFontSize(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 142
        // Строковые константы: "Expected '<font-size>'", "inherit", "xx-small" и еще 8
        // Числовые константы: -1.0, 100.0, 60.0, 75.0, 80.0 и еще 7
        // Вызовы методов: javafx.css.CssParser.isSize, javafx.css.CssParser.error, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.toLowerCase и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, java.util.Locale.ROOT, javafx.css.SizeUnits.PERCENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseFontStyle(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 79
        // Строковые константы: "Expected '<font-style>'", "normal", "italic" и еще 3
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, javafx.css.CssParser.error, java.lang.String.toLowerCase и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, java.util.Locale.ROOT, javafx.scene.text.FontPosture.REGULAR, javafx.scene.text.FontPosture.ITALIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseFontWeight(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 177
        // Строковые константы: "Expected '<font-weight>'", "inherit", "normal" и еще 13
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, javafx.css.CssParser.error, java.lang.String.toLowerCase, javafx.scene.text.FontWeight.name и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, java.util.Locale.ROOT, javafx.scene.text.FontWeight.NORMAL, javafx.scene.text.FontWeight.BOLD, javafx.scene.text.FontWeight.LIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseFontFamily(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 87
        // Строковые константы: "Expected '<font-family>'", "inherit", "inherit" и еще 5
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.isEmpty, javafx.css.CssParser.error, java.lang.String.toLowerCase и другие...
        // Доступ к полям: javafx.css.CssParser$Term.token, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.ParsedValueImpl parseFont(javafx.css.CssParser$Term arg0) throws javafx.css.CssParser$ParseException {
        // Байткод инструкций: 216
        // Строковые константы: "Expected '<font-family>'", "Expected '<size>'", "Expected '<size>'" и еще 5
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.error, javafx.css.CssParser.parseFontFamily, javafx.css.CssParser.isSize, javafx.css.CssParser.parseFontSize и другие...
        // Доступ к полям: javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser$Term.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.parser.Token nextToken(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.css.CssLexer.nextToken, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.logging.PlatformLogger.isLoggable, com.sun.javafx.css.parser.Token.toString, com.sun.javafx.logging.PlatformLogger.finest
        // Доступ к полям: javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void parse(javafx.css.Stylesheet arg0, javafx.css.CssLexer arg1) {
        // Байткод инструкций: 392
        // Строковые константы: "Expected IDENT", "font-face", "import" и еще 3
        // Вызовы методов: javafx.css.CssParser.nextToken, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser$ParseException.<init>, javafx.css.CssParser$ParseException.toString, javafx.css.CssParser.createError и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING, java.util.Locale.ROOT, javafx.css.CssParser.imports
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.css.FontFace fontFace(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 514
        // Строковые константы: "src", "Could not resolve @font-face u...", "format(" и еще 1
        // Вызовы методов: java.util.HashMap.<init>, java.util.ArrayList.<init>, javafx.css.CssParser.nextToken, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken, com.sun.javafx.css.FontFaceImpl$FontFaceSrcType.REFERENCE, javafx.css.CssParser.sourceOfStylesheet, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.css.Stylesheet handleImport(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 110
        // Строковые константы: "Could not import {0}"
        // Вызовы методов: javafx.css.CssParser.nextToken, com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, javafx.css.converter.StringConverter.getInstance, com.sun.javafx.css.ParsedValueImpl.<init> и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken, javafx.css.CssParser.sourceOfStylesheet, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List selectors(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.util.ArrayList.<init>, javafx.css.CssParser.selector, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.nextToken, java.util.List.add и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.css.Selector selector(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: javafx.css.CssParser.simpleSelector, javafx.css.CssParser.combinator, java.util.ArrayList.<init>, java.util.List.add, com.sun.javafx.css.parser.Token.getType и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.css.SimpleSelector simpleSelector(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 152
        // Строковые константы: "*", ""
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, javafx.css.CssParser.nextToken, java.util.ArrayList.<init>, java.util.List.add и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken, com.sun.javafx.css.parser.Token.INVALID_TOKEN, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String functionalPseudo(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.javafx.css.parser.Token.getText, java.lang.StringBuilder.<init>, javafx.css.CssParser.nextToken, com.sun.javafx.css.parser.Token.getType, java.lang.StringBuilder.append
        // Доступ к полям: javafx.css.CssParser.currentToken, com.sun.javafx.css.parser.Token.INVALID_TOKEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.css.Combinator combinator(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 54
        // Строковые константы: " "
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, java.lang.String.equals, javafx.css.CssLexer.nextToken, com.sun.javafx.logging.PlatformLogger.isLoggable и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken, com.sun.javafx.css.Combinator.DESCENDANT, com.sun.javafx.css.Combinator.CHILD, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List declarations(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: java.util.ArrayList.<init>, javafx.css.CssParser.declaration, java.util.List.add, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.nextToken и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.css.Declaration declaration(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 211
        // Строковые константы: "Expected COLON at [{0,number,#...", "{2} while parsing ''{3}'' at [..."
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, com.sun.javafx.css.parser.Token.getText, javafx.css.CssParser.nextToken, com.sun.javafx.css.parser.Token.getLine, com.sun.javafx.css.parser.Token.getOffset и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken, javafx.css.CssParser.LOGGER, com.sun.javafx.logging.PlatformLogger$Level.WARNING, javafx.css.CssParser$ParseException.tok, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.css.CssParser$Term expr(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: javafx.css.CssParser.term, com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser.skipExpr, javafx.css.CssParser.nextToken и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken, javafx.css.CssParser$Term.nextLayer, javafx.css.CssParser$Term.nextInSeries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void skipExpr(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.css.CssParser.nextToken, com.sun.javafx.css.parser.Token.getType
        // Доступ к полям: javafx.css.CssParser.currentToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.css.CssParser$Term term(javafx.css.CssLexer arg0) {
        // Байткод инструкций: 182
        // Строковые константы: "", "Unexpected token {0}{1}{0} at ...", "'"
        // Вызовы методов: com.sun.javafx.css.parser.Token.getType, javafx.css.CssParser$Term.<init>, javafx.css.CssParser.nextToken, javafx.css.CssParser.term, com.sun.javafx.css.parser.Token.getLine и другие...
        // Доступ к полям: javafx.css.CssParser.currentToken, javafx.css.CssParser$Term.firstArg, javafx.css.CssParser$Term.nextArg, javafx.css.CssParser$Term.nextInSeries, javafx.css.CssParser.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.collections.ObservableList errorsProperty() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.css.StyleManager.errorsProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
