package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/OSXHIDElement.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class OSXHIDElement {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.OSXHIDDevice device;
    private final net.java.games.input.UsagePair usage_pair;
    private final long element_cookie;
    private final net.java.games.input.ElementType element_type;
    private final int min;
    private final int max;
    private final net.java.games.input.Component$Identifier identifier;
    private final boolean is_relative;

    // ========== МЕТОДЫ ==========

    public OSXHIDElement(net.java.games.input.OSXHIDDevice arg0, net.java.games.input.UsagePair arg1, long arg2, net.java.games.input.ElementType arg3, int arg4, int arg5, boolean arg6) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.OSXHIDElement.computeIdentifier
        // Доступ к полям: net.java.games.input.OSXHIDElement.device, net.java.games.input.OSXHIDElement.usage_pair, net.java.games.input.OSXHIDElement.element_cookie, net.java.games.input.OSXHIDElement.element_type, net.java.games.input.OSXHIDElement.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final net.java.games.input.Component$Identifier computeIdentifier() {
        // Байткод инструкций: 38
        // Вызовы методов: net.java.games.input.UsagePair.getUsagePage, net.java.games.input.UsagePair.getUsage, net.java.games.input.GenericDesktopUsage.getIdentifier, net.java.games.input.ButtonUsage.getIdentifier, net.java.games.input.KeyboardUsage.getIdentifier
        // Доступ к полям: net.java.games.input.OSXHIDElement.usage_pair, net.java.games.input.UsagePage.GENERIC_DESKTOP, net.java.games.input.UsagePage.BUTTON, net.java.games.input.UsagePage.KEYBOARD_OR_KEYPAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final net.java.games.input.Component$Identifier getIdentifier() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.OSXHIDElement.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final long getCookie() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.OSXHIDElement.element_cookie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    final net.java.games.input.ElementType getType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.OSXHIDElement.element_type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final boolean isRelative() {
        // Байткод инструкций: 13
        // Доступ к полям: net.java.games.input.OSXHIDElement.is_relative, net.java.games.input.OSXHIDElement.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final boolean isAnalog() {
        // Байткод инструкций: 14
        // Доступ к полям: net.java.games.input.OSXHIDElement.identifier, net.java.games.input.Component$Identifier$Axis.POV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private net.java.games.input.UsagePair getUsagePair() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.OSXHIDElement.usage_pair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void getElementValue(net.java.games.input.OSXEvent arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.OSXHIDDevice.getElementValue
        // Доступ к полям: net.java.games.input.OSXHIDElement.device, net.java.games.input.OSXHIDElement.element_cookie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final float convertValue(float arg0) {
        // Байткод инструкций: 96
        // Числовые константы: 0.25, 0.375, 0.5, 0.625, 0.75 и еще 2
        // Доступ к полям: net.java.games.input.OSXHIDElement.identifier, net.java.games.input.Component$Identifier$Axis.POV, net.java.games.input.OSXHIDElement.is_relative, net.java.games.input.OSXHIDElement.min, net.java.games.input.OSXHIDElement.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
