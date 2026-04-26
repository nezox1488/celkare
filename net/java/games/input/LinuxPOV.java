package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxPOV.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxPOV extends net.java.games.input.LinuxComponent {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.LinuxEventComponent component_x;
    private final net.java.games.input.LinuxEventComponent component_y;
    private float last_x;
    private float last_y;

    // ========== МЕТОДЫ ==========

    public LinuxPOV(net.java.games.input.LinuxEventComponent arg0, net.java.games.input.LinuxEventComponent arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: net.java.games.input.LinuxComponent.<init>
        // Доступ к полям: net.java.games.input.LinuxPOV.component_x, net.java.games.input.LinuxPOV.component_y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final float poll() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.LinuxControllers.poll, net.java.games.input.LinuxPOV.convertValue
        // Доступ к полям: net.java.games.input.LinuxPOV.component_x, net.java.games.input.LinuxPOV.last_x, net.java.games.input.LinuxPOV.component_y, net.java.games.input.LinuxPOV.last_y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float convertValue(float arg0, net.java.games.input.LinuxAxisDescriptor arg1) {
        // Байткод инструкций: 152
        // Строковые константы: "Unknown values x = ", " | y = "
        // Числовые константы: -1.0, -1.0, 0.125, -1.0, -1.0 и еще 8
        // Вызовы методов: net.java.games.input.LinuxEventComponent.getDescriptor, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, net.java.games.input.LinuxEnvironmentPlugin.logln и другие...
        // Доступ к полям: net.java.games.input.LinuxPOV.component_x, net.java.games.input.LinuxPOV.last_x, net.java.games.input.LinuxPOV.component_y, net.java.games.input.LinuxPOV.last_y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
