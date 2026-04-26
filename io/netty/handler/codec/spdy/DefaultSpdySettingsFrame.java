package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/DefaultSpdySettingsFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultSpdySettingsFrame implements io.netty.handler.codec.spdy.SpdySettingsFrame {

    // ========== ПОЛЯ ==========
    private boolean clear;
    private final java.util.Map settingsMap;

    // ========== МЕТОДЫ ==========

    public DefaultSpdySettingsFrame() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.TreeMap.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set ids() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.keySet
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSet(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.containsKey
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getValue(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.DefaultSpdySettingsFrame$Setting.getValue
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.spdy.SpdySettingsFrame setValue(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdySettingsFrame setValue(int arg0, int arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 55
        // Строковые константы: "Setting ID is not valid: "
        // Числовые константы: 16777215
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Integer.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.spdy.SpdySettingsFrame removeValue(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPersistValue(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.DefaultSpdySettingsFrame$Setting.isPersist
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.spdy.SpdySettingsFrame setPersistValue(int arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.DefaultSpdySettingsFrame$Setting.setPersist
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPersisted(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.DefaultSpdySettingsFrame$Setting.isPersisted
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.spdy.SpdySettingsFrame setPersisted(int arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get, io.netty.handler.codec.spdy.DefaultSpdySettingsFrame$Setting.setPersisted
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean clearPreviouslyPersistedSettings() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.spdy.SpdySettingsFrame setClearPreviouslyPersistedSettings(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Set getSettings() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.entrySet
        // Доступ к полям: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.settingsMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void appendSettings(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "--> ", " (persist value: ", "; persisted: "
        // Вызовы методов: io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.getSettings, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue и другие...
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.spdy.DefaultSpdySettingsFrame.appendSettings, java.lang.StringBuilder.length
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
