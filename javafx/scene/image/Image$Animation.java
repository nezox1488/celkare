package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/Image$Animation.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Image$Animation {

    // ========== ПОЛЯ ==========
    final java.lang.ref.WeakReference imageRef;
    final javafx.animation.Timeline timeline;
    final javafx.beans.property.SimpleIntegerProperty frameIndex;

    // ========== МЕТОДЫ ==========

    public Image$Animation(javafx.scene.image.Image arg0, com.sun.javafx.tk.ImageLoader arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Object.<init>, javafx.scene.image.Image$Animation$1.<init>, java.lang.ref.WeakReference.<init>, javafx.animation.Timeline.<init>, com.sun.javafx.tk.ImageLoader.getLoopCount и другие...
        // Доступ к полям: javafx.scene.image.Image$Animation.frameIndex, javafx.scene.image.Image$Animation.imageRef, javafx.scene.image.Image$Animation.timeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.animation.Timeline.play
        // Доступ к полям: javafx.scene.image.Image$Animation.timeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.animation.Timeline.stop
        // Доступ к полям: javafx.scene.image.Image$Animation.timeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateImage(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.ref.WeakReference.get, javafx.scene.image.Image.platformImagePropertyImpl, javafx.scene.image.Image$ObjectPropertyImpl.set, javafx.animation.Timeline.stop
        // Доступ к полям: javafx.scene.image.Image$Animation.imageRef, javafx.scene.image.Image.animFrames, javafx.scene.image.Image$Animation.timeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addKeyFrame(int arg0, double arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.animation.Timeline.getKeyFrames, javafx.util.Duration.millis, java.lang.Integer.valueOf, javafx.animation.KeyValue.<init>, javafx.animation.KeyFrame.<init>
        // Доступ к полям: javafx.scene.image.Image$Animation.timeline, javafx.scene.image.Image$Animation.frameIndex, javafx.animation.Interpolator.DISCRETE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
