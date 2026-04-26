package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/IDirectInputDevice.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class IDirectInputDevice {

    // ========== ПОЛЯ ==========
    public static final int GUID_XAxis = 1;
    public static final int GUID_YAxis = 2;
    public static final int GUID_ZAxis = 3;
    public static final int GUID_RxAxis = 4;
    public static final int GUID_RyAxis = 5;
    public static final int GUID_RzAxis = 6;
    public static final int GUID_Slider = 7;
    public static final int GUID_Button = 8;
    public static final int GUID_Key = 9;
    public static final int GUID_POV = 10;
    public static final int GUID_Unknown = 11;
    public static final int GUID_ConstantForce = 12;
    public static final int GUID_RampForce = 13;
    public static final int GUID_Square = 14;
    public static final int GUID_Sine = 15;
    public static final int GUID_Triangle = 16;
    public static final int GUID_SawtoothUp = 17;
    public static final int GUID_SawtoothDown = 18;
    public static final int GUID_Spring = 19;
    public static final int GUID_Damper = 20;
    public static final int GUID_Inertia = 21;
    public static final int GUID_Friction = 22;
    public static final int GUID_CustomForce = 23;
    public static final int DI8DEVTYPE_DEVICE = 17;
    public static final int DI8DEVTYPE_MOUSE = 18;
    public static final int DI8DEVTYPE_KEYBOARD = 19;
    public static final int DI8DEVTYPE_JOYSTICK = 20;
    public static final int DI8DEVTYPE_GAMEPAD = 21;
    public static final int DI8DEVTYPE_DRIVING = 22;
    public static final int DI8DEVTYPE_FLIGHT = 23;
    public static final int DI8DEVTYPE_1STPERSON = 24;
    public static final int DI8DEVTYPE_DEVICECTRL = 25;
    public static final int DI8DEVTYPE_SCREENPOINTER = 26;
    public static final int DI8DEVTYPE_REMOTE = 27;
    public static final int DI8DEVTYPE_SUPPLEMENTAL = 28;
    public static final int DISCL_EXCLUSIVE = 1;
    public static final int DISCL_NONEXCLUSIVE = 2;
    public static final int DISCL_FOREGROUND = 4;
    public static final int DISCL_BACKGROUND = 8;
    public static final int DISCL_NOWINKEY = 16;
    public static final int DIDFT_ALL = 0;
    public static final int DIDFT_RELAXIS = 1;
    public static final int DIDFT_ABSAXIS = 2;
    public static final int DIDFT_AXIS = 3;
    public static final int DIDFT_PSHBUTTON = 4;
    public static final int DIDFT_TGLBUTTON = 8;
    public static final int DIDFT_BUTTON = 12;
    public static final int DIDFT_POV = 16;
    public static final int DIDFT_COLLECTION = 64;
    public static final int DIDFT_NODATA = 128;
    public static final int DIDFT_FFACTUATOR = 16777216;
    public static final int DIDFT_FFEFFECTTRIGGER = 33554432;
    public static final int DIDFT_OUTPUT = 268435456;
    public static final int DIDFT_VENDORDEFINED = 67108864;
    public static final int DIDFT_ALIAS = 134217728;
    public static final int DIDFT_OPTIONAL = -2147483648;
    public static final int DIDFT_NOCOLLECTION = 16776960;
    public static final int DIDF_ABSAXIS = 1;
    public static final int DIDF_RELAXIS = 2;
    public static final int DI_OK = 0;
    public static final int DI_NOEFFECT = 1;
    public static final int DI_PROPNOEFFECT = 1;
    public static final int DI_POLLEDDEVICE = 2;
    public static final int DI_DOWNLOADSKIPPED = 3;
    public static final int DI_EFFECTRESTARTED = 4;
    public static final int DI_TRUNCATED = 8;
    public static final int DI_SETTINGSNOTSAVED = 11;
    public static final int DI_TRUNCATEDANDRESTARTED = 12;
    public static final int DI_BUFFEROVERFLOW = 1;
    public static final int DIERR_INPUTLOST = -2147024866;
    public static final int DIERR_NOTACQUIRED = -2147024868;
    public static final int DIERR_OTHERAPPHASPRIO = -2147024891;
    public static final int DIDOI_FFACTUATOR = 1;
    public static final int DIDOI_FFEFFECTTRIGGER = 2;
    public static final int DIDOI_POLLED = 32768;
    public static final int DIDOI_ASPECTPOSITION = 256;
    public static final int DIDOI_ASPECTVELOCITY = 512;
    public static final int DIDOI_ASPECTACCEL = 768;
    public static final int DIDOI_ASPECTFORCE = 1024;
    public static final int DIDOI_ASPECTMASK = 3840;
    public static final int DIDOI_GUIDISUSAGE = 65536;
    public static final int DIEFT_ALL = 0;
    public static final int DIEFT_CONSTANTFORCE = 1;
    public static final int DIEFT_RAMPFORCE = 2;
    public static final int DIEFT_PERIODIC = 3;
    public static final int DIEFT_CONDITION = 4;
    public static final int DIEFT_CUSTOMFORCE = 5;
    public static final int DIEFT_HARDWARE = 255;
    public static final int DIEFT_FFATTACK = 512;
    public static final int DIEFT_FFFADE = 1024;
    public static final int DIEFT_SATURATION = 2048;
    public static final int DIEFT_POSNEGCOEFFICIENTS = 4096;
    public static final int DIEFT_POSNEGSATURATION = 8192;
    public static final int DIEFT_DEADBAND = 16384;
    public static final int DIEFT_STARTDELAY = 32768;
    public static final int DIEFF_OBJECTIDS = 1;
    public static final int DIEFF_OBJECTOFFSETS = 2;
    public static final int DIEFF_CARTESIAN = 16;
    public static final int DIEFF_POLAR = 32;
    public static final int DIEFF_SPHERICAL = 64;
    public static final int DIEP_DURATION = 1;
    public static final int DIEP_SAMPLEPERIOD = 2;
    public static final int DIEP_GAIN = 4;
    public static final int DIEP_TRIGGERBUTTON = 8;
    public static final int DIEP_TRIGGERREPEATINTERVAL = 16;
    public static final int DIEP_AXES = 32;
    public static final int DIEP_DIRECTION = 64;
    public static final int DIEP_ENVELOPE = 128;
    public static final int DIEP_TYPESPECIFICPARAMS = 256;
    public static final int DIEP_STARTDELAY = 512;
    public static final int DIEP_ALLPARAMS_DX5 = 511;
    public static final int DIEP_ALLPARAMS = 1023;
    public static final int DIEP_START = 536870912;
    public static final int DIEP_NORESTART = 1073741824;
    public static final int DIEP_NODOWNLOAD = -2147483648;
    public static final int DIEB_NOTRIGGER = -1;
    public static final int INFINITE = -1;
    public static final int DI_DEGREES = 100;
    public static final int DI_FFNOMINALMAX = 10000;
    public static final int DI_SECONDS = 1000000;
    public static final int DIPROPRANGE_NOMIN = -2147483648;
    public static final int DIPROPRANGE_NOMAX = 2147483647;
    private final net.java.games.input.DummyWindow window;
    private final long address;
    private final int dev_type;
    private final int dev_subtype;
    private final java.lang.String instance_name;
    private final java.lang.String product_name;
    private final java.util.List objects;
    private final java.util.List effects;
    private final java.util.List rumblers;
    private final int[] device_state;
    private final java.util.Map object_to_component;
    private final boolean axes_in_relative_mode;
    private boolean released;
    private net.java.games.input.DataQueue queue;
    private int button_counter;
    private int current_format_offset;
    static java.lang.Class class$net$java$games$input$DIDeviceObjectData;

    // ========== МЕТОДЫ ==========

    public IDirectInputDevice(net.java.games.input.DummyWindow arg0, long arg1, byte[] arg2, byte[] arg3, int arg4, int arg5, java.lang.String arg6, java.lang.String arg7) throws java.io.IOException {
        // Байткод инструкций: 151
        // Строковые константы: "Failed to create rumblers: "
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.HashMap.<init>, net.java.games.input.IDirectInputDevice.enumObjects, net.java.games.input.IDirectInputDevice.enumEffects и другие...
        // Доступ к полям: net.java.games.input.IDirectInputDevice.objects, net.java.games.input.IDirectInputDevice.effects, net.java.games.input.IDirectInputDevice.rumblers, net.java.games.input.IDirectInputDevice.object_to_component, net.java.games.input.IDirectInputDevice.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean areAxesRelative() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.IDirectInputDevice.axes_in_relative_mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final net.java.games.input.Rumbler[] getRumblers() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.List.toArray
        // Доступ к полям: net.java.games.input.IDirectInputDevice.rumblers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final java.util.List createRumblers() throws java.io.IOException {
        // Байткод инструкций: 65
        // Вызовы методов: net.java.games.input.IDirectInputDevice.lookupObjectByGUID, java.util.List.size, java.util.List.get, net.java.games.input.DIEffectInfo.getEffectType, net.java.games.input.DIEffectInfo.getDynamicParams и другие...
        // Доступ к полям: net.java.games.input.IDirectInputDevice.rumblers, net.java.games.input.IDirectInputDevice.effects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Rumbler createPeriodicRumbler(net.java.games.input.DIDeviceObject[] arg0, long[] arg1, net.java.games.input.DIEffectInfo arg2) throws java.io.IOException {
        // Байткод инструкций: 50
        // Числовые константы: 50000
        // Вызовы методов: net.java.games.input.DIDeviceObject.getDIIdentifier, net.java.games.input.DIEffectInfo.getGUID, net.java.games.input.IDirectInputDevice.nCreatePeriodicEffect, net.java.games.input.IDirectInputEffect.<init>
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native long nCreatePeriodicEffect(long arg0, byte[] arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int[] arg8, long[] arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, int arg17, int arg18) throws java.io.IOException;

    private final net.java.games.input.DIDeviceObject lookupObjectByGUID(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.List.size, java.util.List.get, net.java.games.input.DIDeviceObject.getGUIDType
        // Доступ к полям: net.java.games.input.IDirectInputDevice.objects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getPollData(net.java.games.input.DIDeviceObject arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: net.java.games.input.DIDeviceObject.getFormatOffset
        // Доступ к полям: net.java.games.input.IDirectInputDevice.device_state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final net.java.games.input.DIDeviceObject mapEvent(net.java.games.input.DIDeviceObjectData arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: net.java.games.input.DIDeviceObjectData.getFormatOffset, java.util.List.get
        // Доступ к полям: net.java.games.input.IDirectInputDevice.objects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.DIComponent mapObject(net.java.games.input.DIDeviceObject arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: net.java.games.input.IDirectInputDevice.object_to_component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void registerComponent(net.java.games.input.DIDeviceObject arg0, net.java.games.input.DIComponent arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: net.java.games.input.IDirectInputDevice.object_to_component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void pollAll() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: net.java.games.input.IDirectInputDevice.checkReleased, net.java.games.input.IDirectInputDevice.poll, net.java.games.input.IDirectInputDevice.getDeviceState, net.java.games.input.DataQueue.compact, net.java.games.input.IDirectInputDevice.getDeviceData
        // Доступ к полям: net.java.games.input.IDirectInputDevice.device_state, net.java.games.input.IDirectInputDevice.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized boolean getNextEvent(net.java.games.input.DIDeviceObjectData arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.DataQueue.get, net.java.games.input.DIDeviceObjectData.set
        // Доступ к полям: net.java.games.input.IDirectInputDevice.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void poll() throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "Failed to poll device (", ")"
        // Числовые константы: -2147024868
        // Вызовы методов: net.java.games.input.IDirectInputDevice.nPoll, net.java.games.input.IDirectInputDevice.acquire, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Integer.toHexString
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nPoll(long arg0) throws java.io.IOException;

    private final void acquire() throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "Failed to acquire device (", ")"
        // Числовые константы: -2147024891
        // Вызовы методов: net.java.games.input.IDirectInputDevice.nAcquire, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Integer.toHexString, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nAcquire(long arg0);

    private final void unacquire() throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "Failed to unAcquire device (", ")"
        // Вызовы методов: net.java.games.input.IDirectInputDevice.nUnacquire, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Integer.toHexString, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nUnacquire(long arg0);

    private final boolean getDeviceData(net.java.games.input.DataQueue arg0) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "Failed to get device data (", ")"
        // Числовые константы: -2147024868
        // Вызовы методов: net.java.games.input.DataQueue.getElements, net.java.games.input.DataQueue.position, net.java.games.input.DataQueue.remaining, net.java.games.input.IDirectInputDevice.nGetDeviceData, net.java.games.input.IDirectInputDevice.acquire
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final native int nGetDeviceData(long arg0, int arg1, net.java.games.input.DataQueue arg2, java.lang.Object[] arg3, int arg4, int arg5);

    private final void getDeviceState(int[] arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Строковые константы: "Failed to get device state (", ")"
        // Числовые константы: -2147024868
        // Вызовы методов: net.java.games.input.IDirectInputDevice.nGetDeviceState, java.util.Arrays.fill, net.java.games.input.IDirectInputDevice.acquire, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nGetDeviceState(long arg0, int[] arg1);

    private final void setDataFormat(int arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "Failed to set data format (", ")"
        // Вызовы методов: java.util.List.size, java.util.List.toArray, net.java.games.input.IDirectInputDevice.nSetDataFormat, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append
        // Доступ к полям: net.java.games.input.IDirectInputDevice.objects, net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nSetDataFormat(long arg0, int arg1, net.java.games.input.DIDeviceObject[] arg2);

    public final java.lang.String getProductName() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.IDirectInputDevice.product_name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.IDirectInputDevice.dev_type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.util.List getObjects() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.IDirectInputDevice.objects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void enumEffects() throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "Failed to enumerate effects (", ")"
        // Вызовы методов: net.java.games.input.IDirectInputDevice.nEnumEffects, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Integer.toHexString, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final native int nEnumEffects(long arg0, int arg1);

    private final void addEffect(byte[] arg0, int arg1, int arg2, int arg3, int arg4, java.lang.String arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.DIEffectInfo.<init>, java.util.List.add
        // Доступ к полям: net.java.games.input.IDirectInputDevice.effects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void enumObjects() throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "Failed to enumerate objects (", ")"
        // Вызовы методов: net.java.games.input.IDirectInputDevice.nEnumObjects, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Integer.toHexString, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final native int nEnumObjects(long arg0, int arg1);

    public final synchronized long[] getRangeProperty(int arg0) throws java.io.IOException {
        // Байткод инструкций: 30
        // Строковые константы: "Failed to get object range (", ")"
        // Вызовы методов: net.java.games.input.IDirectInputDevice.checkReleased, net.java.games.input.IDirectInputDevice.nGetRangeProperty, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native int nGetRangeProperty(long arg0, int arg1, long[] arg2);

    public final synchronized int getDeadzoneProperty(int arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.IDirectInputDevice.checkReleased, net.java.games.input.IDirectInputDevice.nGetDeadzoneProperty
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final native int nGetDeadzoneProperty(long arg0, int arg1) throws java.io.IOException;

    private final void addObject(byte[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.lang.String arg6) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: net.java.games.input.IDirectInputDevice.getIdentifier, net.java.games.input.DIDeviceObject.<init>, java.util.List.add
        // Доступ к полям: net.java.games.input.IDirectInputDevice.current_format_offset, net.java.games.input.IDirectInputDevice.objects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final net.java.games.input.Component$Identifier$Key getKeyIdentifier(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: net.java.games.input.DIIdentifierMap.getKeyIdentifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Component$Identifier$Button getNextButtonIdentifier() {
        // Байткод инструкций: 11
        // Вызовы методов: net.java.games.input.DIIdentifierMap.getButtonIdentifier
        // Доступ к полям: net.java.games.input.IDirectInputDevice.button_counter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Component$Identifier getIdentifier(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: net.java.games.input.IDirectInputDevice.getKeyIdentifier, net.java.games.input.IDirectInputDevice.getNextButtonIdentifier
        // Доступ к полям: net.java.games.input.Component$Identifier$Axis.X, net.java.games.input.Component$Identifier$Axis.Y, net.java.games.input.Component$Identifier$Axis.Z, net.java.games.input.Component$Identifier$Axis.RX, net.java.games.input.Component$Identifier$Axis.RY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized void setBufferSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 58
        // Строковые константы: "Failed to set buffer size (", ")", "net.java.games.input.DIDeviceO..."
        // Вызовы методов: net.java.games.input.IDirectInputDevice.checkReleased, net.java.games.input.IDirectInputDevice.unacquire, net.java.games.input.IDirectInputDevice.nSetBufferSize, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append и другие...
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address, net.java.games.input.IDirectInputDevice.class$net$java$games$input$DIDeviceObjectData, net.java.games.input.IDirectInputDevice.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nSetBufferSize(long arg0, int arg1);

    public final synchronized void setCooperativeLevel(int arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "Failed to set cooperative leve...", ")"
        // Вызовы методов: net.java.games.input.IDirectInputDevice.checkReleased, net.java.games.input.DummyWindow.getHwnd, net.java.games.input.IDirectInputDevice.nSetCooperativeLevel, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append
        // Доступ к полям: net.java.games.input.IDirectInputDevice.address, net.java.games.input.IDirectInputDevice.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nSetCooperativeLevel(long arg0, long arg1, int arg2);

    public final synchronized void release() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.List.size, java.util.List.get, net.java.games.input.IDirectInputEffect.release, net.java.games.input.IDirectInputDevice.nRelease
        // Доступ к полям: net.java.games.input.IDirectInputDevice.released, net.java.games.input.IDirectInputDevice.rumblers, net.java.games.input.IDirectInputDevice.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nRelease(long arg0);

    private final void checkReleased() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "Device is released"
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: net.java.games.input.IDirectInputDevice.released
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() {
        // Байткод инструкций: 3
        // Вызовы методов: net.java.games.input.IDirectInputDevice.release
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

}
