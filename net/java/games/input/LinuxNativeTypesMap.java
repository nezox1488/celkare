package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxNativeTypesMap.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

class LinuxNativeTypesMap {

    // ========== ПОЛЯ ==========
    private static net.java.games.input.LinuxNativeTypesMap INSTANCE;
    private static java.util.logging.Logger log;
    private final net.java.games.input.Component$Identifier[] relAxesIDs;
    private final net.java.games.input.Component$Identifier[] absAxesIDs;
    private final net.java.games.input.Component$Identifier[] buttonIDs;
    static java.lang.Class class$net$java$games$input$LinuxNativeTypesMap;

    // ========== МЕТОДЫ ==========

    private LinuxNativeTypesMap() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.LinuxNativeTypesMap.reInit
        // Доступ к полям: net.java.games.input.LinuxNativeTypesMap.buttonIDs, net.java.games.input.LinuxNativeTypesMap.relAxesIDs, net.java.games.input.LinuxNativeTypesMap.absAxesIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reInit() {
        // Байткод инструкций: 1001
        // Доступ к полям: net.java.games.input.LinuxNativeTypesMap.buttonIDs, net.java.games.input.Component$Identifier$Key.ESCAPE, net.java.games.input.Component$Identifier$Key._1, net.java.games.input.Component$Identifier$Key._2, net.java.games.input.Component$Identifier$Key._3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final net.java.games.input.Controller$Type guessButtonTrait(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: net.java.games.input.Controller$Type.STICK, net.java.games.input.Controller$Type.GAMEPAD, net.java.games.input.Controller$Type.UNKNOWN, net.java.games.input.Controller$Type.MOUSE, net.java.games.input.Controller$Type.KEYBOARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static net.java.games.input.Controller$PortType getPortType(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: net.java.games.input.Controller$PortType.GAME, net.java.games.input.Controller$PortType.I8042, net.java.games.input.Controller$PortType.PARALLEL, net.java.games.input.Controller$PortType.SERIAL, net.java.games.input.Controller$PortType.USB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static net.java.games.input.Component$Identifier getRelAxisID(int arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "INSTANCE.relAxesIDis only ", " long, so ", " not contained"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, java.util.logging.Logger.warning
        // Доступ к полям: net.java.games.input.LinuxNativeTypesMap.INSTANCE, net.java.games.input.LinuxNativeTypesMap.relAxesIDs, net.java.games.input.LinuxNativeTypesMap.log, net.java.games.input.Component$Identifier$Axis.SLIDER_VELOCITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static net.java.games.input.Component$Identifier getAbsAxisID(int arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "INSTANCE.absAxesIDs is only ", " long, so ", " not contained"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, java.util.logging.Logger.warning
        // Доступ к полям: net.java.games.input.LinuxNativeTypesMap.INSTANCE, net.java.games.input.LinuxNativeTypesMap.absAxesIDs, net.java.games.input.LinuxNativeTypesMap.log, net.java.games.input.Component$Identifier$Axis.SLIDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static net.java.games.input.Component$Identifier getButtonID(int arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "INSTANCE.buttonIDs is only ", " long, so ", " not contained"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, java.util.logging.Logger.warning
        // Доступ к полям: net.java.games.input.LinuxNativeTypesMap.INSTANCE, net.java.games.input.LinuxNativeTypesMap.buttonIDs, net.java.games.input.LinuxNativeTypesMap.log, net.java.games.input.Component$Identifier$Key.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.NoClassDefFoundError.<init>, java.lang.NoClassDefFoundError.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
