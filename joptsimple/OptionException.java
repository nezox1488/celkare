package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/OptionException.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class OptionException extends java.lang.RuntimeException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -1;
    private final java.util.List options;

    // ========== МЕТОДЫ ==========

    protected OptionException(java.util.List arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.RuntimeException.<init>, java.util.ArrayList.<init>, java.util.List.addAll
        // Доступ к полям: joptsimple.OptionException.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected OptionException(java.util.Collection arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.RuntimeException.<init>, java.util.ArrayList.<init>, joptsimple.OptionException.specsToStrings, java.util.List.addAll
        // Доступ к полям: joptsimple.OptionException.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected OptionException(java.util.Collection arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.RuntimeException.<init>, java.util.ArrayList.<init>, joptsimple.OptionException.specsToStrings, java.util.List.addAll
        // Доступ к полям: joptsimple.OptionException.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List specsToStrings(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.ArrayList.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.OptionException.specToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String specToString(joptsimple.OptionSpec arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "/"
        // Вызовы методов: joptsimple.OptionSpec.options, java.util.ArrayList.<init>, joptsimple.internal.Strings.join
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List options() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: joptsimple.OptionException.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.String singleOptionString() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.List.get, joptsimple.OptionException.singleOptionString
        // Доступ к полям: joptsimple.OptionException.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.String singleOptionString(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final java.lang.String multipleOptionString() {
        // Байткод инструкций: 42
        // Строковые константы: "[", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.LinkedHashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: joptsimple.OptionException.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static joptsimple.OptionException unrecognizedOption(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: joptsimple.UnrecognizedOptionException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getMessage() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Locale.getDefault, joptsimple.OptionException.localizedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.lang.String localizedMessage(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.OptionException.formattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formattedMessage(java.util.Locale arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "joptsimple.ExceptionMessages", "message"
        // Вызовы методов: java.lang.Object.getClass, joptsimple.OptionException.messageArguments, joptsimple.internal.Messages.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.lang.Object[] messageArguments();

}
