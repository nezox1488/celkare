package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/ArgumentList.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ArgumentList {

    // ========== ПОЛЯ ==========
    private final java.lang.String[] arguments;
    private int currentIndex;

    // ========== МЕТОДЫ ==========

    ArgumentList(java.lang.String[] arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, [Ljava.lang.String;.clone
        // Доступ к полям: joptsimple.ArgumentList.arguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean hasMore() {
        // Байткод инструкций: 12
        // Доступ к полям: joptsimple.ArgumentList.currentIndex, joptsimple.ArgumentList.arguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.String next() {
        // Байткод инструкций: 11
        // Доступ к полям: joptsimple.ArgumentList.arguments, joptsimple.ArgumentList.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String peek() {
        // Байткод инструкций: 6
        // Доступ к полям: joptsimple.ArgumentList.arguments, joptsimple.ArgumentList.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void treatNextAsLongOption() {
        // Байткод инструкций: 28
        // Строковые константы: "--"
        // Вызовы методов: java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: joptsimple.ArgumentList.arguments, joptsimple.ArgumentList.currentIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
