package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/OptionParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class OptionParser implements joptsimple.OptionDeclarer {

    // ========== ПОЛЯ ==========
    private final joptsimple.internal.OptionNameMap recognizedOptions;
    private final java.util.ArrayList trainingOrder;
    private final java.util.Map requiredIf;
    private final java.util.Map requiredUnless;
    private final java.util.Map availableIf;
    private final java.util.Map availableUnless;
    private joptsimple.OptionParserState state;
    private boolean posixlyCorrect;
    private boolean allowsUnrecognizedOptions;
    private joptsimple.HelpFormatter helpFormatter;

    // ========== МЕТОДЫ ==========

    public OptionParser() {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.OptionParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OptionParser(boolean arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Object.<init>, joptsimple.BuiltinHelpFormatter.<init>, java.util.ArrayList.<init>, java.util.HashMap.<init>, joptsimple.OptionParserState.moreOptions и другие...
        // Доступ к полям: joptsimple.OptionParser.helpFormatter, joptsimple.OptionParser.trainingOrder, joptsimple.OptionParser.requiredIf, joptsimple.OptionParser.requiredUnless, joptsimple.OptionParser.availableIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OptionParser(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: joptsimple.OptionParser.<init>, joptsimple.OptionSpecTokenizer.<init>, joptsimple.OptionSpecTokenizer.configure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public joptsimple.OptionSpecBuilder accepts(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Collections.singletonList, joptsimple.OptionParser.acceptsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public joptsimple.OptionSpecBuilder accepts(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collections.singletonList, joptsimple.OptionParser.acceptsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public joptsimple.OptionSpecBuilder acceptsAll(java.util.List arg0) {
        // Байткод инструкций: 5
        // Строковые константы: ""
        // Вызовы методов: joptsimple.OptionParser.acceptsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public joptsimple.OptionSpecBuilder acceptsAll(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "need at least one option"
        // Вызовы методов: java.util.List.isEmpty, java.lang.IllegalArgumentException.<init>, joptsimple.ParserRules.ensureLegalOptions, joptsimple.OptionSpecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public joptsimple.NonOptionArgumentSpec nonOptions() {
        // Байткод инструкций: 9
        // Вызовы методов: joptsimple.NonOptionArgumentSpec.<init>, joptsimple.OptionParser.recognize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public joptsimple.NonOptionArgumentSpec nonOptions(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: joptsimple.NonOptionArgumentSpec.<init>, joptsimple.OptionParser.recognize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void posixlyCorrect(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: joptsimple.OptionParserState.moreOptions
        // Доступ к полям: joptsimple.OptionParser.posixlyCorrect, joptsimple.OptionParser.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean posixlyCorrect() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.OptionParser.posixlyCorrect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void allowsUnrecognizedOptions() {
        // Байткод инструкций: 4
        // Доступ к полям: joptsimple.OptionParser.allowsUnrecognizedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean doesAllowsUnrecognizedOptions() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.OptionParser.allowsUnrecognizedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void recognizeAlternativeLongOptions(boolean arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "W"
        // Вызовы методов: joptsimple.AlternativeLongOptionSpec.<init>, joptsimple.OptionParser.recognize, java.lang.String.valueOf, joptsimple.internal.OptionNameMap.remove
        // Доступ к полям: joptsimple.OptionParser.recognizedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void recognize(joptsimple.AbstractOptionSpec arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: joptsimple.AbstractOptionSpec.options, joptsimple.internal.OptionNameMap.putAll, java.util.ArrayList.add
        // Доступ к полям: joptsimple.OptionParser.recognizedOptions, joptsimple.OptionParser.trainingOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void printHelpOn(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.OutputStreamWriter.<init>, joptsimple.OptionParser.printHelpOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void printHelpOn(java.io.Writer arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: joptsimple.OptionParser._recognizedOptions, joptsimple.HelpFormatter.format, java.io.Writer.write, java.io.Writer.flush
        // Доступ к полям: joptsimple.OptionParser.helpFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void formatHelpWith(joptsimple.HelpFormatter arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: joptsimple.OptionParser.helpFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map recognizedOptions() {
        // Байткод инструкций: 6
        // Вызовы методов: joptsimple.OptionParser._recognizedOptions, java.util.LinkedHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map _recognizedOptions() {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.LinkedHashMap.<init>, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.AbstractOptionSpec.options
        // Доступ к полям: joptsimple.OptionParser.trainingOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public joptsimple.OptionSet parse(java.lang.String[] arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "[arguments]"
        // Вызовы методов: joptsimple.ArgumentList.<init>, joptsimple.internal.OptionNameMap.toJavaUtilMap, joptsimple.OptionSet.<init>, joptsimple.internal.OptionNameMap.get, joptsimple.OptionSet.add
        // Доступ к полям: joptsimple.OptionParser.recognizedOptions, joptsimple.OptionParser.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void mutuallyExclusive(joptsimple.OptionSpecBuilder[] arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: joptsimple.OptionSpecBuilder.availableUnless
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureRequiredOptions(joptsimple.OptionSet arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: joptsimple.OptionParser.missingRequiredOptions, joptsimple.OptionParser.isHelpOptionPresent, java.util.List.isEmpty, joptsimple.MissingRequiredOptionsException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureAllowedOptions(joptsimple.OptionSet arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: joptsimple.OptionParser.unavailableOptions, joptsimple.OptionParser.isHelpOptionPresent, java.util.List.isEmpty, joptsimple.UnavailableOptionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List missingRequiredOptions(joptsimple.OptionSet arg0) {
        // Байткод инструкций: 114
        // Вызовы методов: java.util.ArrayList.<init>, joptsimple.internal.OptionNameMap.toJavaUtilMap, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: joptsimple.OptionParser.recognizedOptions, joptsimple.OptionParser.requiredIf, joptsimple.OptionParser.requiredUnless
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List unavailableOptions(joptsimple.OptionSet arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: java.util.ArrayList.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: joptsimple.OptionParser.availableIf, joptsimple.OptionParser.availableUnless
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean optionsHasAnyOf(joptsimple.OptionSet arg0, java.util.Collection arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.OptionSet.has
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isHelpOptionPresent(joptsimple.OptionSet arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: joptsimple.internal.OptionNameMap.toJavaUtilMap, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: joptsimple.OptionParser.recognizedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void handleLongOptionToken(java.lang.String arg0, joptsimple.ArgumentList arg1, joptsimple.OptionSet arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: joptsimple.OptionParser.parseLongOptionWithArgument, joptsimple.OptionParser.isRecognized, joptsimple.OptionException.unrecognizedOption, joptsimple.OptionParser.specFor, joptsimple.AbstractOptionSpec.handleOption
        // Доступ к полям: joptsimple.util.KeyValuePair.key, joptsimple.util.KeyValuePair.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void handleShortOptionToken(java.lang.String arg0, joptsimple.ArgumentList arg1, joptsimple.OptionSet arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: joptsimple.OptionParser.parseShortOptionWithArgument, joptsimple.OptionParser.isRecognized, joptsimple.OptionParser.specFor, joptsimple.AbstractOptionSpec.handleOption, joptsimple.OptionParser.handleShortOptionCluster
        // Доступ к полям: joptsimple.util.KeyValuePair.key, joptsimple.util.KeyValuePair.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleShortOptionCluster(java.lang.String arg0, joptsimple.ArgumentList arg1, joptsimple.OptionSet arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: joptsimple.OptionParser.extractShortOptionsFrom, joptsimple.OptionParser.validateOptionCharacters, joptsimple.OptionParser.specFor, joptsimple.AbstractOptionSpec.acceptsArguments, java.lang.String.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void handleNonOptionArgument(java.lang.String arg0, joptsimple.ArgumentList arg1, joptsimple.OptionSet arg2) {
        // Байткод инструкций: 9
        // Строковые константы: "[arguments]"
        // Вызовы методов: joptsimple.OptionParser.specFor, joptsimple.AbstractOptionSpec.handleOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void noMoreOptions() {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.OptionParserState.noMoreOptions
        // Доступ к полям: joptsimple.OptionParser.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean looksLikeAnOption(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: joptsimple.ParserRules.isShortOptionToken, joptsimple.ParserRules.isLongOptionToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isRecognized(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: joptsimple.internal.OptionNameMap.contains
        // Доступ к полям: joptsimple.OptionParser.recognizedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void requiredIf(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: joptsimple.OptionParser.specFor, joptsimple.OptionParser.requiredIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void requiredIf(java.util.List arg0, joptsimple.OptionSpec arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: joptsimple.OptionParser.putDependentOption
        // Доступ к полям: joptsimple.OptionParser.requiredIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void requiredUnless(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: joptsimple.OptionParser.specFor, joptsimple.OptionParser.requiredUnless
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void requiredUnless(java.util.List arg0, joptsimple.OptionSpec arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: joptsimple.OptionParser.putDependentOption
        // Доступ к полям: joptsimple.OptionParser.requiredUnless
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void availableIf(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: joptsimple.OptionParser.specFor, joptsimple.OptionParser.availableIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void availableIf(java.util.List arg0, joptsimple.OptionSpec arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: joptsimple.OptionParser.putDependentOption
        // Доступ к полям: joptsimple.OptionParser.availableIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void availableUnless(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: joptsimple.OptionParser.specFor, joptsimple.OptionParser.availableUnless
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void availableUnless(java.util.List arg0, joptsimple.OptionSpec arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: joptsimple.OptionParser.putDependentOption
        // Доступ к полям: joptsimple.OptionParser.availableUnless
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void putDependentOption(java.util.List arg0, joptsimple.OptionSpec arg1, java.util.Map arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.OptionParser.specFor, joptsimple.UnconfiguredOptionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private joptsimple.AbstractOptionSpec specFor(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, joptsimple.OptionParser.specFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private joptsimple.AbstractOptionSpec specFor(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: joptsimple.internal.OptionNameMap.get
        // Доступ к полям: joptsimple.OptionParser.recognizedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void reset() {
        // Байткод инструкций: 6
        // Вызовы методов: joptsimple.OptionParserState.moreOptions
        // Доступ к полям: joptsimple.OptionParser.posixlyCorrect, joptsimple.OptionParser.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static char[] extractShortOptionsFrom(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.length, java.lang.String.getChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void validateOptionCharacters(char[] arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.String.valueOf, joptsimple.OptionParser.isRecognized, joptsimple.OptionException.unrecognizedOption, joptsimple.OptionParser.specFor, joptsimple.AbstractOptionSpec.acceptsArguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static joptsimple.util.KeyValuePair parseLongOptionWithArgument(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.substring, joptsimple.util.KeyValuePair.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static joptsimple.util.KeyValuePair parseShortOptionWithArgument(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.substring, joptsimple.util.KeyValuePair.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
