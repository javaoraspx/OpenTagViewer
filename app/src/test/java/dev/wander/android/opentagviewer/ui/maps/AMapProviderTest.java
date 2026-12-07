package dev.wander.android.opentagviewer.ui.maps;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.amap.api.maps.model.MyLocationStyle;

import org.junit.Test;

/**
 * 定位图层不能抢走镜头。
 *
 * <p>高德默认（LOCATION_TYPE_LOCATION_ROTATE）在每次定位更新时都把地图拉回蓝点。定位
 * 每隔几秒一次，用户拖着地图看周边就会被反复拽回当前位置。这里锁死选中的模式，
 * 免得以后有人「顺手」改回默认又把这个问题带回来。
 *
 * <p>点「我的位置」按钮主动回中走的是另一条显式 animateCamera 路径，与本测试无关，
 * 所以选 NO_CENTER 不会让用户失去主动回到自己所在处的能力。
 */
public class AMapProviderTest {

    @Test
    public void myLocationLayerFollowsTheDotButNeverMovesTheCamera() {
        final int chosen = AMapProvider.myLocationType();

        assertEquals("蓝点连续跟随，但不移动镜头",
                MyLocationStyle.LOCATION_TYPE_FOLLOW_NO_CENTER, chosen);

        assertTrue("不能退回会持续回中的默认 ROTATE 模式",
                chosen != MyLocationStyle.LOCATION_TYPE_LOCATION_ROTATE);
        assertTrue("不能退回会回中的 FOLLOW 模式",
                chosen != MyLocationStyle.LOCATION_TYPE_FOLLOW);
        assertTrue("不能退回单次定位后居中的 LOCATE 模式",
                chosen != MyLocationStyle.LOCATION_TYPE_LOCATE);
    }
}
