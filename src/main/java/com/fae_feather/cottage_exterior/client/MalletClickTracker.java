package com.fae_feather.cottage_exterior.client;

import com.fae_feather.cottage_exterior.item.custom.MalletItem;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class MalletClickTracker {
  private static long tick;
  private static boolean attackDownLastTick;
  private static long lastClickTick = -1;

  private MalletClickTracker() {
  }

  public static void register() {
    ClientTickEvents.END_CLIENT_TICK.register(client -> {
      tick++;
      attackDownLastTick = client.options.attackKey.isPressed();
    });
    MalletItem.setFreshClickCheck(MalletClickTracker::consumeFreshClick);
  }

  private static boolean consumeFreshClick() {
    if (attackDownLastTick || lastClickTick == tick) {
      return false;
    }
    lastClickTick = tick;
    return true;
  }
}
