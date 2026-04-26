package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/NonOptionArgumentSpec.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class NonOptionArgumentSpec extends joptsimple.AbstractOptionSpec {

    // ========== ПОЛЯ ==========
    static final java.lang.String NAME = "[arguments]";
    private joptsimple.ValueConverter converter;
    private java.lang.String argumentDescription;

    // ========== МЕТОДЫ ==========

    NonOptionArgumentSpec() {
        // Байткод инструкций: 4
        // Строковые константы: ""
        // Вызовы методов: joptsimple.NonOptionArgumentSpec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    NonOptionArgumentSpec(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "[arguments]", ""
        // Вызовы методов: java.util.Arrays.asList, joptsimple.AbstractOptionSpec.<init>
        // Доступ к полям: joptsimple.NonOptionArgumentSpec.argumentDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public joptsimple.NonOptionArgumentSpec ofType(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: joptsimple.internal.Reflection.findConverter
        // Доступ к полям: joptsimple.NonOptionArgumentSpec.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final joptsimple.NonOptionArgumentSpec withValuesConvertedBy(joptsimple.ValueConverter arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "illegal null converter"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: joptsimple.NonOptionArgumentSpec.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public joptsimple.NonOptionArgumentSpec describedAs(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: joptsimple.NonOptionArgumentSpec.argumentDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.Object convert(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: joptsimple.NonOptionArgumentSpec.convertWith
        // Доступ к полям: joptsimple.NonOptionArgumentSpec.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void handleOption(joptsimple.OptionParser arg0, joptsimple.ArgumentList arg1, joptsimple.OptionSet arg2, java.lang.String arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: joptsimple.OptionSet.addWithArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List defaultValues() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRequired() {
        // Байткод инструкций: 2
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
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String argumentDescription() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.NonOptionArgumentSpec.argumentDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String argumentTypeIndicator() {
        // Байткод инструкций: 5
        // Вызовы методов: joptsimple.NonOptionArgumentSpec.argumentTypeIndicatorFrom
        // Доступ к полям: joptsimple.NonOptionArgumentSpec.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean representsNonOptions() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
