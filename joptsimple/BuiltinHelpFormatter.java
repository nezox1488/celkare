package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/BuiltinHelpFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BuiltinHelpFormatter implements joptsimple.HelpFormatter {

    // ========== ПОЛЯ ==========
    private final joptsimple.internal.Rows nonOptionRows;
    private final joptsimple.internal.Rows optionRows;

    // ========== МЕТОДЫ ==========

    BuiltinHelpFormatter() {
        // Байткод инструкций: 5
        // Вызовы методов: joptsimple.BuiltinHelpFormatter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BuiltinHelpFormatter(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, joptsimple.internal.Rows.<init>
        // Доступ к полям: joptsimple.BuiltinHelpFormatter.nonOptionRows, joptsimple.BuiltinHelpFormatter.optionRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String format(java.util.Map arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: joptsimple.internal.Rows.reset, joptsimple.BuiltinHelpFormatter$1.<init>, java.util.TreeSet.<init>, java.util.Map.values, java.util.Set.addAll
        // Доступ к полям: joptsimple.BuiltinHelpFormatter.optionRows, joptsimple.BuiltinHelpFormatter.nonOptionRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void addOptionRow(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Строковые константы: ""
        // Вызовы методов: joptsimple.BuiltinHelpFormatter.addOptionRow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addOptionRow(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: joptsimple.internal.Rows.add
        // Доступ к полям: joptsimple.BuiltinHelpFormatter.optionRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addNonOptionRow(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Строковые константы: ""
        // Вызовы методов: joptsimple.internal.Rows.add
        // Доступ к полям: joptsimple.BuiltinHelpFormatter.nonOptionRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fitRowsToWidth() {
        // Байткод инструкций: 7
        // Вызовы методов: joptsimple.internal.Rows.fitToWidth
        // Доступ к полям: joptsimple.BuiltinHelpFormatter.nonOptionRows, joptsimple.BuiltinHelpFormatter.optionRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String nonOptionOutput() {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.internal.Rows.render
        // Доступ к полям: joptsimple.BuiltinHelpFormatter.nonOptionRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String optionOutput() {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.internal.Rows.render
        // Доступ к полям: joptsimple.BuiltinHelpFormatter.optionRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String formattedHelpOutput() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.StringBuilder.<init>, joptsimple.BuiltinHelpFormatter.nonOptionOutput, joptsimple.internal.Strings.isNullOrEmpty, java.lang.StringBuilder.append, joptsimple.BuiltinHelpFormatter.optionOutput
        // Доступ к полям: joptsimple.internal.Strings.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void addRows(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "no.options.specified"
        // Вызовы методов: joptsimple.BuiltinHelpFormatter.addNonOptionsDescription, java.util.Collection.isEmpty, joptsimple.BuiltinHelpFormatter.message, joptsimple.BuiltinHelpFormatter.addOptionRow, joptsimple.BuiltinHelpFormatter.addHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addNonOptionsDescription(java.util.Collection arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "non.option.arguments.header"
        // Вызовы методов: joptsimple.BuiltinHelpFormatter.findAndRemoveNonOptionsSpec, joptsimple.BuiltinHelpFormatter.shouldShowNonOptionArgumentDisplay, joptsimple.BuiltinHelpFormatter.message, joptsimple.BuiltinHelpFormatter.addNonOptionRow, joptsimple.BuiltinHelpFormatter.createNonOptionArgumentsDisplay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean shouldShowNonOptionArgumentDisplay(joptsimple.OptionDescriptor arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: joptsimple.OptionDescriptor.description, joptsimple.internal.Strings.isNullOrEmpty, joptsimple.OptionDescriptor.argumentTypeIndicator, joptsimple.OptionDescriptor.argumentDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.String createNonOptionArgumentsDisplay(joptsimple.OptionDescriptor arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.<init>, joptsimple.BuiltinHelpFormatter.maybeAppendOptionInfo, joptsimple.BuiltinHelpFormatter.maybeAppendNonOptionsDescription, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void maybeAppendNonOptionsDescription(java.lang.StringBuilder arg0, joptsimple.OptionDescriptor arg1) {
        // Байткод инструкций: 19
        // Строковые константы: " -- ", ""
        // Вызовы методов: java.lang.StringBuilder.length, joptsimple.OptionDescriptor.description, joptsimple.internal.Strings.isNullOrEmpty, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected joptsimple.OptionDescriptor findAndRemoveNonOptionsSpec(java.util.Collection arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "no non-options argument spec"
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.OptionDescriptor.representsNonOptions, java.util.Iterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void addHeaders(java.util.Collection arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "option.header.with.required.in...", "description.header", "option.divider.with.required.i..." и еще 5
        // Вызовы методов: joptsimple.BuiltinHelpFormatter.hasRequiredOption, joptsimple.BuiltinHelpFormatter.message, joptsimple.BuiltinHelpFormatter.addOptionRow и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean hasRequiredOption(java.util.Collection arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.OptionDescriptor.isRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void addOptions(java.util.Collection arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.OptionDescriptor.representsNonOptions, joptsimple.BuiltinHelpFormatter.createOptionDisplay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String createOptionDisplay(joptsimple.OptionDescriptor arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "* ", "", ", "
        // Вызовы методов: joptsimple.OptionDescriptor.isRequired, java.lang.StringBuilder.<init>, joptsimple.OptionDescriptor.options, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String optionLeader(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "--"
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: joptsimple.ParserRules.HYPHEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void maybeAppendOptionInfo(java.lang.StringBuilder arg0, joptsimple.OptionDescriptor arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: joptsimple.BuiltinHelpFormatter.extractTypeIndicator, joptsimple.OptionDescriptor.argumentDescription, joptsimple.OptionDescriptor.acceptsArguments, joptsimple.internal.Strings.isNullOrEmpty, joptsimple.OptionDescriptor.representsNonOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String extractTypeIndicator(joptsimple.OptionDescriptor arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "String"
        // Вызовы методов: joptsimple.OptionDescriptor.argumentTypeIndicator, joptsimple.internal.Strings.isNullOrEmpty, java.lang.Class.getName, java.lang.String.equals, joptsimple.internal.Classes.shortNameOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void appendOptionHelp(java.lang.StringBuilder arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: joptsimple.BuiltinHelpFormatter.appendTypeIndicator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void appendTypeIndicator(java.lang.StringBuilder arg0, java.lang.String arg1, java.lang.String arg2, char arg3, char arg4) {
        // Байткод инструкций: 33
        // Строковые константы: ": "
        // Вызовы методов: java.lang.StringBuilder.append, joptsimple.internal.Strings.isNullOrEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String createDescriptionDisplay(joptsimple.OptionDescriptor arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "default.value.header"
        // Вызовы методов: joptsimple.OptionDescriptor.defaultValues, java.util.List.isEmpty, joptsimple.OptionDescriptor.description, joptsimple.BuiltinHelpFormatter.createDefaultValuesDisplay, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String createDefaultValuesDisplay(java.util.List arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String message(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Строковые константы: "joptsimple.HelpFormatterMessag..."
        // Вызовы методов: java.util.Locale.getDefault, joptsimple.internal.Messages.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
