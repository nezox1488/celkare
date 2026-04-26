package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/BoxBounds.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class BoxBounds extends com.sun.javafx.geom.BaseBounds {

    // ========== ПОЛЯ ==========
    private float minX;
    private float maxX;
    private float minY;
    private float maxY;
    private float minZ;
    private float maxZ;

    // ========== МЕТОДЫ ==========

    public BoxBounds() {
        // Байткод инструкций: 21
        // Числовые константы: -1.0
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.<init>
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.maxZ, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds copy() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.<init>
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public BoxBounds(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.<init>, com.sun.javafx.geom.BoxBounds.setBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BoxBounds(com.sun.javafx.geom.BoxBounds arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.<init>, com.sun.javafx.geom.BoxBounds.setBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds$BoundsType getBoundsType() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.geom.BaseBounds$BoundsType.BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean is2D() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.almostZero
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getWidth() {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.minX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getHeight() {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxY, com.sun.javafx.geom.BoxBounds.minY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getDepth() {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxZ, com.sun.javafx.geom.BoxBounds.minZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getMinX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMinX(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getMinY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMinY(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getMinZ() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMinZ(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getMaxX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMaxX(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getMaxY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMaxY(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getMaxZ() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMaxZ(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Vec2f getMin(com.sun.javafx.geom.Vec2f arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.Vec2f.<init>
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.Vec2f.x, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.Vec2f.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec2f getMax(com.sun.javafx.geom.Vec2f arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.Vec2f.<init>
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.Vec2f.x, com.sun.javafx.geom.BoxBounds.maxY, com.sun.javafx.geom.Vec2f.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3f getMin(com.sun.javafx.geom.Vec3f arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.geom.Vec3f.<init>
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.Vec3f.x, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.Vec3f.y, com.sun.javafx.geom.BoxBounds.minZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3f getMax(com.sun.javafx.geom.Vec3f arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.geom.Vec3f.<init>
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.Vec3f.x, com.sun.javafx.geom.BoxBounds.maxY, com.sun.javafx.geom.Vec3f.y, com.sun.javafx.geom.BoxBounds.maxZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds deriveWithUnion(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Unknown BoundsType"
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.getBoundsType, com.sun.javafx.geom.BoxBounds.unionWith, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.sun.javafx.geom.BaseBounds$BoundsType.RECTANGLE, com.sun.javafx.geom.BaseBounds$BoundsType.BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds deriveWithNewBounds(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.makeEmpty, com.sun.javafx.geom.BoxBounds.setBounds
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds deriveWithNewBounds(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "Unknown BoundsType"
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.isEmpty, com.sun.javafx.geom.BoxBounds.makeEmpty, com.sun.javafx.geom.BaseBounds.getBoundsType, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY
        // Доступ к полям: com.sun.javafx.geom.BaseBounds$BoundsType.RECTANGLE, com.sun.javafx.geom.BaseBounds$BoundsType.BOX, com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds deriveWithNewBounds(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.makeEmpty
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds deriveWithNewBoundsAndSort(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.setBoundsAndSort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.RectBounds flattenInto(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.BoxBounds.isEmpty, com.sun.javafx.geom.RectBounds.makeEmpty, com.sun.javafx.geom.RectBounds.setBounds
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBounds(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMinZ, com.sun.javafx.geom.BaseBounds.getMaxX, com.sun.javafx.geom.BaseBounds.getMaxY
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setBounds(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 19
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBoundsAndSort(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.setBounds, com.sun.javafx.geom.BoxBounds.sortMinMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBoundsAndSort(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.setBoundsAndSort
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unionWith(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.isEmpty, com.sun.javafx.geom.BoxBounds.isEmpty, com.sun.javafx.geom.BoxBounds.setBounds, com.sun.javafx.geom.BaseBounds.getMinX, java.lang.Math.min и другие...
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unionWith(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.isEmpty, com.sun.javafx.geom.BoxBounds.setBounds, java.lang.Math.min, java.lang.Math.max и другие...
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.unionWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.add
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void intersectWith(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.intersectWith
        // Доступ к полям: com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void intersectWith(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.isEmpty, com.sun.javafx.geom.BaseBounds.isEmpty, com.sun.javafx.geom.BoxBounds.makeEmpty, com.sun.javafx.geom.BaseBounds.getMinX, java.lang.Math.max и другие...
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void intersectWith(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.isEmpty, com.sun.javafx.geom.BoxBounds.makeEmpty, java.lang.Math.max, java.lang.Math.min и другие...
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.isEmpty, com.sun.javafx.geom.BoxBounds.contains
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.isEmpty, com.sun.javafx.geom.BoxBounds.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.isEmpty
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.maxY, com.sun.javafx.geom.BoxBounds.minZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.isEmpty, com.sun.javafx.geom.BoxBounds.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.intersects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.isEmpty
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean intersects(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.isEmpty, com.sun.javafx.geom.BoxBounds.isEmpty, com.sun.javafx.geom.BaseBounds.getMaxX, com.sun.javafx.geom.BaseBounds.getMaxY, com.sun.javafx.geom.BaseBounds.getMaxZ и другие...
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean disjoint(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.disjoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean disjoint(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.isEmpty
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 25
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.maxY, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.maxZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void roundOut() {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.Math.floor, java.lang.Math.ceil
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void grow(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 37
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.maxY, com.sun.javafx.geom.BoxBounds.minZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds deriveWithPadding(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BoxBounds makeEmpty() {
        // Байткод инструкций: 20
        // Числовые константы: -1.0
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.maxZ, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void sortMinMax() {
        // Байткод инструкций: 52
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.maxY, com.sun.javafx.geom.BoxBounds.minZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translate(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.getMinX, com.sun.javafx.geom.BoxBounds.setMinX, com.sun.javafx.geom.BoxBounds.getMinY, com.sun.javafx.geom.BoxBounds.setMinY, com.sun.javafx.geom.BoxBounds.getMaxX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.Object.getClass, com.sun.javafx.geom.BoxBounds.getMinX, com.sun.javafx.geom.BoxBounds.getMinY, com.sun.javafx.geom.BoxBounds.getMinZ, com.sun.javafx.geom.BoxBounds.getMaxX и другие...
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 14
        // Доступ к полям: com.sun.javafx.geom.BoxBounds.minX, com.sun.javafx.geom.BoxBounds.minY, com.sun.javafx.geom.BoxBounds.minZ, com.sun.javafx.geom.BoxBounds.maxX, com.sun.javafx.geom.BoxBounds.maxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds makeEmpty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.makeEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
