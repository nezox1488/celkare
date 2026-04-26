package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/Image.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Image {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern URL_QUICKMATCH;
    private final java.lang.String url;
    private final java.io.InputStream inputSource;
    private javafx.beans.property.ReadOnlyDoubleWrapper progress;
    private final double requestedWidth;
    private final double requestedHeight;
    private javafx.scene.image.Image$DoublePropertyImpl width;
    private javafx.scene.image.Image$DoublePropertyImpl height;
    private final boolean preserveRatio;
    private final boolean smooth;
    private final boolean backgroundLoading;
    private javafx.beans.property.ReadOnlyBooleanWrapper error;
    private javafx.beans.property.ReadOnlyObjectWrapper exception;
    private javafx.scene.image.Image$ObjectPropertyImpl platformImage;
    private javafx.scene.image.Image$ImageTask backgroundTask;
    private javafx.scene.image.Image$Animation animation;
    private volatile boolean isAnimated;
    private com.sun.javafx.tk.PlatformImage[] animFrames;
    private static final int MAX_RUNNING_TASKS = 4;
    private static int runningTasks;
    private static final java.util.Queue pendingTasks;
    private javafx.scene.image.PixelReader reader;

    // ========== МЕТОДЫ ==========

    public final java.lang.String getUrl() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.Image.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.io.InputStream getInputSource() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.Image.inputSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setProgress(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.Image.progressPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getProgress() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.get
        // Доступ к полям: javafx.scene.image.Image.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty progressProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.image.Image.progressPropertyImpl, javafx.beans.property.ReadOnlyDoubleWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyDoubleWrapper progressPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "progress"
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleWrapper.<init>
        // Доступ к полям: javafx.scene.image.Image.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getRequestedWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.Image.requestedWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getRequestedHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.Image.requestedHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.image.Image$DoublePropertyImpl.get
        // Доступ к полям: javafx.scene.image.Image.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty widthProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.image.Image.widthPropertyImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.image.Image$DoublePropertyImpl widthPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "width"
        // Вызовы методов: javafx.scene.image.Image$DoublePropertyImpl.<init>
        // Доступ к полям: javafx.scene.image.Image.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.image.Image$DoublePropertyImpl.get
        // Доступ к полям: javafx.scene.image.Image.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty heightProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.image.Image.heightPropertyImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.image.Image$DoublePropertyImpl heightPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "height"
        // Вызовы методов: javafx.scene.image.Image$DoublePropertyImpl.<init>
        // Доступ к полям: javafx.scene.image.Image.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isPreserveRatio() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.Image.preserveRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isSmooth() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.Image.smooth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isBackgroundLoading() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.Image.backgroundLoading
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setError(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.Image.errorPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isError() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.scene.image.Image.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty errorProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.image.Image.errorPropertyImpl, javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyBooleanWrapper errorPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "error"
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.<init>
        // Доступ к полям: javafx.scene.image.Image.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setException(java.lang.Exception arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.Image.exceptionPropertyImpl, javafx.beans.property.ReadOnlyObjectWrapper.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Exception getException() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get
        // Доступ к полям: javafx.scene.image.Image.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty exceptionProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.image.Image.exceptionPropertyImpl, javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.ReadOnlyObjectWrapper exceptionPropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "exception"
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.<init>
        // Доступ к полям: javafx.scene.image.Image.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.lang.Object getPlatformImage() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.image.Image$ObjectPropertyImpl.get
        // Доступ к полям: javafx.scene.image.Image.platformImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final javafx.beans.property.ReadOnlyObjectProperty acc_platformImageProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.image.Image.platformImagePropertyImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.image.Image$ObjectPropertyImpl platformImagePropertyImpl() {
        // Байткод инструкций: 14
        // Строковые константы: "platformImage"
        // Вызовы методов: javafx.scene.image.Image$ObjectPropertyImpl.<init>
        // Доступ к полям: javafx.scene.image.Image.platformImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void pixelsDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.image.Image.platformImagePropertyImpl, javafx.scene.image.Image$ObjectPropertyImpl.fireValueChangedEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Image(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.image.Image.validateUrl, javafx.scene.image.Image.<init>, javafx.scene.image.Image.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Image(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.image.Image.validateUrl, javafx.scene.image.Image.<init>, javafx.scene.image.Image.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Image(java.lang.String arg0, double arg1, double arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.image.Image.validateUrl, javafx.scene.image.Image.<init>, javafx.scene.image.Image.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Image(java.lang.String arg0, double arg1, double arg2, boolean arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.image.Image.validateUrl, javafx.scene.image.Image.<init>, javafx.scene.image.Image.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Image(java.io.InputStream arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.image.Image.validateInputStream, javafx.scene.image.Image.<init>, javafx.scene.image.Image.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Image(java.io.InputStream arg0, double arg1, double arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.image.Image.validateInputStream, javafx.scene.image.Image.<init>, javafx.scene.image.Image.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Image(int arg0, int arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Image dimensions must be posit..."
        // Вызовы методов: javafx.scene.image.Image.<init>, java.lang.IllegalArgumentException.<init>, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.createPlatformImage, javafx.scene.image.Image.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Image(javafx.scene.image.PixelBuffer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.image.PixelBuffer.getWidth, javafx.scene.image.PixelBuffer.getHeight, javafx.scene.image.Image.<init>, javafx.scene.image.Image.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Image(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.Image.<init>, javafx.scene.image.Image.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Image(java.lang.String arg0, java.io.InputStream arg1, double arg2, double arg3, boolean arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.image.Image.url, javafx.scene.image.Image.inputSource, javafx.scene.image.Image.requestedWidth, javafx.scene.image.Image.requestedHeight, javafx.scene.image.Image.preserveRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cancel() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.image.Image$ImageTask.cancel
        // Доступ к полям: javafx.scene.image.Image.backgroundTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dispose() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.image.Image.cancel, javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initialize(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: javafx.scene.image.Image.loadPlatformImage, javafx.scene.image.Image.finishImage, javafx.scene.image.Image.isBackgroundLoading, javafx.scene.image.Image.loadInBackground, javafx.scene.image.Image.getRequestedWidth и другие...
        // Доступ к полям: javafx.scene.image.Image.inputSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishImage(com.sun.javafx.tk.ImageLoader arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.tk.ImageLoader.getException, javafx.scene.image.Image.finishImage, com.sun.javafx.tk.ImageLoader.getFrameCount, javafx.scene.image.Image.initializeAnimatedImage, com.sun.javafx.tk.ImageLoader.getFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishImage(java.lang.Exception arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.image.Image.setException, javafx.scene.image.Image.setError, javafx.scene.image.Image.setPlatformImageWH, javafx.scene.image.Image.setProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initializeAnimatedImage(com.sun.javafx.tk.ImageLoader arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.tk.ImageLoader.getFrameCount, com.sun.javafx.tk.ImageLoader.getFrame, com.sun.javafx.tk.ImageLoader.getWidth, com.sun.javafx.tk.PlatformImage.getPixelScale, com.sun.javafx.tk.ImageLoader.getHeight и другие...
        // Доступ к полям: javafx.scene.image.Image.animFrames, javafx.scene.image.Image.isAnimated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cycleTasks() {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.Queue.poll, javafx.scene.image.Image$ImageTask.start
        // Доступ к полям: javafx.scene.image.Image.pendingTasks, javafx.scene.image.Image.runningTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void loadInBackground() {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.scene.image.Image$ImageTask.<init>, java.util.Queue.offer, javafx.scene.image.Image$ImageTask.start
        // Доступ к полям: javafx.scene.image.Image.backgroundTask, javafx.scene.image.Image.pendingTasks, javafx.scene.image.Image.runningTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.scene.image.Image fromPlatformImage(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.Image.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setPlatformImageWH(com.sun.javafx.tk.PlatformImage arg0, double arg1, double arg2) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, javafx.scene.image.Image.getWidth, javafx.scene.image.Image.getHeight, javafx.scene.image.Image.storePlatformImageWH и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void storePlatformImageWH(com.sun.javafx.tk.PlatformImage arg0, double arg1, double arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.Image.platformImagePropertyImpl, javafx.scene.image.Image$ObjectPropertyImpl.store, javafx.scene.image.Image.widthPropertyImpl, javafx.scene.image.Image$DoublePropertyImpl.store, javafx.scene.image.Image.heightPropertyImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setPlatformImage(com.sun.javafx.tk.PlatformImage arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.Image$ObjectPropertyImpl.set
        // Доступ к полям: javafx.scene.image.Image.platformImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.javafx.tk.ImageLoader loadImage(java.lang.String arg0, double arg1, double arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.loadImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.javafx.tk.ImageLoader loadImage(java.io.InputStream arg0, double arg1, double arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.loadImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.javafx.runtime.async.AsyncOperation loadImageAsync(com.sun.javafx.runtime.async.AsyncOperationListener arg0, java.lang.String arg1, double arg2, double arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.loadImageAsync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.javafx.tk.ImageLoader loadPlatformImage(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.loadPlatformImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String validateUrl(java.lang.String arg0) {
        // Байткод инструкций: 91
        // Строковые константы: "URL must not be null", "URL must not be empty", "Invalid URL or resource not fo..." и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.trim, java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>, java.util.regex.Pattern.matcher и другие...
        // Доступ к полям: javafx.scene.image.Image.URL_QUICKMATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.io.InputStream validateInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Input stream must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String constructDetailedExceptionMessage(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Throwable.getMessage, java.lang.Throwable.getCause, javafx.scene.image.Image.constructDetailedExceptionMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isAnimation() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.image.Image.isAnimated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean pixelsReadable() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.image.Image.getProgress, javafx.scene.image.Image.isAnimation, javafx.scene.image.Image.isError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.scene.image.PixelReader getPixelReader() {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.image.Image.pixelsReadable, javafx.scene.image.Image$2.<init>
        // Доступ к полям: javafx.scene.image.Image.reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.tk.PlatformImage getWritablePlatformImage() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.image.Image$ObjectPropertyImpl.get, com.sun.javafx.tk.PlatformImage.isWritable, com.sun.javafx.tk.PlatformImage.promoteToWritableImage, javafx.scene.image.Image$ObjectPropertyImpl.set
        // Доступ к полям: javafx.scene.image.Image.platformImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$initializeAnimatedImage$1(com.sun.javafx.tk.ImageLoader arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.image.Image$Animation.<init>, javafx.scene.image.Image$Animation.start
        // Доступ к полям: javafx.scene.image.Image.animation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$dispose$0() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.image.Image$Animation.stop
        // Доступ к полям: javafx.scene.image.Image.animation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
