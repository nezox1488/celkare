package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/OptionParserState.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class OptionParserState {

    // ========== МЕТОДЫ ==========

    OptionParserState() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static joptsimple.OptionParserState noMoreOptions() {
        // Байткод инструкций: 4
        // Вызовы методов: joptsimple.OptionParserState$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static joptsimple.OptionParserState moreOptions(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: joptsimple.OptionParserState$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void handleArgument(joptsimple.OptionParser arg0, joptsimple.ArgumentList arg1, joptsimple.OptionSet arg2);

}
