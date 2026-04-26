package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxEventDevice.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxEventDevice implements net.java.games.input.LinuxDevice {

    // ========== ПОЛЯ ==========
    private final java.util.Map component_map;
    private final net.java.games.input.Rumbler[] rumblers;
    private final long field193;
    private final java.lang.String name;
    private final net.java.games.input.LinuxInputID input_id;
    private final java.util.List components;
    private final net.java.games.input.Controller$Type type;
    private boolean closed;
    private final byte[] key_states;
    static java.lang.Class class$net$java$games$input$Component$Identifier$Axis;
    static java.lang.Class class$net$java$games$input$Component$Identifier$Key;

    // ========== МЕТОДЫ ==========

    public LinuxEventDevice(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, net.java.games.input.LinuxEventDevice.nOpen, net.java.games.input.LinuxEventDevice.getDeviceName, net.java.games.input.LinuxEventDevice.getDeviceInputID и другие...
        // Доступ к полям: net.java.games.input.LinuxEventDevice.component_map, net.java.games.input.LinuxEventDevice.key_states, net.java.games.input.LinuxEventDevice.fd, net.java.games.input.LinuxEventDevice.name, net.java.games.input.LinuxEventDevice.input_id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native long nOpen(java.lang.String arg0, boolean arg1) throws java.io.IOException;

    public final net.java.games.input.Controller$Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventDevice.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final int countComponents(java.util.List arg0, java.lang.Class arg1, boolean arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.List.size, java.util.List.get, net.java.games.input.LinuxEventComponent.getIdentifier, java.lang.Class.isInstance, net.java.games.input.LinuxEventComponent.isRelative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final net.java.games.input.Controller$Type guessType() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: net.java.games.input.LinuxEventDevice.guessTypeFromUsages, net.java.games.input.LinuxEventDevice.guessTypeFromComponents
        // Доступ к полям: net.java.games.input.Controller$Type.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Controller$Type guessTypeFromUsages() throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getDeviceUsageBits, net.java.games.input.LinuxEventDevice.isBitSet
        // Доступ к полям: net.java.games.input.Controller$Type.MOUSE, net.java.games.input.Controller$Type.KEYBOARD, net.java.games.input.Controller$Type.GAMEPAD, net.java.games.input.Controller$Type.STICK, net.java.games.input.Controller$Type.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Controller$Type guessTypeFromComponents() throws java.io.IOException {
        // Байткод инструкций: 253
        // Строковые константы: "net.java.games.input.Component...", "net.java.games.input.Component...", "net.java.games.input.Component..." и еще 4
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getComponents, java.util.List.size, net.java.games.input.LinuxEventDevice.class$, net.java.games.input.LinuxEventDevice.countComponents, java.lang.String.toLowerCase и другие...
        // Доступ к полям: net.java.games.input.Controller$Type.UNKNOWN, net.java.games.input.LinuxEventDevice.class$net$java$games$input$Component$Identifier$Axis, net.java.games.input.LinuxEventDevice.class$net$java$games$input$Component$Identifier$Key, net.java.games.input.LinuxEventDevice.name, net.java.games.input.Controller$Type.MOUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Rumbler[] enumerateRumblers() {
        // Байткод инструкций: 59
        // Строковые константы: "Failed to enumerate rumblers: "
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.LinuxEventDevice.getNumEffects, java.util.List.toArray, net.java.games.input.LinuxEventDevice.getForceFeedbackBits, net.java.games.input.LinuxEventDevice.isBitSet и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.Rumbler[] getRumblers() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventDevice.rumblers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized int uploadRumbleEffect(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: net.java.games.input.LinuxEventDevice.checkClosed, net.java.games.input.LinuxEventDevice.nUploadRumbleEffect
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final native int nUploadRumbleEffect(long arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8) throws java.io.IOException;

    public final synchronized int uploadConstantEffect(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: net.java.games.input.LinuxEventDevice.checkClosed, net.java.games.input.LinuxEventDevice.nUploadConstantEffect
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final native int nUploadConstantEffect(long arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11) throws java.io.IOException;

    final void eraseEffect(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nEraseEffect
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nEraseEffect(long arg0, int arg1) throws java.io.IOException;

    public final synchronized void writeEvent(int arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: net.java.games.input.LinuxEventDevice.checkClosed, net.java.games.input.LinuxEventDevice.nWriteEvent
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nWriteEvent(long arg0, int arg1, int arg2, int arg3) throws java.io.IOException;

    public final void registerComponent(net.java.games.input.LinuxAxisDescriptor arg0, net.java.games.input.LinuxComponent arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: net.java.games.input.LinuxEventDevice.component_map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.LinuxComponent mapDescriptor(net.java.games.input.LinuxAxisDescriptor arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: net.java.games.input.LinuxEventDevice.component_map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.Controller$PortType getPortType() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxInputID.getPortType
        // Доступ к полям: net.java.games.input.LinuxEventDevice.input_id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.LinuxInputID getInputID() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventDevice.input_id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.LinuxInputID getDeviceInputID() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetInputID
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native net.java.games.input.LinuxInputID nGetInputID(long arg0) throws java.io.IOException;

    public final int getNumEffects() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetNumEffects
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final native int nGetNumEffects(long arg0) throws java.io.IOException;

    private final int getVersion() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetVersion
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final native int nGetVersion(long arg0) throws java.io.IOException;

    public final synchronized boolean getNextEvent(net.java.games.input.LinuxEvent arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.LinuxEventDevice.checkClosed, net.java.games.input.LinuxEventDevice.nGetNextEvent
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final native boolean nGetNextEvent(long arg0, net.java.games.input.LinuxEvent arg1) throws java.io.IOException;

    public final synchronized void getAbsInfo(int arg0, net.java.games.input.LinuxAbsInfo arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: net.java.games.input.LinuxEventDevice.checkClosed, net.java.games.input.LinuxEventDevice.nGetAbsInfo
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nGetAbsInfo(long arg0, int arg1, net.java.games.input.LinuxAbsInfo arg2) throws java.io.IOException;

    private final void addKeys(java.util.List arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getKeysBits, net.java.games.input.LinuxEventDevice.isBitSet, net.java.games.input.LinuxNativeTypesMap.getButtonID, net.java.games.input.LinuxEventComponent.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void addAbsoluteAxes(java.util.List arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getAbsoluteAxesBits, net.java.games.input.LinuxEventDevice.isBitSet, net.java.games.input.LinuxNativeTypesMap.getAbsAxisID, net.java.games.input.LinuxEventComponent.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void addRelativeAxes(java.util.List arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getRelativeAxesBits, net.java.games.input.LinuxEventDevice.isBitSet, net.java.games.input.LinuxNativeTypesMap.getRelAxisID, net.java.games.input.LinuxEventComponent.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.List getComponents() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventDevice.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final java.util.List getDeviceComponents() throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.LinuxEventDevice.getEventTypeBits, net.java.games.input.LinuxEventDevice.isBitSet, net.java.games.input.LinuxEventDevice.addKeys, net.java.games.input.LinuxEventDevice.addAbsoluteAxes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final byte[] getForceFeedbackBits() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetBits
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final byte[] getKeysBits() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetBits
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final byte[] getAbsoluteAxesBits() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetBits
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final byte[] getRelativeAxesBits() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetBits
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final byte[] getEventTypeBits() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetBits
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native void nGetBits(long arg0, int arg1, byte[] arg2) throws java.io.IOException;

    private final byte[] getDeviceUsageBits() throws java.io.IOException {
        // Байткод инструкций: 14
        // Числовые константы: 65537
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getVersion, net.java.games.input.LinuxEventDevice.nGetDeviceUsageBits
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native void nGetDeviceUsageBits(long arg0, byte[] arg1) throws java.io.IOException;

    public final synchronized void pollKeyStates() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetKeyStates
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd, net.java.games.input.LinuxEventDevice.key_states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nGetKeyStates(long arg0, byte[] arg1) throws java.io.IOException;

    public final boolean isKeySet(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxEventDevice.isBitSet
        // Доступ к полям: net.java.games.input.LinuxEventDevice.key_states
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean isBitSet(byte[] arg0, int arg1) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventDevice.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final java.lang.String getDeviceName() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nGetName
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native java.lang.String nGetName(long arg0) throws java.io.IOException;

    public final synchronized void close() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.LinuxEventDevice$1.<init>, net.java.games.input.LinuxEnvironmentPlugin.execute
        // Доступ к полям: net.java.games.input.LinuxEventDevice.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nClose(long arg0) throws java.io.IOException;

    private final void checkClosed() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "Device is closed"
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: net.java.games.input.LinuxEventDevice.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: net.java.games.input.LinuxEventDevice.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.NoClassDefFoundError.<init>, java.lang.NoClassDefFoundError.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$000(net.java.games.input.LinuxEventDevice arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEventDevice.fd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void access$100(long arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: net.java.games.input.LinuxEventDevice.nClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
