package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/DIDeviceObject.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class DIDeviceObject {

    // ========== ПОЛЯ ==========
    private static final int WHEEL_SCALE = 120;
    private final net.java.games.input.IDirectInputDevice device;
    private final byte[] guid;
    private final int identifier;
    private final int type;
    private final int instance;
    private final int guid_type;
    private final int flags;
    private final java.lang.String name;
    private final net.java.games.input.Component$Identifier field4;
    private final int format_offset;
    private final long min;
    private final long max;
    private final int deadzone;
    private int last_poll_value;
    private int last_event_value;

    // ========== МЕТОДЫ ==========

    public DIDeviceObject(net.java.games.input.IDirectInputDevice arg0, net.java.games.input.Component$Identifier arg1, byte[] arg2, int arg3, int arg4, int arg5, int arg6, int arg7, java.lang.String arg8, int arg9) throws java.io.IOException {
        // Байткод инструкций: 70
        // Числовые константы: -2147483648, 2147483647
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.DIDeviceObject.isAxis, net.java.games.input.DIDeviceObject.isRelative, net.java.games.input.IDirectInputDevice.getRangeProperty, net.java.games.input.IDirectInputDevice.getDeadzoneProperty и другие...
        // Доступ к полям: net.java.games.input.DIDeviceObject.device, net.java.games.input.DIDeviceObject.id, net.java.games.input.DIDeviceObject.guid, net.java.games.input.DIDeviceObject.identifier, net.java.games.input.DIDeviceObject.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized int getRelativePollValue(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: net.java.games.input.IDirectInputDevice.areAxesRelative
        // Доступ к полям: net.java.games.input.DIDeviceObject.device, net.java.games.input.DIDeviceObject.last_poll_value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final synchronized int getRelativeEventValue(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: net.java.games.input.IDirectInputDevice.areAxesRelative
        // Доступ к полям: net.java.games.input.DIDeviceObject.device, net.java.games.input.DIDeviceObject.last_event_value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getGUIDType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.guid_type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getFormatOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.format_offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final net.java.games.input.IDirectInputDevice getDevice() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getDIIdentifier() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final net.java.games.input.Component$Identifier getIdentifier() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getInstance() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final byte[] getGUID() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.guid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getFlags() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final long getMin() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long getMax() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIDeviceObject.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final float getDeadzone() {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.DIDeviceObject.deadzone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final boolean isButton() {
        // Байткод инструкций: 11
        // Доступ к полям: net.java.games.input.DIDeviceObject.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAxis() {
        // Байткод инструкций: 11
        // Доступ к полям: net.java.games.input.DIDeviceObject.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isRelative() {
        // Байткод инструкций: 14
        // Вызовы методов: net.java.games.input.DIDeviceObject.isAxis
        // Доступ к полям: net.java.games.input.DIDeviceObject.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAnalog() {
        // Байткод инструкций: 13
        // Вызовы методов: net.java.games.input.DIDeviceObject.isAxis
        // Доступ к полям: net.java.games.input.DIDeviceObject.id, net.java.games.input.Component$Identifier$Axis.POV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final float convertValue(float arg0) {
        // Байткод инструкций: 139
        // Числовые константы: 120.0, 65535, 65535, 0.25, 0.375 и еще 6
        // Вызовы методов: net.java.games.input.DIDeviceObject.getDevice, net.java.games.input.IDirectInputDevice.getType, net.java.games.input.DIDeviceObject.isButton, net.java.games.input.DIDeviceObject.isAxis, net.java.games.input.DIDeviceObject.isRelative и другие...
        // Доступ к полям: net.java.games.input.DIDeviceObject.id, net.java.games.input.Component$Identifier$Axis.Z, net.java.games.input.Component$Identifier$Axis.POV, net.java.games.input.DIDeviceObject.min, net.java.games.input.DIDeviceObject.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
