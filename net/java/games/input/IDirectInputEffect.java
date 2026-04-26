package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/IDirectInputEffect.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class IDirectInputEffect implements net.java.games.input.Rumbler {

    // ========== ПОЛЯ ==========
    private final long address;
    private final net.java.games.input.DIEffectInfo info;
    private boolean released;

    // ========== МЕТОДЫ ==========

    public IDirectInputEffect(long arg0, net.java.games.input.DIEffectInfo arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: net.java.games.input.IDirectInputEffect.address, net.java.games.input.IDirectInputEffect.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void rumble(float arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "Failed to set rumbler gain: "
        // Числовые константы: 10000.0
        // Вызовы методов: net.java.games.input.IDirectInputEffect.checkReleased, java.lang.Math.round, net.java.games.input.IDirectInputEffect.setGain, net.java.games.input.IDirectInputEffect.start, net.java.games.input.IDirectInputEffect.stop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Component$Identifier getAxisIdentifier() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getAxisName() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized void release() {
        // Байткод инструкций: 11
        // Вызовы методов: net.java.games.input.IDirectInputEffect.nRelease
        // Доступ к полям: net.java.games.input.IDirectInputEffect.released, net.java.games.input.IDirectInputEffect.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nRelease(long arg0);

    private final void checkReleased() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: net.java.games.input.IDirectInputEffect.released
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void setGain(int arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Строковые константы: "Failed to set effect gain (0x", ")"
        // Вызовы методов: net.java.games.input.IDirectInputEffect.nSetGain, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Integer.toHexString, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.IDirectInputEffect.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nSetGain(long arg0, int arg1);

    private final void start(int arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "Failed to start effect (0x", ")"
        // Вызовы методов: net.java.games.input.IDirectInputEffect.nStart, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Integer.toHexString, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.IDirectInputEffect.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nStart(long arg0, int arg1, int arg2);

    private final void stop() throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "Failed to stop effect (0x", ")"
        // Вызовы методов: net.java.games.input.IDirectInputEffect.nStop, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.Integer.toHexString, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.IDirectInputEffect.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native int nStop(long arg0);

    protected void finalize() {
        // Байткод инструкций: 3
        // Вызовы методов: net.java.games.input.IDirectInputEffect.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
