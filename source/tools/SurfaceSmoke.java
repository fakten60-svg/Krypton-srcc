import com.krypton.clean.KryptonClean;
import com.krypton.clean.event.BlockUpdateEvent;
import com.krypton.clean.event.ChatEvent;
import com.krypton.clean.event.PacketEvent;
import com.krypton.clean.event.SoundEvent;
import com.krypton.clean.game.BlockPos;
import com.krypton.clean.game.BlockState;
import com.krypton.clean.game.Blocks;
import com.krypton.clean.game.ClientPlayerEntity;
import com.krypton.clean.game.MinecraftClient;
import com.krypton.clean.game.World;
import com.krypton.clean.gui.ClickGUI;
import com.krypton.clean.gui.ClickGUIScreen;
import com.krypton.clean.gui.Theme;
import com.krypton.clean.hud.HudEditorScreen;
import com.krypton.clean.hud.HudManager;
import com.krypton.clean.mixins.AttackMixin;
import com.krypton.clean.mixins.BlockBreakMixin;
import com.krypton.clean.mixins.BlockPlaceMixin;
import com.krypton.clean.mixins.BlockUpdateMixin;
import com.krypton.clean.mixins.CameraMixin;
import com.krypton.clean.mixins.ChatMixin;
import com.krypton.clean.mixins.ClientTickMixin;
import com.krypton.clean.mixins.EntityDeathMixin;
import com.krypton.clean.mixins.EntitySpawnMixin;
import com.krypton.clean.mixins.HudRenderMixin;
import com.krypton.clean.mixins.ItemUseMixin;
import com.krypton.clean.mixins.KeyboardMixin;
import com.krypton.clean.mixins.MixinContext;
import com.krypton.clean.mixins.MixinRegistry;
import com.krypton.clean.mixins.MouseMixin;
import com.krypton.clean.mixins.PacketMixin;
import com.krypton.clean.mixins.RecoveredMixin;
import com.krypton.clean.mixins.ScreenMixin;
import com.krypton.clean.mixins.WorldRenderMixin;
import com.krypton.clean.modules.Module;
import com.krypton.clean.render.Box;
import com.krypton.clean.render.RenderContext;
import com.krypton.clean.render.ScreenPos;
import com.krypton.clean.render.Vec3d;

import java.awt.Color;
import java.util.List;

public final class SurfaceSmoke {
    public static void main(String[] args) {
        MinecraftClient client = MinecraftClient.getInstance();
        World world = new World();
        ClientPlayerEntity player = new ClientPlayerEntity(1, "Surface");
        world.getPlayers().add(player);
        client.setWorld(world);
        client.setPlayer(player);

        List<Module> modules = KryptonClean.modules();
        Theme theme = new Theme();
        TestContext context = new TestContext(world);

        ClickGUIScreen clickGUI = new ClickGUIScreen(new ClickGUI(modules), theme);
        clickGUI.open();
        clickGUI.render(context);
        clickGUI.mouseClicked(200, 300, 0);
        clickGUI.mouseClicked(640, 20, 0);
        clickGUI.mouseClicked(640, 360, 0);
        clickGUI.keyPressed(259);
        clickGUI.charTyped('a');
        clickGUI.mouseScrolled(640, 360, 2.0);
        clickGUI.mouseDragged(640, 360);
        clickGUI.mouseReleased();
        clickGUI.close();

        HudManager hud = new HudManager(theme);
        hud.setEditing(true);
        hud.render(context, client, modules, 1.0f);
        hud.mouseClicked(20, 20, 0);
        hud.mouseDragged(40, 40);
        hud.mouseReleased();
        hud.pushNotification("surface test", 1);
        hud.render(context, client, modules, 1.0f);
        HudEditorScreen editor = new HudEditorScreen(hud);
        editor.open();
        editor.render(context, client, modules, 1.0f);
        editor.close();

        PacketEvent packet = new PacketEvent(PacketEvent.Direction.INCOMING, "Test");
        ChatEvent chat = new ChatEvent("hello");
        SoundEvent sound = new SoundEvent(new Vec3d(0, 0, 0), "test", 1.0f, 1.0f);
        BlockUpdateEvent block = new BlockUpdateEvent(new BlockPos(0, 0, 0), new BlockState(Blocks.AIR));
        ClientPlayerEntity entity = new ClientPlayerEntity(2, "MixinTarget");

        new ScreenMixin().handle(MixinContext.screen(clickGUI, context));
        new KeyboardMixin().handle(MixinContext.key(65, true));
        new KeyboardMixin().handle(MixinContext.key(65, false));
        new MouseMixin().handle(MixinContext.mouse(0, true));
        new MouseMixin().handle(MixinContext.mouse(0, false));
        new ClientTickMixin().handle(MixinContext.tick());
        new WorldRenderMixin().handle(MixinContext.render(context, 1.0f));
        new HudRenderMixin().handle(MixinContext.render2D(context));
        new PacketMixin().handle(MixinContext.packet(packet));
        new ChatMixin().handle(MixinContext.chat(chat));
        new EntitySpawnMixin().handle(MixinContext.entity(entity));
        new EntityDeathMixin().handle(MixinContext.death(entity));
        new AttackMixin().handle(MixinContext.attack(entity));
        new BlockUpdateMixin().handle(MixinContext.block(block));
        new BlockBreakMixin().handle(MixinContext.blockBreak(new BlockPos(0, 0, 0)));
        new BlockPlaceMixin().handle(MixinContext.blockPlace(new BlockPos(0, 0, 0)));
        new CameraMixin().handle(MixinContext.camera(0.0f, 0.0f));
        new ItemUseMixin().handle(MixinContext.use(com.krypton.clean.game.ItemStack.EMPTY));
        for (com.krypton.clean.mixins.MixinDescriptor descriptor : MixinRegistry.MIXINS) {
            new RecoveredMixin(descriptor.originalClass()).handle(MixinContext.tick());
        }

        System.out.println("SURFACE gui=" + (clickGUI.gui() != null)
                + " hud=" + hud.elements().size()
                + " mixins=" + MixinRegistry.MIXINS.size());
    }

