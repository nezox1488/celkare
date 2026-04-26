package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/KeyCodeCombination.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class KeyCodeCombination extends javafx.scene.input.KeyCombination {

    // ========== ПОЛЯ ==========
    private javafx.scene.input.KeyCode code;

    // ========== МЕТОДЫ ==========

    public final javafx.scene.input.KeyCode getCode() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyCodeCombination.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public KeyCodeCombination(javafx.scene.input.KeyCode arg0, javafx.scene.input.KeyCombination$ModifierValue arg1, javafx.scene.input.KeyCombination$ModifierValue arg2, javafx.scene.input.KeyCombination$ModifierValue arg3, javafx.scene.input.KeyCombination$ModifierValue arg4, javafx.scene.input.KeyCombination$ModifierValue arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.input.KeyCombination.<init>, javafx.scene.input.KeyCodeCombination.validateKeyCode
        // Доступ к полям: javafx.scene.input.KeyCodeCombination.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public KeyCodeCombination(javafx.scene.input.KeyCode arg0, javafx.scene.input.KeyCombination$Modifier[] arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.input.KeyCombination.<init>, javafx.scene.input.KeyCodeCombination.validateKeyCode
        // Доступ к полям: javafx.scene.input.KeyCodeCombination.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.input.KeyEvent.getCode, javafx.scene.input.KeyCodeCombination.getCode, javafx.scene.input.KeyCombination.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 24
        // Строковые константы: "+"
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.input.KeyCombination.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.length, javafx.scene.input.KeyCode.getName
        // Доступ к полям: javafx.scene.input.KeyCodeCombination.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayText() {
        // Байткод инструкций: 77
        // Строковые константы: "_"
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.input.KeyCombination.getDisplayText, java.lang.StringBuilder.append, java.lang.StringBuilder.length, javafx.scene.input.KeyCodeCombination.getSingleChar и другие...
        // Доступ к полям: javafx.scene.input.KeyCodeCombination.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.input.KeyCodeCombination.getCode, javafx.scene.input.KeyCombination.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.input.KeyCombination.hashCode, javafx.scene.input.KeyCode.hashCode
        // Доступ к полям: javafx.scene.input.KeyCodeCombination.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void validateKeyCode(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Key code must not be null!", "Key code must not match modifi...", "Key code must differ from unde..."
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.input.KeyCode.getName, javafx.scene.input.KeyCodeCombination.getModifier, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: javafx.scene.input.KeyCode.UNDEFINED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static char getSingleChar(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 169
        // Вызовы методов: javafx.scene.input.KeyCode.ordinal, com.sun.javafx.PlatformUtil.isMac и другие...
        // Доступ к полям: javafx.scene.input.KeyCodeCombination$1.$SwitchMap$javafx$scene$input$KeyCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}
