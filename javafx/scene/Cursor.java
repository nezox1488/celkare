package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Cursor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Cursor {

    // ========== ПОЛЯ ==========
    public static final javafx.scene.Cursor DEFAULT;
    public static final javafx.scene.Cursor CROSSHAIR;
    public static final javafx.scene.Cursor TEXT;
    public static final javafx.scene.Cursor WAIT;
    public static final javafx.scene.Cursor SW_RESIZE;
    public static final javafx.scene.Cursor SE_RESIZE;
    public static final javafx.scene.Cursor NW_RESIZE;
    public static final javafx.scene.Cursor NE_RESIZE;
    public static final javafx.scene.Cursor N_RESIZE;
    public static final javafx.scene.Cursor S_RESIZE;
    public static final javafx.scene.Cursor W_RESIZE;
    public static final javafx.scene.Cursor E_RESIZE;
    public static final javafx.scene.Cursor OPEN_HAND;
    public static final javafx.scene.Cursor CLOSED_HAND;
    public static final javafx.scene.Cursor HAND;
    public static final javafx.scene.Cursor MOVE;
    public static final javafx.scene.Cursor DISAPPEAR;
    public static final javafx.scene.Cursor H_RESIZE;
    public static final javafx.scene.Cursor V_RESIZE;
    public static final javafx.scene.Cursor NONE;
    private java.lang.String name;

    // ========== МЕТОДЫ ==========

    Cursor() {
        // Байткод инструкций: 6
        // Строковые константы: "CUSTOM"
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.Cursor.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Cursor(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "CUSTOM"
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.Cursor.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.sun.javafx.cursor.CursorFrame getCurrentFrame();

    void activate() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void deactivate() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Cursor.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.Cursor cursor(java.lang.String arg0) {
        // Байткод инструкций: 189
        // Строковые константы: "The cursor identifier must not...", "Invalid cursor specification"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.Cursor.isUrl, javafx.scene.image.Image.<init>, javafx.scene.ImageCursor.<init>, java.lang.String.toUpperCase и другие...
        // Доступ к полям: java.util.Locale.ROOT, javafx.scene.Cursor.DEFAULT, javafx.scene.Cursor.name, javafx.scene.Cursor.CROSSHAIR, javafx.scene.Cursor.TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isUrl(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.net.URL.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
