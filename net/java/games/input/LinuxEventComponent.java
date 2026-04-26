package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxEventComponent.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxEventComponent {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.LinuxEventDevice device;
    private final net.java.games.input.Component$Identifier identifier;
    private final net.java.games.input.Controller$Type button_trait;
    private final boolean is_relative;
    private final net.java.games.input.LinuxAxisDescriptor descriptor;
    private final int min;
    private final int max;
    private final int flat;
    static final boolean $assertionsDisabled;
    static java.lang.Class class$net$java$games$input$LinuxEventComponent;

    // ========== МЕТОДЫ ==========

    public LinuxEventComponent(net.java.games.input.LinuxEventDevice arg0, net.java.games.input.Component$Identifier arg1, boolean arg2, int arg3, int arg4) throws java.io.IOException {
        // Байткод инструкций: 69
        // Числовые константы: -2147483648, 2147483647
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.LinuxNativeTypesMap.guessButtonTrait, net.java.games.input.LinuxAxisDescriptor.<init>, net.java.games.input.LinuxAxisDescriptor.set, net.java.games.input.LinuxAbsInfo.<init> и другие...
        // Доступ к полям: net.java.games.input.LinuxEventComponent.device, net.java.games.input.LinuxEventComponent.identifier, net.java.games.input.LinuxEventComponent.button_trait, net.java.games.input.Controller$Type.UNKNOWN, net.java.games.input.LinuxEventComponent.is_relative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.LinuxEventDevice getDevice() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventComponent.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void getAbsInfo(net.java.games.input.LinuxAbsInfo arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: net.java.games.input.LinuxAxisDescriptor.getType, java.lang.AssertionError.<init>, net.java.games.input.LinuxAxisDescriptor.getCode, net.java.games.input.LinuxEventDevice.getAbsInfo
        // Доступ к полям: net.java.games.input.LinuxEventComponent.$assertionsDisabled, net.java.games.input.LinuxEventComponent.descriptor, net.java.games.input.LinuxEventComponent.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller$Type getButtonTrait() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventComponent.button_trait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.Component$Identifier getIdentifier() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventComponent.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.LinuxAxisDescriptor getDescriptor() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventComponent.descriptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isRelative() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventComponent.is_relative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAnalog() {
        // Байткод инструкций: 14
        // Доступ к полям: net.java.games.input.LinuxEventComponent.identifier, net.java.games.input.Component$Identifier$Axis.POV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final float convertValue(float arg0) {
        // Байткод инструкций: 58
        // Доступ к полям: net.java.games.input.LinuxEventComponent.identifier, net.java.games.input.LinuxEventComponent.is_relative, net.java.games.input.LinuxEventComponent.min, net.java.games.input.LinuxEventComponent.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    final float getDeadZone() {
        // Байткод инструкций: 13
        // Доступ к полям: net.java.games.input.LinuxEventComponent.flat, net.java.games.input.LinuxEventComponent.max, net.java.games.input.LinuxEventComponent.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.NoClassDefFoundError.<init>, java.lang.NoClassDefFoundError.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
