package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/Image$ImageTask.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Image$ImageTask implements com.sun.javafx.runtime.async.AsyncOperationListener {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.runtime.async.AsyncOperation peer;
    final javafx.scene.image.Image this$0;

    // ========== МЕТОДЫ ==========

    public Image$ImageTask(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, javafx.scene.image.Image$ImageTask.constructPeer
        // Доступ к полям: javafx.scene.image.Image$ImageTask.this$0, javafx.scene.image.Image$ImageTask.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onCancel() {
        // Байткод инструкций: 11
        // Строковые константы: "Loading cancelled"
        // Вызовы методов: java.util.concurrent.CancellationException.<init>, javafx.scene.image.Image.finishImage, javafx.scene.image.Image.cycleTasks
        // Доступ к полям: javafx.scene.image.Image$ImageTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onException(java.lang.Exception arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.image.Image.finishImage, javafx.scene.image.Image.cycleTasks
        // Доступ к полям: javafx.scene.image.Image$ImageTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onCompletion(com.sun.javafx.tk.ImageLoader arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.image.Image.finishImage, javafx.scene.image.Image.cycleTasks
        // Доступ к полям: javafx.scene.image.Image$ImageTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onProgress(int arg0, int arg1) {
        // Байткод инструкций: 26
        // Числовые константы: 0.1
        // Вызовы методов: javafx.scene.image.Image.getProgress, javafx.scene.image.Image.setProgress
        // Доступ к полям: javafx.scene.image.Image$ImageTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.runtime.async.AsyncOperation.start
        // Доступ к полям: javafx.scene.image.Image$ImageTask.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cancel() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.runtime.async.AsyncOperation.cancel
        // Доступ к полям: javafx.scene.image.Image$ImageTask.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.runtime.async.AsyncOperation constructPeer() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.image.Image.loadImageAsync
        // Доступ к полям: javafx.scene.image.Image$ImageTask.this$0, javafx.scene.image.Image.url, javafx.scene.image.Image.requestedWidth, javafx.scene.image.Image.requestedHeight, javafx.scene.image.Image.preserveRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onCompletion(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.Image$ImageTask.onCompletion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
