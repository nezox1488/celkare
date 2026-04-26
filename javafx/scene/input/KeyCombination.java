package javafx.scene.input;

// Декомпилировано с демаппингом из: javafx/scene/input/KeyCombination.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class KeyCombination {

    // ========== ПОЛЯ ==========
    public static final javafx.scene.input.KeyCombination$Modifier SHIFT_DOWN;
    public static final javafx.scene.input.KeyCombination$Modifier SHIFT_ANY;
    public static final javafx.scene.input.KeyCombination$Modifier CONTROL_DOWN;
    public static final javafx.scene.input.KeyCombination$Modifier CONTROL_ANY;
    public static final javafx.scene.input.KeyCombination$Modifier ALT_DOWN;
    public static final javafx.scene.input.KeyCombination$Modifier ALT_ANY;
    public static final javafx.scene.input.KeyCombination$Modifier META_DOWN;
    public static final javafx.scene.input.KeyCombination$Modifier META_ANY;
    public static final javafx.scene.input.KeyCombination$Modifier SHORTCUT_DOWN;
    public static final javafx.scene.input.KeyCombination$Modifier SHORTCUT_ANY;
    private static final javafx.scene.input.KeyCombination$Modifier[] POSSIBLE_MODIFIERS;
    public static final javafx.scene.input.KeyCombination NO_MATCH;
    private final javafx.scene.input.KeyCombination$ModifierValue shift;
    private final javafx.scene.input.KeyCombination$ModifierValue control;
    private final javafx.scene.input.KeyCombination$ModifierValue alt;
    private final javafx.scene.input.KeyCombination$ModifierValue meta;
    private final javafx.scene.input.KeyCombination$ModifierValue shortcut;

    // ========== МЕТОДЫ ==========

    public final javafx.scene.input.KeyCombination$ModifierValue getShift() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyCombination.shift
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.input.KeyCombination$ModifierValue getControl() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyCombination.control
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.input.KeyCombination$ModifierValue getAlt() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyCombination.alt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.input.KeyCombination$ModifierValue getMeta() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyCombination.meta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.input.KeyCombination$ModifierValue getShortcut() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.input.KeyCombination.shortcut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected KeyCombination(javafx.scene.input.KeyCombination$ModifierValue arg0, javafx.scene.input.KeyCombination$ModifierValue arg1, javafx.scene.input.KeyCombination$ModifierValue arg2, javafx.scene.input.KeyCombination$ModifierValue arg3, javafx.scene.input.KeyCombination$ModifierValue arg4) {
        // Байткод инструкций: 35
        // Строковые константы: "Modifier value must not be nul..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: javafx.scene.input.KeyCombination.shift, javafx.scene.input.KeyCombination.control, javafx.scene.input.KeyCombination.alt, javafx.scene.input.KeyCombination.meta, javafx.scene.input.KeyCombination.shortcut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected KeyCombination(javafx.scene.input.KeyCombination$Modifier[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.input.KeyCombination.getModifierValue, javafx.scene.input.KeyCombination.<init>
        // Доступ к полям: javafx.scene.input.KeyCode.SHIFT, javafx.scene.input.KeyCode.CONTROL, javafx.scene.input.KeyCode.ALT, javafx.scene.input.KeyCode.META, javafx.scene.input.KeyCode.SHORTCUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPlatformShortcutKey, javafx.scene.input.KeyEvent.isShiftDown, javafx.scene.input.KeyCombination.test, javafx.scene.input.KeyEvent.isControlDown
        // Доступ к полям: javafx.scene.input.KeyCode.SHIFT, javafx.scene.input.KeyCombination.shift, javafx.scene.input.KeyCombination.shortcut, javafx.scene.input.KeyCode.CONTROL, javafx.scene.input.KeyCombination.control
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.input.KeyCombination.addModifiersIntoString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayText() {
        // Байткод инструкций: 92
        // Строковые константы: "?", "?", "?" и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, com.sun.javafx.PlatformUtil.isMac, javafx.scene.input.KeyCombination.getControl, java.lang.StringBuilder.append, javafx.scene.input.KeyCombination.getAlt и другие...
        // Доступ к полям: javafx.scene.input.KeyCombination$ModifierValue.DOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: javafx.scene.input.KeyCombination.shift, javafx.scene.input.KeyCombination.control, javafx.scene.input.KeyCombination.alt, javafx.scene.input.KeyCombination.meta, javafx.scene.input.KeyCombination.shortcut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 44
        // Вызовы методов: javafx.scene.input.KeyCombination$ModifierValue.hashCode
        // Доступ к полям: javafx.scene.input.KeyCombination.shift, javafx.scene.input.KeyCombination.control, javafx.scene.input.KeyCombination.alt, javafx.scene.input.KeyCombination.meta, javafx.scene.input.KeyCombination.shortcut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.input.KeyCombination.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.input.KeyCombination valueOf(java.lang.String arg0) {
        // Байткод инструкций: 140
        // Строковые константы: "\'", "'"
        // Вызовы методов: java.util.ArrayList.<init>, javafx.scene.input.KeyCombination.splitName, java.lang.String.length, java.lang.String.charAt, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.input.KeyCombination keyCombination(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.input.KeyCombination.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addModifiersIntoString(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.input.KeyCombination.addModifierIntoString
        // Доступ к полям: javafx.scene.input.KeyCode.SHIFT, javafx.scene.input.KeyCombination.shift, javafx.scene.input.KeyCode.CONTROL, javafx.scene.input.KeyCombination.control, javafx.scene.input.KeyCode.ALT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addModifierIntoString(java.lang.StringBuilder arg0, javafx.scene.input.KeyCode arg1, javafx.scene.input.KeyCombination$ModifierValue arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "+", "Ignore "
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.append, javafx.scene.input.KeyCode.getName
        // Доступ к полям: javafx.scene.input.KeyCombination$ModifierValue.UP, javafx.scene.input.KeyCombination$ModifierValue.ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean test(javafx.scene.input.KeyCode arg0, javafx.scene.input.KeyCombination$ModifierValue arg1, javafx.scene.input.KeyCode arg2, javafx.scene.input.KeyCombination$ModifierValue arg3, boolean arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.input.KeyCombination.resolveModifierValue, javafx.scene.input.KeyCombination.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean test(javafx.scene.input.KeyCombination$ModifierValue arg0, boolean arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.input.KeyCombination$ModifierValue.ordinal
        // Доступ к полям: javafx.scene.input.KeyCombination$2.$SwitchMap$javafx$scene$input$KeyCombination$ModifierValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static javafx.scene.input.KeyCombination$ModifierValue resolveModifierValue(javafx.scene.input.KeyCombination$ModifierValue arg0, javafx.scene.input.KeyCombination$ModifierValue arg1) {
        // Байткод инструкций: 22
        // Доступ к полям: javafx.scene.input.KeyCombination$ModifierValue.DOWN, javafx.scene.input.KeyCombination$ModifierValue.ANY, javafx.scene.input.KeyCombination$ModifierValue.UP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javafx.scene.input.KeyCombination$Modifier getModifier(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.input.KeyCombination$Modifier.toString, java.lang.String.equals
        // Доступ к полям: javafx.scene.input.KeyCombination.POSSIBLE_MODIFIERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.input.KeyCombination$ModifierValue getModifierValue(javafx.scene.input.KeyCombination$Modifier[] arg0, javafx.scene.input.KeyCode arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "Modifier must not be null!", "Conflicting modifiers specifie...", "Duplicate modifiers specified!"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.input.KeyCombination$Modifier.getKey, javafx.scene.input.KeyCombination$Modifier.getValue, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: javafx.scene.input.KeyCombination$ModifierValue.UP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String normalizeToken(java.lang.String arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "\s+"
        // Вызовы методов: java.lang.String.split, java.lang.StringBuilder.<init>, java.lang.StringBuilder.length, java.lang.StringBuilder.append, java.lang.String.substring и другие...
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String[] splitName(java.lang.String arg0) {
        // Байткод инструкций: 175
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.String.trim, java.lang.String.toCharArray, java.lang.IllegalArgumentException.<init>, java.lang.String.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
