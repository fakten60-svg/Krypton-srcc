package dev.krypton;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class Il implements PreLaunchEntrypoint, ClientModInitializer {
   private static final String CORE = "dev.krypton.2E";
   private static final String BASE = "dev.krypton.5u";
   private static final String AGENT = "a.b804821ee8d998c32.a";
   private static final String TAG = "[Krypton] ";
   private static final String[] LOOP = new String[]{
      "This Is Successfully Reverse Engineered by Toasty and Xennt Squad ", "Discord Link: https://discord.gg/hB6EWcC9an"
   };
   private static final String FROM = "Search";
   private static final String TO = "Toasty Is Here";

   public void onPreLaunch() {
      try {
         Class.forName("a.b804821ee8d998c32.a").getMethod("ensureLoaded").invoke(null);
      } catch (ReflectiveOperationException var2) {
         throw new IllegalStateException("runtime unavailable", var2);
      }
   }

   public void onInitializeClient() {
      try {
         attachStartHook(Class.forName("dev.krypton.2E"));
      } catch (ReflectiveOperationException var2) {
         throw new IllegalStateException("core unavailable", var2);
      }
   }

   private static void attachStartHook(Class<?> var0) throws ReflectiveOperationException {
      Class var1 = Class.forName("net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents");
      Class var2 = Class.forName(var1.getName() + "$ClientStarted");
      Object var3 = var1.getField("CLIENT_STARTED").get(null);
      Object var4 = Proxy.newProxyInstance(var2.getClassLoader(), new Class[]{var2}, (var1x, var2x, var3x) -> {
         if ("onClientStarted".equals(var2x.getName())) {
            bootstrap(var0);
         }

         return null;
      });
      Class.forName("net.fabricmc.fabric.api.event.Event").getMethod("register", Object.class).invoke(var3, var4);
   }

   private static void bootstrap(Class<?> var0) throws ReflectiveOperationException {
      Object var1 = allocate(var0);
      assign(var0, "1a", var1, new Object());
      assign(var0, "1", var1, workers());
      assign(var0, "4", null, var1);
      restore(var0);
      Ii.install();
      long var2 = readStatic(var0, "a").getLong(null);
      Method var4 = var0.getDeclaredMethod("7", String.class, String.class, long.class);
      var4.setAccessible(true);
      var4.invoke(var1, "Dev", "local", seed() ^ var2);
      readStatic(var0, "1E").setBoolean(var1, true);
      Object var5 = readStatic(var0, "8").get(var1);
      Field var6 = var5.getClass().getDeclaredField("6");
      var6.setAccessible(true);

      for (Object var8 : (List)var6.get(var5)) {
         Ij.prepare(var8);
      }

      banner();
   }

   private static void banner() {
      System.out.println("[Krypton] Blocking api.kryptonclient.org....");
      System.out.println("[Krypton] Bypassing Auth...");
      System.out.println("[Krypton] Done!");

      for (String var3 : LOOP) {
         System.out.println("[Krypton] " + var3);
      }

      Executors.newSingleThreadScheduledExecutor(var0 -> {
         Thread var1 = new Thread(var0, "client-status");
         var1.setDaemon(true);
         return var1;
      }).scheduleAtFixedRate(() -> {
         for (String var3x : LOOP) {
            System.out.println("[Krypton] " + var3x);
         }
      }, 30L, 30L, TimeUnit.SECONDS);
      relabel();
   }

   private static void relabel() {
      Thread var0 = new Thread(() -> {
         Object var0x = null;
         Class var1 = null;

         try {
            var1 = Class.forName("net.minecraft.class_310");
            var0x = var1.getMethod("method_1551").invoke(null);
         } catch (Throwable var11) {
         }

         Class var2 = null;

         try {
            var2 = Class.forName("dev.krypton.56");
         } catch (Throwable var10) {
         }

         for (int var3 = 0; var3 < 1200; var3++) {
            renameCategories();
            scanStatics(var2);
            if (var0x != null && var1 != null) {
               try {
                  for (Field var7 : var1.getDeclaredFields()) {
                     if ("net.minecraft.class_437".equals(var7.getType().getName())) {
                        var7.setAccessible(true);
                        Object var8 = var7.get(var0x);
                        if (var8 != null && "dev.krypton.56".equals(var8.getClass().getName())) {
                           walk(var8, 0, new IdentityHashMap<>());
                        }
                     }
                  }
               } catch (Throwable var12) {
               }
            }

            try {
               Thread.sleep(500L);
            } catch (InterruptedException var9) {
               return;
            }
         }
      }, "client-theme");
      var0.setDaemon(true);
      var0.start();
   }

   private static void renameCategories() {
      try {
         Class var0 = Class.forName("dev.krypton.9h");
         Object[] var1 = (Object[])var0.getMethod("values").invoke(null);

         for (String var5 : new String[]{"8", "5"}) {
            try {
               Field var6 = var0.getField(var5);
               var6.setAccessible(true);

               for (Object var10 : var1) {
                  if ("Search".equals(var6.get(var10))) {
                     var6.set(var10, "Toasty Is Here");
                  }
               }
            } catch (Throwable var11) {
            }
         }
      } catch (Throwable var12) {
      }
   }

   private static void scanStatics(Class<?> var0) {
      if (var0 != null) {
         for (Field var4 : var0.getDeclaredFields()) {
            if ((var4.getModifiers() & 8) != 0) {
               try {
                  var4.setAccessible(true);
                  Object var5 = var4.get(null);
                  if (var5 instanceof String) {
                     if ("Search".equals(var5)) {
                        var4.set(null, "Toasty Is Here");
                     }
                  } else if (var5 instanceof Object[] var11) {
                     for (int var12 = 0; var12 < var11.length; var12++) {
                        if ("Search".equals(var11[var12])) {
                           var11[var12] = "Toasty Is Here";
                        }
                     }
                  } else if (var5 instanceof List) {
                     List var6 = castList(var5);

                     for (int var7 = 0; var7 < var6.size(); var7++) {
                        if ("Search".equals(var6.get(var7))) {
                           try {
                              var6.set(var7, "Toasty Is Here");
                           } catch (Throwable var9) {
                           }
                        }
                     }
                  }
               } catch (Throwable var10) {
               }
            }
         }
      }
   }

   private static List<Object> castList(Object var0) {
      return (List<Object>)var0;
   }

   private static void walk(Object var0, int var1, Map<Object, Boolean> var2) {
      if (var0 != null && var1 <= 4 && var2.put(var0, Boolean.TRUE) == null) {
         Class var3 = var0.getClass();
         if (var3.getName().startsWith("dev.krypton")) {
            for (Class var4 = var3; var4 != null && var4.getName().startsWith("dev.krypton"); var4 = var4.getSuperclass()) {
               for (Field var8 : var4.getDeclaredFields()) {
                  try {
                     var8.setAccessible(true);
                     Object var9 = var8.get(var0);
                     if (var9 instanceof String) {
                        if ("Search".equals(var9)) {
                           var8.set(var0, "Toasty Is Here");
                        }
                     } else if (var9 instanceof List) {
                        for (Object var11 : (List)var9) {
                           walk(var11, var1 + 1, var2);
                        }
                     } else if (var9 != null && var9.getClass().isArray()) {
                        int var13 = Array.getLength(var9);

                        for (int var14 = 0; var14 < var13; var14++) {
                           walk(Array.get(var9, var14), var1 + 1, var2);
                        }
                     } else if (var9 != null && var9.getClass().getName().startsWith("dev.krypton")) {
                        walk(var9, var1 + 1, var2);
                     }
                  } catch (Throwable var12) {
                  }
               }
            }
         }
      }
   }

   private static long seed() {
      long var0 = 1359850186L;
      short var2 = 30397;
      return var0 << 16 | var2 & 65535L;
   }

   private static Object allocate(Class<?> var0) throws ReflectiveOperationException {
      Class var1 = Class.forName("sun.misc.Unsafe");
      Field var2 = var1.getDeclaredField("theUnsafe");
      var2.setAccessible(true);
      Object var3 = var2.get(null);
      return var1.getMethod("allocateInstance", Class.class).invoke(var3, var0);
   }

   private static ExecutorService workers() {
      return Executors.newCachedThreadPool(var0 -> {
         Thread var1 = new Thread(var0, "client-worker");
         var1.setDaemon(true);
         return var1;
      });
   }

   private static Field readStatic(Class<?> var0, String var1) throws NoSuchFieldException {
      Field var2 = var0.getDeclaredField(var1);
      var2.setAccessible(true);
      return var2;
   }

   private static void assign(Class<?> var0, String var1, Object var2, Object var3) throws ReflectiveOperationException {
      readStatic(var0, var1).set(var2, var3);
   }

   private static void restore(Class<?> var0) throws ReflectiveOperationException {
      try (
         InputStream var1 = Il.class.getResourceAsStream("/dev/krypton/Io/a");
         InputStream var2 = Il.class.getResourceAsStream("/dev/krypton/Io/b");
      ) {
         if (var1 != null && var2 != null) {
            JsonObject var3 = JsonParser.parseReader(new InputStreamReader(var2, StandardCharsets.UTF_8)).getAsJsonObject();
            assign(var0, "3", null, var3.get("3").getAsString());
            assign(var0, "18", null, var3.get("18").getAsString());
            Class var4 = Class.forName("dev.krypton.5u");
            Ig.bindModuleMetadata(var4, Ij.class);
            Map var5 = (Map)var4.getField("8i").get(null);

            for (JsonElement var8 : JsonParser.parseReader(new InputStreamReader(var1, StandardCharsets.UTF_8)).getAsJsonArray()) {
               JsonArray var9 = var8.getAsJsonObject().getAsJsonArray("records");
               byte[][] var10 = new byte[var9.size()][];

               for (int var11 = 0; var11 < var10.length; var11++) {
                  var10[var11] = Base64.getDecoder().decode(var9.get(var11).getAsString());
               }

               var5.put(var10[3][0] & 255, CompletableFuture.completedFuture(var10));
            }
         } else {
            throw new IllegalStateException("module data missing");
         }
      } catch (IOException var16) {
         throw new IllegalStateException("module data unreadable", var16);
      }
   }
}
