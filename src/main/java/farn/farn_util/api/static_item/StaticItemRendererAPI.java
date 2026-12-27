package farn.farn_util.api.static_item;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Disable Rotation and translate on ItemRenderer.class, purely clientside
 * Useful for render something like displaying item
 */
@Environment(EnvType.CLIENT)
public class StaticItemRendererAPI {

    private static boolean flag = false;

    @SuppressWarnings("unused")
    public static void setStaticItemRender(boolean bool) {
        flag = bool;
    }

    public static boolean isStaticItemRender() {
        return flag;
    }
}
