package com.onlynote.app.ui.theme

import android.os.Build
import android.view.RoundedCorner
import android.view.WindowInsets
import kotlin.math.sqrt

/**
 * Радиус нижнего скругления экрана в dp, если система его сообщает.
 *
 * У разных телефонов он разный: у нашего 135 px = 48 dp, у других бывает
 * 36 и 80. Зашивать число нельзя — на телефоне с большим радиусом элемент
 * срежется дугой. На Android 12+ система отдаёт радиус через инсеты окна;
 * на более старых API его нет, и тогда работает запасное значение.
 */
internal fun bottomCornerRadiusDp(insets: WindowInsets?, density: Float): Float? {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || insets == null || density <= 0f) return null
    val corner = insets.getRoundedCorner(RoundedCorner.POSITION_BOTTOM_LEFT) ?: return null
    val px = corner.radius
    if (px <= 0) return null
    return px / density
}

/**
 * Сколько нужно оставить от низа, чтобы элемент с боковым полем [sideDp]
 * не попал под дугу скругления.
 *
 * Дуга радиуса R задевает только углы: на вертикали в [sideDp] от края экран
 * кончается на R - sqrt(R^2 - (R - side)^2) выше низа. Добавляем [marginDp]
 * запаса. Если радиус неизвестен, берём [fallbackDp].
 */
internal fun cornerClearanceDp(
    radiusDp: Float?,
    sideDp: Float,
    fallbackDp: Float,
    marginDp: Float = 4f,
): Float {
    if (radiusDp == null || radiusDp <= sideDp) return fallbackDp
    val r = radiusDp
    val p = sideDp
    val needed = r - sqrt(r * r - (r - p) * (r - p)) + marginDp
    return maxOf(fallbackDp, needed)
}
