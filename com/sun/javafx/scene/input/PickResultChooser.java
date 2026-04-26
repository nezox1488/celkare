package com.sun.javafx.scene.input;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/input/PickResultChooser.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PickResultChooser {

    // ========== ПОЛЯ ==========
    private double distance;
    private javafx.scene.Node node;
    private int face;
    private javafx.geometry.Point3D point;
    private javafx.geometry.Point3D normal;
    private javafx.geometry.Point2D texCoord;
    private boolean empty;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    public PickResultChooser() {
        // Байткод инструкций: 15
        // Числовые константы: Infinity
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.distance, com.sun.javafx.scene.input.PickResultChooser.face, com.sun.javafx.scene.input.PickResultChooser.empty, com.sun.javafx.scene.input.PickResultChooser.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Point3D computePoint(com.sun.javafx.geom.PickRay arg0, double arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.geom.PickRay.getOriginNoClone, com.sun.javafx.geom.PickRay.getDirectionNoClone, javafx.geometry.Point3D.<init>
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.PickResult toPickResult() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.input.PickResult.<init>
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.empty, com.sun.javafx.scene.input.PickResultChooser.node, com.sun.javafx.scene.input.PickResultChooser.point, com.sun.javafx.scene.input.PickResultChooser.distance, com.sun.javafx.scene.input.PickResultChooser.face
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCloser(double arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.distance, com.sun.javafx.scene.input.PickResultChooser.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean offer(javafx.scene.Node arg0, double arg1, int arg2, javafx.geometry.Point3D arg3, javafx.geometry.Point2D arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.input.PickResultChooser.processOffer
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.normal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean offer(javafx.scene.Node arg0, double arg1, javafx.geometry.Point3D arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.scene.input.PickResultChooser.processOffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean offerSubScenePickResult(javafx.scene.SubScene arg0, javafx.scene.input.PickResult arg1, double arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.input.PickResult.getIntersectedNode, javafx.scene.input.PickResult.getIntersectedPoint, javafx.scene.input.PickResult.getIntersectedFace, javafx.scene.input.PickResult.getIntersectedNormal, javafx.scene.input.PickResult.getIntersectedTexCoord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean processOffer(javafx.scene.Node arg0, javafx.scene.Node arg1, double arg2, javafx.geometry.Point3D arg3, int arg4, javafx.geometry.Point3D arg5, javafx.geometry.Point2D arg6) {
        // Байткод инструкций: 79
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.getSubScene, javafx.application.Platform.isSupported, com.sun.javafx.scene.SubSceneHelper.isDepthBuffer, javafx.scene.Node.getScene, javafx.scene.Scene.isDepthBuffer и другие...
        // Доступ к полям: javafx.application.ConditionalFeature.SCENE3D, com.sun.javafx.scene.input.PickResultChooser.empty, com.sun.javafx.scene.input.PickResultChooser.distance, com.sun.javafx.scene.input.PickResultChooser.closed, com.sun.javafx.scene.input.PickResultChooser.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.scene.Node getIntersectedNode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getIntersectedDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final int getIntersectedFace() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.face
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.geometry.Point3D getIntersectedPoint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.point
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.Point3D getIntersectedNormal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.normal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.geometry.Point2D getIntersectedTexCoord() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.input.PickResultChooser.texCoord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
