package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/ImageView.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ImageView extends javafx.scene.Node {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty image;
    private javafx.scene.image.Image oldImage;
    private javafx.beans.property.StringProperty imageUrl;
    private final com.sun.javafx.beans.event.AbstractNotifyListener platformImageChangeListener;
    private javafx.beans.property.DoubleProperty x;
    private javafx.beans.property.DoubleProperty y;
    private javafx.beans.property.DoubleProperty fitWidth;
    private javafx.beans.property.DoubleProperty fitHeight;
    private javafx.beans.property.BooleanProperty preserveRatio;
    private javafx.beans.property.BooleanProperty smooth;
    public static final boolean SMOOTH_DEFAULT;
    private javafx.beans.property.ObjectProperty viewport;
    private double destWidth;
    private double destHeight;
    private boolean validWH;
    private static final java.lang.String DEFAULT_STYLE_CLASS = "image-view";

    // ========== МЕТОДЫ ==========

    public ImageView() {
        // Байткод инструкций: 25
        // Строковые константы: "image-view"
        // Вызовы методов: javafx.scene.Node.<init>, com.sun.javafx.scene.ImageViewHelper.initHelper, javafx.scene.image.ImageView$4.<init>, javafx.scene.image.ImageView.getStyleClass, javafx.collections.ObservableList.add
        // Доступ к полям: javafx.scene.image.ImageView.imageUrl, javafx.scene.image.ImageView.platformImageChangeListener, javafx.scene.AccessibleRole.IMAGE_VIEW, javafx.geometry.NodeOrientation.LEFT_TO_RIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageView(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.image.Image.<init>, javafx.scene.image.ImageView.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageView(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "image-view"
        // Вызовы методов: javafx.scene.Node.<init>, com.sun.javafx.scene.ImageViewHelper.initHelper, javafx.scene.image.ImageView$4.<init>, javafx.scene.image.ImageView.getStyleClass, javafx.collections.ObservableList.add
        // Доступ к полям: javafx.scene.image.ImageView.imageUrl, javafx.scene.image.ImageView.platformImageChangeListener, javafx.scene.AccessibleRole.IMAGE_VIEW, javafx.geometry.NodeOrientation.LEFT_TO_RIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setImage(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.ImageView.imageProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.image.Image getImage() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.image.ImageView.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty imageProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.ImageView$2.<init>
        // Доступ к полям: javafx.scene.image.ImageView.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.beans.property.StringProperty imageUrlProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.ImageView$3.<init>
        // Доступ к полям: javafx.scene.image.ImageView.imageUrl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.ImageView.xProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.image.ImageView.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty xProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.ImageView$5.<init>
        // Доступ к полям: javafx.scene.image.ImageView.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.ImageView.yProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.image.ImageView.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty yProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.ImageView$6.<init>
        // Доступ к полям: javafx.scene.image.ImageView.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFitWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.ImageView.fitWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFitWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.image.ImageView.fitWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty fitWidthProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.ImageView$7.<init>
        // Доступ к полям: javafx.scene.image.ImageView.fitWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFitHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.ImageView.fitHeightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFitHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.image.ImageView.fitHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty fitHeightProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.ImageView$8.<init>
        // Доступ к полям: javafx.scene.image.ImageView.fitHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPreserveRatio(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.ImageView.preserveRatioProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isPreserveRatio() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.image.ImageView.preserveRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty preserveRatioProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.ImageView$9.<init>
        // Доступ к полям: javafx.scene.image.ImageView.preserveRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSmooth(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.ImageView.smoothProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isSmooth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.image.ImageView.smooth, javafx.scene.image.ImageView.SMOOTH_DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty smoothProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.image.ImageView$10.<init>
        // Доступ к полям: javafx.scene.image.ImageView.smooth, javafx.scene.image.ImageView.SMOOTH_DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setViewport(javafx.geometry.Rectangle2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.image.ImageView.viewportProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Rectangle2D getViewport() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.image.ImageView.viewport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty viewportProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.image.ImageView$11.<init>
        // Доступ к полям: javafx.scene.image.ImageView.viewport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGImageView.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.image.ImageView.recomputeWidthHeight, javafx.scene.image.ImageView.getX, javafx.scene.image.ImageView.getY, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: javafx.scene.image.ImageView.destWidth, javafx.scene.image.ImageView.destHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void invalidateWidthHeight() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.image.ImageView.validWH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recomputeWidthHeight() {
        // Байткод инструкций: 131
        // Вызовы методов: javafx.scene.image.ImageView.getImage, javafx.scene.image.ImageView.getViewport, javafx.geometry.Rectangle2D.getWidth, javafx.geometry.Rectangle2D.getHeight, javafx.scene.image.Image.getWidth и другие...
        // Доступ к полям: javafx.scene.image.ImageView.validWH, javafx.scene.image.ImageView.destWidth, javafx.scene.image.ImageView.destHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 138
        // Вызовы методов: javafx.scene.image.ImageView.getImage, javafx.scene.image.ImageView.recomputeWidthHeight, javafx.scene.image.ImageView.getX, javafx.scene.image.ImageView.getY, javafx.scene.image.Image.getWidth и другие...
        // Доступ к полям: javafx.scene.image.ImageView.destWidth, javafx.scene.image.ImageView.destHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.image.ImageView$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.image.ImageView.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updateViewport() {
        // Байткод инструкций: 58
        // Вызовы методов: javafx.scene.image.ImageView.recomputeWidthHeight, javafx.scene.image.ImageView.getImage, com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, javafx.scene.image.ImageView.getViewport и другие...
        // Доступ к полям: javafx.scene.image.ImageView.destWidth, javafx.scene.image.ImageView.destHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.getPeer, com.sun.javafx.scene.NodeHelper.isDirty, javafx.scene.image.ImageView.getX, com.sun.javafx.sg.prism.NGImageView.setX, javafx.scene.image.ImageView.getY и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY, com.sun.javafx.scene.DirtyBits.NODE_SMOOTH, com.sun.javafx.scene.DirtyBits.NODE_CONTENTS, com.sun.javafx.scene.DirtyBits.NODE_VIEWPORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
