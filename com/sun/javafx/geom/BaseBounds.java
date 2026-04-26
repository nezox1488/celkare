package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/BaseBounds.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseBounds {

    // ========== МЕТОДЫ ==========

    BaseBounds() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.javafx.geom.BaseBounds copy();

    public abstract boolean is2D();

    public abstract com.sun.javafx.geom.BaseBounds$BoundsType getBoundsType();

    public abstract float getWidth();

    public abstract float getHeight();

    public abstract float getDepth();

    public abstract float getMinX();

    public abstract float getMinY();

    public abstract float getMinZ();

    public abstract float getMaxX();

    public abstract float getMaxY();

    public abstract float getMaxZ();

    public abstract void translate(float arg0, float arg1, float arg2);

    public abstract com.sun.javafx.geom.Vec2f getMin(com.sun.javafx.geom.Vec2f arg0);

    public abstract com.sun.javafx.geom.Vec2f getMax(com.sun.javafx.geom.Vec2f arg0);

    public abstract com.sun.javafx.geom.Vec3f getMin(com.sun.javafx.geom.Vec3f arg0);

    public abstract com.sun.javafx.geom.Vec3f getMax(com.sun.javafx.geom.Vec3f arg0);

    public abstract com.sun.javafx.geom.BaseBounds deriveWithUnion(com.sun.javafx.geom.BaseBounds arg0);

    public abstract com.sun.javafx.geom.BaseBounds deriveWithNewBounds(com.sun.javafx.geom.Rectangle arg0);

    public abstract com.sun.javafx.geom.BaseBounds deriveWithNewBounds(com.sun.javafx.geom.BaseBounds arg0);

    public abstract com.sun.javafx.geom.BaseBounds deriveWithNewBounds(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5);

    public abstract com.sun.javafx.geom.BaseBounds deriveWithNewBoundsAndSort(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5);

    public abstract com.sun.javafx.geom.BaseBounds deriveWithPadding(float arg0, float arg1, float arg2);

    public abstract void intersectWith(com.sun.javafx.geom.Rectangle arg0);

    public abstract void intersectWith(com.sun.javafx.geom.BaseBounds arg0);

    public abstract void intersectWith(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5);

    public abstract void setBoundsAndSort(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1);

    public abstract void setBoundsAndSort(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5);

    public abstract void add(com.sun.javafx.geom.Point2D arg0);

    public abstract void add(float arg0, float arg1, float arg2);

    public abstract boolean contains(com.sun.javafx.geom.Point2D arg0);

    public abstract boolean contains(float arg0, float arg1);

    public abstract boolean intersects(float arg0, float arg1, float arg2, float arg3);

    public abstract boolean isEmpty();

    public abstract void roundOut();

    public abstract com.sun.javafx.geom.RectBounds flattenInto(com.sun.javafx.geom.RectBounds arg0);

    public abstract com.sun.javafx.geom.BaseBounds makeEmpty();

    public abstract boolean disjoint(float arg0, float arg1, float arg2, float arg3);

    protected abstract void sortMinMax();

    public static com.sun.javafx.geom.BaseBounds getInstance(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.getInstance, com.sun.javafx.geom.BoxBounds.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.BaseBounds getInstance(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
