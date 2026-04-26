package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/AbstractOptionSpec.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractOptionSpec implements joptsimple.OptionSpec, joptsimple.OptionDescriptor {

    // ========== ПОЛЯ ==========
    private final java.util.List options;
    private final java.lang.String description;
    private boolean forHelp;

    // ========== МЕТОДЫ ==========

    AbstractOptionSpec(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Строковые константы: ""
        // Вызовы методов: java.util.Collections.singletonList, joptsimple.AbstractOptionSpec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractOptionSpec(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, joptsimple.AbstractOptionSpec.arrangeOptions
        // Доступ к полям: joptsimple.AbstractOptionSpec.options, joptsimple.AbstractOptionSpec.description
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.List options() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: joptsimple.AbstractOptionSpec.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List values(joptsimple.OptionSet arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.OptionSet.valuesOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object value(joptsimple.OptionSet arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.OptionSet.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String description() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.AbstractOptionSpec.description
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final joptsimple.AbstractOptionSpec forHelp() {
        // Байткод инструкций: 5
        // Доступ к полям: joptsimple.AbstractOptionSpec.forHelp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isForHelp() {
        // Байткод инструкций: 3
        // Доступ к полям: joptsimple.AbstractOptionSpec.forHelp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean representsNonOptions() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract java.lang.Object convert(java.lang.String arg0);

    protected java.lang.Object convertWith(joptsimple.ValueConverter arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: joptsimple.internal.Reflection.convertWith, joptsimple.OptionArgumentConversionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String argumentTypeIndicatorFrom(joptsimple.ValueConverter arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: joptsimple.ValueConverter.valuePattern, joptsimple.ValueConverter.valueType, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void handleOption(joptsimple.OptionParser arg0, joptsimple.ArgumentList arg1, joptsimple.OptionSet arg2, java.lang.String arg3);

    private void arrangeOptions(java.util.List arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.util.List.size, java.util.List.addAll, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: joptsimple.AbstractOptionSpec.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.List.equals
        // Доступ к полям: joptsimple.AbstractOptionSpec.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.hashCode
        // Доступ к полям: joptsimple.AbstractOptionSpec.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: joptsimple.AbstractOptionSpec.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
