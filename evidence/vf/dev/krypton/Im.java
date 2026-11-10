package dev.krypton;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfig;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.Config;

public final class Im implements IMixinConfigPlugin {
   public void onLoad(String var1) {
   }

   public String getRefMapperConfig() {
      return null;
   }

   public boolean shouldApplyMixin(String var1, String var2) {
      return true;
   }

   public void acceptTargets(Set<String> var1, Set<String> var2) {
   }

   public List<String> getMixins() {
      try {
         Field var1 = Config.class.getDeclaredField("allConfigs");
         var1.setAccessible(true);
         Map var2 = (Map)var1.get(null);
         Config var3 = (Config)var2.get("client.mixins.json");
         if (var3 == null) {
            throw new IllegalStateException("mixin configuration not found");
         } else {
            IMixinConfig var4 = var3.getConfig();
            Field var5 = var4.getClass().getDeclaredField("mixinPackage");
            var5.setAccessible(true);
            var5.set(var4, "");
            return null;
         }
      } catch (ReflectiveOperationException var6) {
         throw new IllegalStateException("mixin package setup failed", var6);
      }
   }

   public void preApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
   }

   public void postApply(String var1, ClassNode var2, String var3, IMixinInfo var4) {
   }
}
