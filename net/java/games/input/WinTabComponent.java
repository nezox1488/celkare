package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/WinTabComponent.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public class WinTabComponent extends net.java.games.input.AbstractComponent {

    // ========== ПОЛЯ ==========
    public static final int XAxis = 1;
    public static final int YAxis = 2;
    public static final int ZAxis = 3;
    public static final int NPressureAxis = 4;
    public static final int TPressureAxis = 5;
    public static final int OrientationAxis = 6;
    public static final int RotationAxis = 7;
    private int min;
    private int max;
    protected float lastKnownValue;
    private boolean analog;
    static java.lang.Class class$net$java$games$input$Component$Identifier$Button;

    // ========== МЕТОДЫ ==========

    protected WinTabComponent(net.java.games.input.WinTabContext arg0, int arg1, java.lang.String arg2, net.java.games.input.Component$Identifier arg3, int arg4, int arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: net.java.games.input.AbstractComponent.<init>
        // Доступ к полям: net.java.games.input.WinTabComponent.min, net.java.games.input.WinTabComponent.max, net.java.games.input.WinTabComponent.analog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected WinTabComponent(net.java.games.input.WinTabContext arg0, int arg1, java.lang.String arg2, net.java.games.input.Component$Identifier arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: net.java.games.input.AbstractComponent.<init>
        // Доступ к полям: net.java.games.input.WinTabComponent.min, net.java.games.input.WinTabComponent.max, net.java.games.input.WinTabComponent.analog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected float poll() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.WinTabComponent.lastKnownValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean isAnalog() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.WinTabComponent.analog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRelative() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.List createComponents(net.java.games.input.WinTabContext arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 231
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.Component$Identifier.getName, net.java.games.input.WinTabComponent.<init>, java.util.List.add и другие...
        // Доступ к полям: net.java.games.input.Component$Identifier$Axis.X, net.java.games.input.Component$Identifier$Axis.Y, net.java.games.input.Component$Identifier$Axis.Z, net.java.games.input.Component$Identifier$Axis.X_FORCE, net.java.games.input.Component$Identifier$Axis.Y_FORCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection createButtons(net.java.games.input.WinTabContext arg0, int arg1, int arg2) {
        // Байткод инструкций: 77
        // Строковые константы: "net.java.games.input.Component...", "_"
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.WinTabComponent.class$, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString и другие...
        // Доступ к полям: net.java.games.input.WinTabComponent.class$net$java$games$input$Component$Identifier$Button
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public net.java.games.input.Event processPacket(net.java.games.input.WinTabPacket arg0) {
        // Байткод инструкций: 116
        // Числовые константы: 1000
        // Вызовы методов: net.java.games.input.WinTabComponent.getIdentifier, net.java.games.input.WinTabComponent.normalise, net.java.games.input.WinTabComponent.getPollData, net.java.games.input.Event.<init>, net.java.games.input.Event.set и другие...
        // Доступ к полям: net.java.games.input.WinTabComponent.lastKnownValue, net.java.games.input.Component$Identifier$Axis.X, net.java.games.input.WinTabPacket.PK_X, net.java.games.input.Component$Identifier$Axis.Y, net.java.games.input.WinTabPacket.PK_Y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float normalise(float arg0) {
        // Байткод инструкций: 23
        // Доступ к полям: net.java.games.input.WinTabComponent.max, net.java.games.input.WinTabComponent.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static java.util.Collection createCursors(net.java.games.input.WinTabContext arg0, int arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "Puck", "Eraser.*"
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.String.matches, net.java.games.input.Component$Identifier.getName, net.java.games.input.WinTabCursorComponent.<init>, java.util.List.add и другие...
        // Доступ к полям: net.java.games.input.Component$Identifier$Button.TOOL_FINGER, net.java.games.input.Component$Identifier$Button.TOOL_RUBBER, net.java.games.input.Component$Identifier$Button.TOOL_PEN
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
