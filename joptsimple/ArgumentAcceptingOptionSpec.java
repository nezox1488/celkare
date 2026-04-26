package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/ArgumentAcceptingOptionSpec.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class ArgumentAcceptingOptionSpec extends joptsimple.AbstractOptionSpec {

    // ========== ПОЛЯ ==========
    private static final char NIL_VALUE_SEPARATOR = 0;
    private final boolean argumentRequired;
    private final java.util.List defaultValues;
    private boolean optionRequired;
    private joptsimple.ValueConverter converter;
    private java.lang.String argumentDescription;
    private java.lang.String valueSeparator;

    // ========== МЕТОДЫ ==========

    ArgumentAcceptingOptionSpec(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 19
        // Строковые константы: ""
        // Вызовы методов: joptsimple.AbstractOptionSpec.<init>, java.util.ArrayList.<init>, java.lang.String.valueOf
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.defaultValues, joptsimple.ArgumentAcceptingOptionSpec.argumentDescription, joptsimple.ArgumentAcceptingOptionSpec.valueSeparator, joptsimple.ArgumentAcceptingOptionSpec.argumentRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ArgumentAcceptingOptionSpec(java.util.List arg0, boolean arg1, java.lang.String arg2) {
        // Байткод инструкций: 20
        // Строковые константы: ""
        // Вызовы методов: joptsimple.AbstractOptionSpec.<init>, java.util.ArrayList.<init>, java.lang.String.valueOf
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.defaultValues, joptsimple.ArgumentAcceptingOptionSpec.argumentDescription, joptsimple.ArgumentAcceptingOptionSpec.valueSeparator, joptsimple.ArgumentAcceptingOptionSpec.argumentRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final joptsimple.ArgumentAcceptingOptionSpec ofType(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: joptsimple.internal.Reflection.findConverter, joptsimple.ArgumentAcceptingOptionSpec.withValuesConvertedBy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final joptsimple.ArgumentAcceptingOptionSpec withValuesConvertedBy(joptsimple.ValueConverter arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "illegal null converter"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final joptsimple.ArgumentAcceptingOptionSpec describedAs(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.argumentDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final joptsimple.ArgumentAcceptingOptionSpec withValuesSeparatedBy(char arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "cannot use U+0000 as separator"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.valueOf
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.valueSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final joptsimple.ArgumentAcceptingOptionSpec withValuesSeparatedBy(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "cannot use U+0000 in separator"
        // Вызовы методов: java.lang.String.indexOf, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.valueSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final joptsimple.ArgumentAcceptingOptionSpec defaultsTo(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: joptsimple.ArgumentAcceptingOptionSpec.addDefaultValue, joptsimple.ArgumentAcceptingOptionSpec.defaultsTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public joptsimple.ArgumentAcceptingOptionSpec defaultsTo(java.lang.Object[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: joptsimple.ArgumentAcceptingOptionSpec.addDefaultValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public joptsimple.ArgumentAcceptingOptionSpec required() {
        // Байткод инструкций: 5
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.optionRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRequired() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.optionRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void addDefaultValue(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.List.add
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.defaultValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void handleOption(joptsimple.OptionParser arg0, joptsimple.ArgumentList arg1, joptsimple.OptionSet arg2, java.lang.String arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: joptsimple.internal.Strings.isNullOrEmpty, joptsimple.ArgumentAcceptingOptionSpec.detectOptionArgument, joptsimple.ArgumentAcceptingOptionSpec.addArguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addArguments(joptsimple.OptionSet arg0, java.lang.String arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.StringTokenizer.<init>, java.util.StringTokenizer.hasMoreTokens, joptsimple.OptionSet.addWithArgument, java.util.StringTokenizer.nextToken
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.valueSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void detectOptionArgument(joptsimple.OptionParser arg0, joptsimple.ArgumentList arg1, joptsimple.OptionSet arg2);

    protected final java.lang.Object convert(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: joptsimple.ArgumentAcceptingOptionSpec.convertWith
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean canConvertArgument(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.StringTokenizer.<init>, java.util.StringTokenizer.hasMoreTokens, java.util.StringTokenizer.nextToken, joptsimple.ArgumentAcceptingOptionSpec.convert
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.valueSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isArgumentOfNumberType() {
        // Байткод инструкций: 15
        // Вызовы методов: joptsimple.ValueConverter.valueType, java.lang.Class.isAssignableFrom
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean acceptsArguments() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean requiresArgument() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.argumentRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String argumentDescription() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.argumentDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String argumentTypeIndicator() {
        // Байткод инструкций: 5
        // Вызовы методов: joptsimple.ArgumentAcceptingOptionSpec.argumentTypeIndicatorFrom
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List defaultValues() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.defaultValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: joptsimple.AbstractOptionSpec.equals, joptsimple.ArgumentAcceptingOptionSpec.requiresArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 12
        // Вызовы методов: joptsimple.AbstractOptionSpec.hashCode
        // Доступ к полям: joptsimple.ArgumentAcceptingOptionSpec.argumentRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
