package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/Selector.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Selector {

    // ========== ПОЛЯ ==========
    private javafx.css.Rule rule;
    private int ordinal;
    private static final int TYPE_SIMPLE = 1;
    private static final int TYPE_COMPOUND = 2;

    // ========== МЕТОДЫ ==========

    Selector() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.css.Selector.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.css.Selector getUniversalSelector() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.css.Selector$UniversalSelector.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setRule(javafx.css.Rule arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.css.Selector.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.css.Rule getRule() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Selector.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOrdinal(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.css.Selector.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOrdinal() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Selector.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract javafx.css.Match createMatch();

    public abstract boolean applies(javafx.css.Styleable arg0);

    public abstract boolean applies(javafx.css.Styleable arg0, java.util.Set[] arg1, int arg2);

    public abstract boolean stateMatches(javafx.css.Styleable arg0, java.util.Set arg1);

    protected void writeBinary(java.io.DataOutputStream arg0, javafx.css.StyleConverter$StringStore arg1) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.DataOutputStream.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.css.Selector readBinary(int arg0, java.io.DataInputStream arg1, java.lang.String[] arg2) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.DataInputStream.readByte, javafx.css.SimpleSelector.readBinary, javafx.css.CompoundSelector.readBinary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.css.Selector createSelector(java.lang.String arg0) {
        // Байткод инструкций: 254
        // Строковые константы: "", ":", "" и еще 3
        // Вызовы методов: java.lang.String.length, java.util.ArrayList.<init>, java.lang.String.charAt, java.lang.String.substring, java.util.List.add и другие...
        // Доступ к полям: com.sun.javafx.css.Combinator.DESCENDANT, com.sun.javafx.css.Combinator.CHILD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
