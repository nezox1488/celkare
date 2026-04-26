package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/KeyboardUsage.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class KeyboardUsage implements net.java.games.input.Usage {

    // ========== ПОЛЯ ==========
    private static final net.java.games.input.KeyboardUsage[] map;
    public static final net.java.games.input.KeyboardUsage ERRORROLLOVER;
    public static final net.java.games.input.KeyboardUsage POSTFAIL;
    public static final net.java.games.input.KeyboardUsage ERRORUNDEFINED;
    public static final net.java.games.input.KeyboardUsage field60;
    public static final net.java.games.input.KeyboardUsage field61;
    public static final net.java.games.input.KeyboardUsage field99;
    public static final net.java.games.input.KeyboardUsage field100;
    public static final net.java.games.input.KeyboardUsage field68;
    public static final net.java.games.input.KeyboardUsage field48;
    public static final net.java.games.input.KeyboardUsage field101;
    public static final net.java.games.input.KeyboardUsage field80;
    public static final net.java.games.input.KeyboardUsage field102;
    public static final net.java.games.input.KeyboardUsage field200;
    public static final net.java.games.input.KeyboardUsage field196;
    public static final net.java.games.input.KeyboardUsage field65;
    public static final net.java.games.input.KeyboardUsage field47;
    public static final net.java.games.input.KeyboardUsage field49;
    public static final net.java.games.input.KeyboardUsage field201;
    public static final net.java.games.input.KeyboardUsage field202;
    public static final net.java.games.input.KeyboardUsage field203;
    public static final net.java.games.input.KeyboardUsage field70;
    public static final net.java.games.input.KeyboardUsage field71;
    public static final net.java.games.input.KeyboardUsage field66;
    public static final net.java.games.input.KeyboardUsage field204;
    public static final net.java.games.input.KeyboardUsage field67;
    public static final net.java.games.input.KeyboardUsage field205;
    public static final net.java.games.input.KeyboardUsage field189;
    public static final net.java.games.input.KeyboardUsage field190;
    public static final net.java.games.input.KeyboardUsage field191;
    public static final net.java.games.input.KeyboardUsage field215;
    public static final net.java.games.input.KeyboardUsage field216;
    public static final net.java.games.input.KeyboardUsage field217;
    public static final net.java.games.input.KeyboardUsage field218;
    public static final net.java.games.input.KeyboardUsage field219;
    public static final net.java.games.input.KeyboardUsage field220;
    public static final net.java.games.input.KeyboardUsage field221;
    public static final net.java.games.input.KeyboardUsage field222;
    public static final net.java.games.input.KeyboardUsage field223;
    public static final net.java.games.input.KeyboardUsage field214;
    public static final net.java.games.input.KeyboardUsage ENTER;
    public static final net.java.games.input.KeyboardUsage ESCAPE;
    public static final net.java.games.input.KeyboardUsage BACKSPACE;
    public static final net.java.games.input.KeyboardUsage TAB;
    public static final net.java.games.input.KeyboardUsage SPACEBAR;
    public static final net.java.games.input.KeyboardUsage HYPHEN;
    public static final net.java.games.input.KeyboardUsage EQUALSIGN;
    public static final net.java.games.input.KeyboardUsage OPENBRACKET;
    public static final net.java.games.input.KeyboardUsage CLOSEBRACKET;
    public static final net.java.games.input.KeyboardUsage BACKSLASH;
    public static final net.java.games.input.KeyboardUsage NONUSPOUNT;
    public static final net.java.games.input.KeyboardUsage SEMICOLON;
    public static final net.java.games.input.KeyboardUsage QUOTE;
    public static final net.java.games.input.KeyboardUsage TILDE;
    public static final net.java.games.input.KeyboardUsage COMMA;
    public static final net.java.games.input.KeyboardUsage PERIOD;
    public static final net.java.games.input.KeyboardUsage SLASH;
    public static final net.java.games.input.KeyboardUsage CAPSLOCK;
    public static final net.java.games.input.KeyboardUsage F1;
    public static final net.java.games.input.KeyboardUsage F2;
    public static final net.java.games.input.KeyboardUsage F3;
    public static final net.java.games.input.KeyboardUsage F4;
    public static final net.java.games.input.KeyboardUsage F5;
    public static final net.java.games.input.KeyboardUsage F6;
    public static final net.java.games.input.KeyboardUsage F7;
    public static final net.java.games.input.KeyboardUsage F8;
    public static final net.java.games.input.KeyboardUsage F9;
    public static final net.java.games.input.KeyboardUsage F10;
    public static final net.java.games.input.KeyboardUsage F11;
    public static final net.java.games.input.KeyboardUsage F12;
    public static final net.java.games.input.KeyboardUsage PRINTSCREEN;
    public static final net.java.games.input.KeyboardUsage SCROLLLOCK;
    public static final net.java.games.input.KeyboardUsage PAUSE;
    public static final net.java.games.input.KeyboardUsage INSERT;
    public static final net.java.games.input.KeyboardUsage HOME;
    public static final net.java.games.input.KeyboardUsage PAGEUP;
    public static final net.java.games.input.KeyboardUsage DELETE;
    public static final net.java.games.input.KeyboardUsage END;
    public static final net.java.games.input.KeyboardUsage PAGEDOWN;
    public static final net.java.games.input.KeyboardUsage RIGHTARROW;
    public static final net.java.games.input.KeyboardUsage LEFTARROW;
    public static final net.java.games.input.KeyboardUsage DOWNARROW;
    public static final net.java.games.input.KeyboardUsage UPARROW;
    public static final net.java.games.input.KeyboardUsage KEYPAD_NUMLOCK;
    public static final net.java.games.input.KeyboardUsage KEYPAD_SLASH;
    public static final net.java.games.input.KeyboardUsage KEYPAD_ASTERICK;
    public static final net.java.games.input.KeyboardUsage KEYPAD_HYPHEN;
    public static final net.java.games.input.KeyboardUsage KEYPAD_PLUS;
    public static final net.java.games.input.KeyboardUsage KEYPAD_ENTER;
    public static final net.java.games.input.KeyboardUsage KEYPAD_1;
    public static final net.java.games.input.KeyboardUsage KEYPAD_2;
    public static final net.java.games.input.KeyboardUsage KEYPAD_3;
    public static final net.java.games.input.KeyboardUsage KEYPAD_4;
    public static final net.java.games.input.KeyboardUsage KEYPAD_5;
    public static final net.java.games.input.KeyboardUsage KEYPAD_6;
    public static final net.java.games.input.KeyboardUsage KEYPAD_7;
    public static final net.java.games.input.KeyboardUsage KEYPAD_8;
    public static final net.java.games.input.KeyboardUsage KEYPAD_9;
    public static final net.java.games.input.KeyboardUsage KEYPAD_0;
    public static final net.java.games.input.KeyboardUsage KEYPAD_PERIOD;
    public static final net.java.games.input.KeyboardUsage NONUSBACKSLASH;
    public static final net.java.games.input.KeyboardUsage APPLICATION;
    public static final net.java.games.input.KeyboardUsage POWER;
    public static final net.java.games.input.KeyboardUsage KEYPAD_EQUALSIGN;
    public static final net.java.games.input.KeyboardUsage F13;
    public static final net.java.games.input.KeyboardUsage F14;
    public static final net.java.games.input.KeyboardUsage F15;
    public static final net.java.games.input.KeyboardUsage F16;
    public static final net.java.games.input.KeyboardUsage F17;
    public static final net.java.games.input.KeyboardUsage F18;
    public static final net.java.games.input.KeyboardUsage F19;
    public static final net.java.games.input.KeyboardUsage F20;
    public static final net.java.games.input.KeyboardUsage F21;
    public static final net.java.games.input.KeyboardUsage F22;
    public static final net.java.games.input.KeyboardUsage F23;
    public static final net.java.games.input.KeyboardUsage F24;
    public static final net.java.games.input.KeyboardUsage EXECUTE;
    public static final net.java.games.input.KeyboardUsage HELP;
    public static final net.java.games.input.KeyboardUsage MENU;
    public static final net.java.games.input.KeyboardUsage SELECT;
    public static final net.java.games.input.KeyboardUsage STOP;
    public static final net.java.games.input.KeyboardUsage AGAIN;
    public static final net.java.games.input.KeyboardUsage UNDO;
    public static final net.java.games.input.KeyboardUsage CUT;
    public static final net.java.games.input.KeyboardUsage COPY;
    public static final net.java.games.input.KeyboardUsage PASTE;
    public static final net.java.games.input.KeyboardUsage FIND;
    public static final net.java.games.input.KeyboardUsage MUTE;
    public static final net.java.games.input.KeyboardUsage VOLUMEUP;
    public static final net.java.games.input.KeyboardUsage VOLUMEDOWN;
    public static final net.java.games.input.KeyboardUsage LOCKINGCAPSLOCK;
    public static final net.java.games.input.KeyboardUsage LOCKINGNUMLOCK;
    public static final net.java.games.input.KeyboardUsage LOCKINGSCROLLLOCK;
    public static final net.java.games.input.KeyboardUsage KEYPAD_COMMA;
    public static final net.java.games.input.KeyboardUsage KEYPAD_EQUALSSIGNAS400;
    public static final net.java.games.input.KeyboardUsage INTERNATIONAL1;
    public static final net.java.games.input.KeyboardUsage INTERNATIONAL2;
    public static final net.java.games.input.KeyboardUsage INTERNATIONAL3;
    public static final net.java.games.input.KeyboardUsage INTERNATIONAL4;
    public static final net.java.games.input.KeyboardUsage INTERNATIONAL5;
    public static final net.java.games.input.KeyboardUsage INTERNATIONAL6;
    public static final net.java.games.input.KeyboardUsage INTERNATIONAL7;
    public static final net.java.games.input.KeyboardUsage INTERNATIONAL8;
    public static final net.java.games.input.KeyboardUsage INTERNATIONAL9;
    public static final net.java.games.input.KeyboardUsage LANG1;
    public static final net.java.games.input.KeyboardUsage LANG2;
    public static final net.java.games.input.KeyboardUsage LANG3;
    public static final net.java.games.input.KeyboardUsage LANG4;
    public static final net.java.games.input.KeyboardUsage LANG5;
    public static final net.java.games.input.KeyboardUsage LANG6;
    public static final net.java.games.input.KeyboardUsage LANG7;
    public static final net.java.games.input.KeyboardUsage LANG8;
    public static final net.java.games.input.KeyboardUsage LANG9;
    public static final net.java.games.input.KeyboardUsage ALTERNATEERASE;
    public static final net.java.games.input.KeyboardUsage SYSREQORATTENTION;
    public static final net.java.games.input.KeyboardUsage CANCEL;
    public static final net.java.games.input.KeyboardUsage CLEAR;
    public static final net.java.games.input.KeyboardUsage PRIOR;
    public static final net.java.games.input.KeyboardUsage RETURN;
    public static final net.java.games.input.KeyboardUsage SEPARATOR;
    public static final net.java.games.input.KeyboardUsage OUT;
    public static final net.java.games.input.KeyboardUsage OPER;
    public static final net.java.games.input.KeyboardUsage CLEARORAGAIN;
    public static final net.java.games.input.KeyboardUsage CRSELORPROPS;
    public static final net.java.games.input.KeyboardUsage EXSEL;
    public static final net.java.games.input.KeyboardUsage LEFTCONTROL;
    public static final net.java.games.input.KeyboardUsage LEFTSHIFT;
    public static final net.java.games.input.KeyboardUsage LEFTALT;
    public static final net.java.games.input.KeyboardUsage LEFTGUI;
    public static final net.java.games.input.KeyboardUsage RIGHTCONTROL;
    public static final net.java.games.input.KeyboardUsage RIGHTSHIFT;
    public static final net.java.games.input.KeyboardUsage RIGHTALT;
    public static final net.java.games.input.KeyboardUsage RIGHTGUI;
    private final int usage;
    private final net.java.games.input.Component$Identifier$Key identifier;

    // ========== МЕТОДЫ ==========

    public final net.java.games.input.Component$Identifier$Key getIdentifier() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.KeyboardUsage.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final net.java.games.input.KeyboardUsage map(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: net.java.games.input.KeyboardUsage.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private KeyboardUsage(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.KeyboardUsage.<init>
        // Доступ к полям: net.java.games.input.Component$Identifier$Key.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private KeyboardUsage(net.java.games.input.Component$Identifier$Key arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: net.java.games.input.KeyboardUsage.identifier, net.java.games.input.KeyboardUsage.usage, net.java.games.input.KeyboardUsage.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "KeyboardUsage (0x", ")"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Integer.toHexString, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.KeyboardUsage.usage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
