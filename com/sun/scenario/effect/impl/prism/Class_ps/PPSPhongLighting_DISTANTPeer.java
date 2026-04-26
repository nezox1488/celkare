package com.sun.scenario.effect.impl.prism.ps;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/ps/PPSPhongLighting_DISTANTPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PPSPhongLighting_DISTANTPeer extends com.sun.scenario.effect.impl.prism.ps.PPSTwoSamplerPeer {

    // ========== ПОЛЯ ==========
    private java.nio.FloatBuffer kvals;

    // ========== МЕТОДЫ ==========

    public PPSPhongLighting_DISTANTPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSTwoSamplerPeer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.scenario.effect.PhongLighting getEffect() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSTwoSamplerPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getSurfaceScale() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getSurfaceScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getDiffuseConstant() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getDiffuseConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getSpecularConstant() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getSpecularConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getSpecularExponent() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getSpecularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float[] getNormalizedLightPosition() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.Light.getNormalizedLightPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getLightPosition() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.PointLight.getX, com.sun.scenario.effect.light.PointLight.getY, com.sun.scenario.effect.light.PointLight.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float[] getLightColor() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.Light.getColor, com.sun.scenario.effect.Color4f.getPremultipliedRGBComponents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getLightSpecularExponent() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.SpotLight.getSpecularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float[] getNormalizedLightDirection() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect, com.sun.scenario.effect.PhongLighting.getLight, com.sun.scenario.effect.light.SpotLight.getNormalizedLightDirection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.FloatBuffer getKvals() {
        // Байткод инструкций: 180
        // Числовые константы: -1.0, -2.0, -1.0, -1.0, -2.0 и еще 2
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getInputNativeBounds, com.sun.scenario.effect.impl.BufferUtil.newFloatBuffer, java.nio.FloatBuffer.clear, com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getSurfaceScale, java.nio.FloatBuffer.put и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.kvals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getKvalsArrayLength() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean isSamplerLinear(int arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.prism.ps.Shader createShader() {
        // Байткод инструкций: 65
        // Строковые константы: "bumpImg", "origImg", "normalizedLightPosition" и еще 5
        // Вызовы методов: java.util.HashMap.<init>, java.lang.Integer.valueOf, java.util.HashMap.put, com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getRenderer, com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getShaderName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void updateShader(com.sun.prism.ps.Shader arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "normalizedLightPosition", "specularExponent", "kvals" и еще 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getNormalizedLightPosition, com.sun.prism.ps.Shader.setConstant, com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getSpecularExponent, com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getKvals, com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getKvalsArrayLength и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSPhongLighting_DISTANTPeer.getEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
