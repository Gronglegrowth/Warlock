package EsetKalenko.Warlock.common.item;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;

public class Incense extends Item {
    public boolean skipsTime; // when burned, does this go away when someone sleeps?

    public Incense(Properties properties) {
        super(properties);
    }

    // while burning, what does this do to creatures in range?
    public void incenseTick(LivingEntity target) {

    }

    // while burning, what smoke particle does this emit?
    public ParticleOptions getSmokeParticle() {
        return ParticleTypes.CAMPFIRE_COSY_SMOKE;
    }
}