    private static final class TestContext implements RenderContext {
        private final World world;

        private TestContext(World world) {
            this.world = world;
        }

        @Override
        public World world() {
            return world;
        }

        @Override
        public Vec3d cameraPos() {
            return new Vec3d(0, 0, 0);
        }

        @Override
        public void drawBox(Box box, Color outline, Color fill, boolean outlineEnabled, boolean fillEnabled) {
        }

        @Override
        public void drawBox(Box box, Color outline, Color fill, boolean outlineEnabled, boolean fillEnabled, float lineWidth) {
        }

        @Override
        public void drawLine(Vec3d from, Vec3d to, Color color, float width) {
        }

        @Override
        public void drawTracer(Vec3d from, Vec3d to, Color color, float width) {
        }

        @Override
        public void drawText(String text, Vec3d position, Color color, float scale, boolean shadow) {
        }

        @Override
        public void drawText(String text, Vec3d position, Color color, float scale, boolean shadow, boolean throughWalls) {
        }

        @Override
        public void drawCircle(Vec3d center, float radius, Color color, float width) {
        }

        @Override
        public void drawCylinder(Vec3d base, float radius, float height, Color color) {
        }

        @Override
        public void drawSphere(Vec3d center, float radius, Color color) {
        }

        @Override
        public void drawQuad(Vec3d a, Vec3d b, Vec3d c, Vec3d d, Color color) {
        }

        @Override
        public void draw2DRect(float x, float y, float width, float height, Color color) {
        }

        @Override
        public void draw2DOutline(float x, float y, float width, float height, Color color, float lineWidth) {
        }

        @Override
        public void draw2DLine(float x1, float y1, float x2, float y2, Color color, float lineWidth) {
        }

        @Override
        public void draw2DText(String text, float x, float y, Color color, float scale, boolean shadow) {
        }

        @Override
        public float textWidth(String text, float scale) {
            return text == null ? 0.0f : text.length() * 5.0f * scale;
        }

        @Override
        public int screenWidth() {
            return 1280;
        }

        @Override
        public int screenHeight() {
            return 720;
        }

        @Override
        public ScreenPos worldToScreen(Vec3d position) {
            return new ScreenPos(0.0f, 0.0f, true);
        }

        @Override
        public void setFog(Color color, float start, float end) {
        }

        @Override
        public void clearFog() {
        }
    }
}
