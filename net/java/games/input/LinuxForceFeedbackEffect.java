package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxForceFeedbackEffect.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

abstract class LinuxForceFeedbackEffect implements net.java.games.input.Rumbler {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.LinuxEventDevice device;
    private final int ff_id;
    private final net.java.games.input.LinuxForceFeedbackEffect$WriteTask write_task;
    private final net.java.games.input.LinuxForceFeedbackEffect$UploadTask upload_task;

    // ========== МЕТОДЫ ==========

    public LinuxForceFeedbackEffect(net.java.games.input.LinuxEventDevice arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.LinuxForceFeedbackEffect$WriteTask.<init>, net.java.games.input.LinuxForceFeedbackEffect$UploadTask.<init>, net.java.games.input.LinuxForceFeedbackEffect$UploadTask.doUpload
        // Доступ к полям: net.java.games.input.LinuxForceFeedbackEffect.write_task, net.java.games.input.LinuxForceFeedbackEffect.upload_task, net.java.games.input.LinuxForceFeedbackEffect.device, net.java.games.input.LinuxForceFeedbackEffect.ff_id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int upload(int arg0, float arg1) throws java.io.IOException;

    protected final net.java.games.input.LinuxEventDevice getDevice() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxForceFeedbackEffect.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final synchronized void rumble(float arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "Failed to rumble: "
        // Вызовы методов: net.java.games.input.LinuxForceFeedbackEffect$UploadTask.doUpload, net.java.games.input.LinuxForceFeedbackEffect$WriteTask.write, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.input.LinuxForceFeedbackEffect.upload_task, net.java.games.input.LinuxForceFeedbackEffect.ff_id, net.java.games.input.LinuxForceFeedbackEffect.write_task
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getAxisName() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.Component$Identifier getAxisIdentifier() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(net.java.games.input.LinuxForceFeedbackEffect arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxForceFeedbackEffect.ff_id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static net.java.games.input.LinuxEventDevice access$300(net.java.games.input.LinuxForceFeedbackEffect arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxForceFeedbackEffect.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
