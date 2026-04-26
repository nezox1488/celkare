package javafx.scene.paint;

// Декомпилировано с демаппингом из: javafx/scene/paint/Paint.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Paint {

    // ========== МЕТОДЫ ==========

    Paint() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean acc_isMutable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    abstract java.lang.Object acc_getPlatformPaint();

    void acc_addListener(com.sun.javafx.beans.event.AbstractNotifyListener arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not Supported."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void acc_removeListener(com.sun.javafx.beans.event.AbstractNotifyListener arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not Supported."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean isOpaque();

    public static javafx.scene.paint.Paint valueOf(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "paint must be specified", "linear-gradient(", "radial-gradient("
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.startsWith, javafx.scene.paint.LinearGradient.valueOf, javafx.scene.paint.RadialGradient.valueOf, javafx.scene.paint.Color.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
