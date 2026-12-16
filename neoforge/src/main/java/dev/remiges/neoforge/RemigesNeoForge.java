package dev.remiges.neoforge;

import net.neoforged.fml.common.Mod;

import dev.remiges.Remiges;

@Mod(Remiges.MOD_ID)
public final class RemigesNeoForge {
    public RemigesNeoForge() {
        // Run our common setup.
        Remiges.init();
    }
}
