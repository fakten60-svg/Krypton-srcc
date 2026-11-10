import com.krypton.clean.KryptonClean;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.modules.Module;

public final class SmokeTest {
    public static void main(String[] args) {
        MinecraftClient client = MinecraftClient.getInstance();
        World world = new World();
        ClientPlayerEntity player = new ClientPlayerEntity(1, "Smoke");
        world.getPlayers().add(player);
        client.setWorld(world);
        client.setPlayer(player);

        int modules = 0;
        int settings = 0;
        int failures = 0;
        for (Module module : KryptonClean.modules()) {
            try {
                modules++;
                settings += module.getSettings().size();
                module.setEnabled(true);
                module.onTick();
                module.onWorldLeave();
                module.setEnabled(false);
            } catch (Throwable failure) {
                failures++;
                System.out.println("FAIL " + module.name + " -> " + failure);
                failure.printStackTrace(System.out);
            }
        }
        System.out.println("SMOKE modules=" + modules + " settings=" + settings + " failures=" + failures);
        if (modules != 87 || failures != 0) {
            System.exit(1);
        }
    }
}
