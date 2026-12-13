package com.vcaddon;

import com.vcaddon.modules.*;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class VcAddon extends MeteorAddon {
    @Override
    public void onInitialize() {
        Modules.get().add(new AntiCrashElytra());
        Modules.get().add(new SlimeElytraFly());
        Modules.get().add(new AimAssist());
        Modules.get().add(new FpsOptimizer());
        Modules.get().add(new TiggerTiger());
        Modules.get().add(new ElytraSpeedBoost());
        Modules.get().add(new SoundLocator());
        Modules.get().add(new ValuableItemEsp());
    }

    @Override
    public String getGithub() {
        return "https://github.com/你的用户名/vc-addon";
    }
}
