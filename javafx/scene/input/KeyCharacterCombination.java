package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/KeyCharacterCombination.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class KeyCharacterCombination extends javafx.scene.input.KeyCombination {

    // ========== ПОЛЯ ==========
    private java.lang.String character;

    // ========== МЕТОДЫ ==========

    public final java.lang.String getCharacter() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyCharacterCombination.character
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public KeyCharacterCombination(java.lang.String arg0, javafx.scene.input.KeyCombination$ModifierValue arg1, javafx.scene.input.KeyCombination$ModifierValue arg2, javafx.scene.input.KeyCombination$ModifierValue arg3, javafx.scene.input.KeyCombination$ModifierValue arg4, javafx.scene.input.KeyCombination$ModifierValue arg5) {
        // Байткод инструкций: 16
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.input.KeyCombination.<init>, javafx.scene.input.KeyCharacterCombination.validateKeyCharacter
        // Доступ к полям: javafx.scene.input.KeyCharacterCombination.character
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KeyCharacterCombination(java.lang.String arg0, javafx.scene.input.KeyCombination$Modifier[] arg1) {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.input.KeyCombination.<init>, javafx.scene.input.KeyCharacterCombination.validateKeyCharacter
        // Доступ к полям: javafx.scene.input.KeyCharacterCombination.character
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.input.KeyEvent.getCode, javafx.scene.input.KeyCode.getCode, com.sun.javafx.tk.Toolkit.getToolkit, javafx.scene.input.KeyCharacterCombination.getCharacter, com.sun.javafx.tk.Toolkit.getKeyCodeForChar
        // Доступ к полям: javafx.scene.input.KeyCode.UNDEFINED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 30
        // Строковые константы: "+", "'", "\'"
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.input.KeyCombination.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.length, java.lang.String.replace
        // Доступ к полям: javafx.scene.input.KeyCharacterCombination.character
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayText() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.input.KeyCombination.getDisplayText, java.lang.StringBuilder.append, javafx.scene.input.KeyCharacterCombination.getCharacter, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.input.KeyCharacterCombination.getCharacter, java.lang.String.equals, javafx.scene.input.KeyCombination.equals
        // Доступ к полям: javafx.scene.input.KeyCharacterCombination.character
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.input.KeyCombination.hashCode, java.lang.String.hashCode
        // Доступ к полям: javafx.scene.input.KeyCharacterCombination.character
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void validateKeyCharacter(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Key character must not be null..."
        // Вызовы методов: java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
