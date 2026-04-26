package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/OSXHIDDevice.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class OSXHIDDevice {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger log;
    private static final int AXIS_DEFAULT_MIN_VALUE = 0;
    private static final int AXIS_DEFAULT_MAX_VALUE = 65536;
    private static final java.lang.String kIOHIDTransportKey = "Transport";
    private static final java.lang.String kIOHIDVendorIDKey = "VendorID";
    private static final java.lang.String kIOHIDVendorIDSourceKey = "VendorIDSource";
    private static final java.lang.String kIOHIDProductIDKey = "ProductID";
    private static final java.lang.String kIOHIDVersionNumberKey = "VersionNumber";
    private static final java.lang.String kIOHIDManufacturerKey = "Manufacturer";
    private static final java.lang.String kIOHIDProductKey = "Product";
    private static final java.lang.String kIOHIDSerialNumberKey = "SerialNumber";
    private static final java.lang.String kIOHIDCountryCodeKey = "CountryCode";
    private static final java.lang.String kIOHIDLocationIDKey = "LocationID";
    private static final java.lang.String kIOHIDDeviceUsageKey = "DeviceUsage";
    private static final java.lang.String kIOHIDDeviceUsagePageKey = "DeviceUsagePage";
    private static final java.lang.String kIOHIDDeviceUsagePairsKey = "DeviceUsagePairs";
    private static final java.lang.String kIOHIDPrimaryUsageKey = "PrimaryUsage";
    private static final java.lang.String kIOHIDPrimaryUsagePageKey = "PrimaryUsagePage";
    private static final java.lang.String kIOHIDMaxInputReportSizeKey = "MaxInputReportSize";
    private static final java.lang.String kIOHIDMaxOutputReportSizeKey = "MaxOutputReportSize";
    private static final java.lang.String kIOHIDMaxFeatureReportSizeKey = "MaxFeatureReportSize";
    private static final java.lang.String kIOHIDElementKey = "Elements";
    private static final java.lang.String kIOHIDElementCookieKey = "ElementCookie";
    private static final java.lang.String kIOHIDElementTypeKey = "Type";
    private static final java.lang.String kIOHIDElementCollectionTypeKey = "CollectionType";
    private static final java.lang.String kIOHIDElementUsageKey = "Usage";
    private static final java.lang.String kIOHIDElementUsagePageKey = "UsagePage";
    private static final java.lang.String kIOHIDElementMinKey = "Min";
    private static final java.lang.String kIOHIDElementMaxKey = "Max";
    private static final java.lang.String kIOHIDElementScaledMinKey = "ScaledMin";
    private static final java.lang.String kIOHIDElementScaledMaxKey = "ScaledMax";
    private static final java.lang.String kIOHIDElementSizeKey = "Size";
    private static final java.lang.String kIOHIDElementReportSizeKey = "ReportSize";
    private static final java.lang.String kIOHIDElementReportCountKey = "ReportCount";
    private static final java.lang.String kIOHIDElementReportIDKey = "ReportID";
    private static final java.lang.String kIOHIDElementIsArrayKey = "IsArray";
    private static final java.lang.String kIOHIDElementIsRelativeKey = "IsRelative";
    private static final java.lang.String kIOHIDElementIsWrappingKey = "IsWrapping";
    private static final java.lang.String kIOHIDElementIsNonLinearKey = "IsNonLinear";
    private static final java.lang.String kIOHIDElementHasPreferredStateKey = "HasPreferredState";
    private static final java.lang.String kIOHIDElementHasNullStateKey = "HasNullState";
    private static final java.lang.String kIOHIDElementUnitKey = "Unit";
    private static final java.lang.String kIOHIDElementUnitExponentKey = "UnitExponent";
    private static final java.lang.String kIOHIDElementNameKey = "Name";
    private static final java.lang.String kIOHIDElementValueLocationKey = "ValueLocation";
    private static final java.lang.String kIOHIDElementDuplicateIndexKey = "DuplicateIndex";
    private static final java.lang.String kIOHIDElementParentCollectionKey = "ParentCollection";
    private final long device_address;
    private final long device_interface_address;
    private final java.util.Map properties;
    private boolean released;
    static java.lang.Class class$net$java$games$input$OSXHIDDevice;

    // ========== МЕТОДЫ ==========

    public OSXHIDDevice(long arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.OSXHIDDevice.getDeviceProperties, net.java.games.input.OSXHIDDevice.open
        // Доступ к полям: net.java.games.input.OSXHIDDevice.device_address, net.java.games.input.OSXHIDDevice.device_interface_address, net.java.games.input.OSXHIDDevice.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller$PortType getPortType() {
        // Байткод инструкций: 20
        // Строковые константы: "Transport", "USB"
        // Вызовы методов: java.util.Map.get, java.lang.String.equals
        // Доступ к полям: net.java.games.input.OSXHIDDevice.properties, net.java.games.input.Controller$PortType.UNKNOWN, net.java.games.input.Controller$PortType.USB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getProductName() {
        // Байткод инструкций: 6
        // Строковые константы: "Product"
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: net.java.games.input.OSXHIDDevice.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.OSXHIDElement createElementFromElementProperties(java.util.Map arg0) {
        // Байткод инструкций: 86
        // Строковые константы: "ElementCookie", "Type", "Min" и еще 4
        // Числовые константы: 65536
        // Вызовы методов: net.java.games.input.OSXHIDDevice.getLongFromProperties, net.java.games.input.OSXHIDDevice.getIntFromProperties, net.java.games.input.ElementType.map, net.java.games.input.OSXHIDDevice.getUsagePair, net.java.games.input.UsagePair.getUsage и другие...
        // Доступ к полям: net.java.games.input.GenericDesktopUsage.POINTER, net.java.games.input.GenericDesktopUsage.MOUSE, net.java.games.input.ElementType.INPUT_MISC, net.java.games.input.ElementType.INPUT_BUTTON, net.java.games.input.ElementType.INPUT_AXIS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void addElements(java.util.List arg0, java.util.Map arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "Elements"
        // Вызовы методов: java.util.Map.get, net.java.games.input.OSXHIDDevice.createElementFromElementProperties, java.util.List.add, net.java.games.input.OSXHIDDevice.addElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.List getElements() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.OSXHIDDevice.addElements
        // Доступ к полям: net.java.games.input.OSXHIDDevice.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final long getLongFromProperties(java.util.Map arg0, java.lang.String arg1, long arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get, java.lang.Long.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static final boolean getBooleanFromProperties(java.util.Map arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: net.java.games.input.OSXHIDDevice.getLongFromProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final int getIntFromProperties(java.util.Map arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.OSXHIDDevice.getLongFromProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final long getLongFromProperties(java.util.Map arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.get, java.lang.Long.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static final net.java.games.input.UsagePair createUsagePair(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: net.java.games.input.UsagePage.map, net.java.games.input.UsagePage.mapUsage, net.java.games.input.UsagePair.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.UsagePair getUsagePair() {
        // Байткод инструкций: 14
        // Строковые константы: "PrimaryUsagePage", "PrimaryUsage"
        // Вызовы методов: net.java.games.input.OSXHIDDevice.getIntFromProperties, net.java.games.input.OSXHIDDevice.createUsagePair
        // Доступ к полям: net.java.games.input.OSXHIDDevice.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void dumpProperties() {
        // Байткод инструкций: 9
        // Строковые константы: ""
        // Вызовы методов: java.lang.Object.toString, java.util.logging.Logger.info, net.java.games.input.OSXHIDDevice.dumpMap
        // Доступ к полям: net.java.games.input.OSXHIDDevice.log, net.java.games.input.OSXHIDDevice.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void dumpArray(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "{", "	", "," и еще 1
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, java.util.logging.Logger.info, net.java.games.input.OSXHIDDevice.dumpObject и другие...
        // Доступ к полям: net.java.games.input.OSXHIDDevice.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void dumpMap(java.lang.String arg0, java.util.Map arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "	"
        // Вызовы методов: java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void dumpObject(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "0x"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Long.longValue, java.lang.Long.toHexString, java.lang.StringBuffer.toString и другие...
        // Доступ к полям: net.java.games.input.OSXHIDDevice.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final java.util.Map getDeviceProperties() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDDevice.nGetDeviceProperties
        // Доступ к полям: net.java.games.input.OSXHIDDevice.device_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native java.util.Map nGetDeviceProperties(long arg0) throws java.io.IOException;

    public final synchronized void release() throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: net.java.games.input.OSXHIDDevice.close, net.java.games.input.OSXHIDDevice.nReleaseDevice
        // Доступ к полям: net.java.games.input.OSXHIDDevice.released, net.java.games.input.OSXHIDDevice.device_address, net.java.games.input.OSXHIDDevice.device_interface_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nReleaseDevice(long arg0, long arg1);

    public final synchronized void getElementValue(long arg0, net.java.games.input.OSXEvent arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: net.java.games.input.OSXHIDDevice.checkReleased, net.java.games.input.OSXHIDDevice.nGetElementValue
        // Доступ к полям: net.java.games.input.OSXHIDDevice.device_interface_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nGetElementValue(long arg0, long arg1, net.java.games.input.OSXEvent arg2) throws java.io.IOException;

    public final synchronized net.java.games.input.OSXHIDQueue createQueue(int arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: net.java.games.input.OSXHIDDevice.checkReleased, net.java.games.input.OSXHIDDevice.nCreateQueue, net.java.games.input.OSXHIDQueue.<init>
        // Доступ к полям: net.java.games.input.OSXHIDDevice.device_interface_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native long nCreateQueue(long arg0) throws java.io.IOException;

    private final void open() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDDevice.nOpen
        // Доступ к полям: net.java.games.input.OSXHIDDevice.device_interface_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nOpen(long arg0) throws java.io.IOException;

    private final void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDDevice.nClose
        // Доступ к полям: net.java.games.input.OSXHIDDevice.device_interface_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nClose(long arg0) throws java.io.IOException;

    private final void checkReleased() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: net.java.games.input.OSXHIDDevice.released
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
