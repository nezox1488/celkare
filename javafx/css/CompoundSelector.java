package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/CompoundSelector.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class CompoundSelector extends javafx.css.Selector {

    // ========== ПОЛЯ ==========
    private final java.util.List selectors;
    private final java.util.List relationships;
    private int hash;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public java.util.List getSelectors() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.CompoundSelector.selectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CompoundSelector(java.util.List arg0, java.util.List arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.css.Selector.<init>, java.util.Collections.unmodifiableList
        // Доступ к полям: javafx.css.CompoundSelector.hash, java.util.Collections.EMPTY_LIST, javafx.css.CompoundSelector.selectors, javafx.css.CompoundSelector.relationships
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private CompoundSelector() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.css.CompoundSelector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.css.Match createMatch() {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.javafx.css.PseudoClassState.<init>, java.util.List.size, java.util.List.get, javafx.css.Selector.createMatch, com.sun.javafx.css.PseudoClassState.addAll и другие...
        // Доступ к полям: javafx.css.CompoundSelector.selectors, javafx.css.Match.pseudoClasses, javafx.css.Match.idCount, javafx.css.Match.styleClassCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean applies(javafx.css.Styleable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.List.size, javafx.css.CompoundSelector.applies
        // Доступ к полям: javafx.css.CompoundSelector.selectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean applies(javafx.css.Styleable arg0, java.util.Set[] arg1, int arg2) {
        // Байткод инструкций: 80
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.List.size, javafx.css.CompoundSelector.applies, java.util.Set.addAll и другие...
        // Доступ к полям: javafx.css.CompoundSelector.$assertionsDisabled, javafx.css.CompoundSelector.selectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean applies(javafx.css.Styleable arg0, int arg1, java.util.Set[] arg2, int arg3) {
        // Байткод инструкций: 81
        // Вызовы методов: java.util.List.get, javafx.css.SimpleSelector.applies, javafx.css.Styleable.getStyleableParent, javafx.css.CompoundSelector.applies и другие...
        // Доступ к полям: javafx.css.CompoundSelector.selectors, javafx.css.CompoundSelector.relationships, com.sun.javafx.css.Combinator.CHILD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean stateMatches(javafx.css.Styleable arg0, java.util.Set arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.size, javafx.css.CompoundSelector.stateMatches
        // Доступ к полям: javafx.css.CompoundSelector.selectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean stateMatches(javafx.css.Styleable arg0, java.util.Set arg1, int arg2) {
        // Байткод инструкций: 100
        // Вызовы методов: java.util.List.get, javafx.css.SimpleSelector.stateMatches, javafx.css.Styleable.getStyleableParent, javafx.css.SimpleSelector.applies, javafx.css.Styleable.getPseudoClassStates и другие...
        // Доступ к полям: javafx.css.CompoundSelector.selectors, javafx.css.CompoundSelector.relationships, com.sun.javafx.css.Combinator.CHILD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 59
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.css.SimpleSelector.hashCode, com.sun.javafx.css.Combinator.hashCode и другие...
        // Доступ к полям: javafx.css.CompoundSelector.hash, javafx.css.CompoundSelector.selectors, javafx.css.CompoundSelector.relationships
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: java.lang.Object.getClass, java.util.List.size, java.util.List.get, javafx.css.SimpleSelector.equals, com.sun.javafx.css.Combinator.equals и другие...
        // Доступ к полям: javafx.css.CompoundSelector.selectors, javafx.css.CompoundSelector.relationships
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.List.get, java.lang.StringBuilder.append, java.util.List.size, java.lang.StringBuilder.toString
        // Доступ к полям: javafx.css.CompoundSelector.selectors, javafx.css.CompoundSelector.relationships
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void writeBinary(java.io.DataOutputStream arg0, javafx.css.StyleConverter$StringStore arg1) throws java.io.IOException {
        // Байткод инструкций: 53
        // Вызовы методов: javafx.css.Selector.writeBinary, java.util.List.size, java.io.DataOutputStream.writeShort, java.util.List.get, javafx.css.SimpleSelector.writeBinary и другие...
        // Доступ к полям: javafx.css.CompoundSelector.selectors, javafx.css.CompoundSelector.relationships
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.css.CompoundSelector readBinary(int arg0, java.io.DataInputStream arg1, java.lang.String[] arg2) throws java.io.IOException {
        // Байткод инструкций: 83
        // Вызовы методов: java.io.DataInputStream.readShort, java.util.ArrayList.<init>, javafx.css.Selector.readBinary, java.util.List.add, java.io.DataInputStream.readByte и другие...
        // Доступ к полям: com.sun.javafx.css.Combinator.CHILD, com.sun.javafx.css.Combinator.DESCENDANT, javafx.css.CompoundSelector.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
