package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/OptionSet.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class OptionSet {

    // ========== ПОЛЯ ==========
    private final java.util.List detectedSpecs;
    private final java.util.Map detectedOptions;
    private final java.util.Map optionsToArguments;
    private final java.util.Map recognizedSpecs;
    private final java.util.Map defaultValues;

    // ========== МЕТОДЫ ==========

    OptionSet(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.HashMap.<init>, java.util.IdentityHashMap.<init>, joptsimple.OptionSet.defaultValues
        // Доступ к полям: joptsimple.OptionSet.detectedSpecs, joptsimple.OptionSet.detectedOptions, joptsimple.OptionSet.optionsToArguments, joptsimple.OptionSet.defaultValues, joptsimple.OptionSet.recognizedSpecs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasOptions() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Map.size, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.next, joptsimple.AbstractOptionSpec.representsNonOptions
        // Доступ к полям: joptsimple.OptionSet.detectedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean has(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: joptsimple.OptionSet.detectedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean has(joptsimple.OptionSpec arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: joptsimple.OptionSet.optionsToArguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasArgument(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.get, joptsimple.OptionSet.hasArgument
        // Доступ к полям: joptsimple.OptionSet.detectedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasArgument(joptsimple.OptionSpec arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, java.util.List.isEmpty
        // Доступ к полям: joptsimple.OptionSet.optionsToArguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object valueOf(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, joptsimple.OptionSet.defaultValuesFor, java.util.List.isEmpty, java.util.List.get
        // Доступ к полям: joptsimple.OptionSet.detectedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object valueOf(joptsimple.OptionSpec arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Objects.requireNonNull, joptsimple.OptionSet.valuesOf, java.util.List.size, java.util.List.get, joptsimple.MultipleArgumentsForOptionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List valuesOf(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, joptsimple.OptionSet.defaultValuesFor, joptsimple.OptionSet.valuesOf
        // Доступ к полям: joptsimple.OptionSet.detectedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List valuesOf(joptsimple.OptionSpec arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.Map.get, java.util.List.isEmpty, joptsimple.OptionSet.defaultValueFor, java.util.ArrayList.<init>
        // Доступ к полям: joptsimple.OptionSet.optionsToArguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List specs() {
        // Байткод инструкций: 14
        // Строковые константы: "[arguments]"
        // Вызовы методов: java.util.Map.get, java.util.Collections.singletonList, java.util.List.removeAll, java.util.Collections.unmodifiableList
        // Доступ к полям: joptsimple.OptionSet.detectedSpecs, joptsimple.OptionSet.detectedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asMap() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: joptsimple.OptionSet.recognizedSpecs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List nonOptionArguments() {
        // Байткод инструкций: 10
        // Строковые константы: "[arguments]"
        // Вызовы методов: java.util.Map.get, joptsimple.OptionSet.valuesOf
        // Доступ к полям: joptsimple.OptionSet.detectedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void add(joptsimple.AbstractOptionSpec arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: joptsimple.OptionSet.addWithArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addWithArgument(joptsimple.AbstractOptionSpec arg0, java.lang.String arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.List.add, joptsimple.AbstractOptionSpec.options, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: joptsimple.OptionSet.detectedSpecs, joptsimple.OptionSet.detectedOptions, joptsimple.OptionSet.optionsToArguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals, java.util.HashMap.<init>, java.util.Map.equals
        // Доступ к полям: joptsimple.OptionSet.optionsToArguments, joptsimple.OptionSet.detectedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.hashCode
        // Доступ к полям: joptsimple.OptionSet.optionsToArguments, joptsimple.OptionSet.detectedOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.util.List defaultValuesFor(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, java.util.Collections.unmodifiableList, java.util.Collections.emptyList
        // Доступ к полям: joptsimple.OptionSet.defaultValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List defaultValueFor(joptsimple.OptionSpec arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: joptsimple.OptionSpec.options, java.util.List.iterator, java.util.Iterator.next, joptsimple.OptionSet.defaultValuesFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map defaultValues(java.util.Map arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
