package dev.krypton;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;

public final class Ih {
   private static Path directory;

   private Ih() {
   }

   public static synchronized Path library(String var0) {
      if (!var0.equals("e.dll") && !var0.equals("f.dll")) {
         throw new IllegalArgumentException("unexpected library: " + var0);
      } else {
         String var1 = System.getProperty("dev.krypton.p");
         if (var1 != null && !var1.isBlank()) {
            Path var2 = Path.of(var1).toAbsolutePath();
            return var0.equals("e.dll") ? var2 : var2.getParent().resolve(var0);
         } else {
            if (directory == null) {
               directory = extract();
            }

            return directory.resolve(var0);
         }
      }
   }

   private static Path extract() {
      String var0 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      String var1 = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
      if (var0.startsWith("windows") && (var1.equals("amd64") || var1.equals("x86_64"))) {
         try {
            String[] var2 = new String[]{"e.dll", "f.dll"};
            byte[][] var3 = new byte[var2.length][];
            MessageDigest var4 = MessageDigest.getInstance("SHA-256");

            for (int var5 = 0; var5 < var2.length; var5++) {
               String var6 = "/dev/krypton/Io/" + var2[var5];

               try (InputStream var7 = Ih.class.getResourceAsStream(var6)) {
                  if (var7 == null) {
                     throw new IOException("bundled library absent: " + var2[var5]);
                  }

                  var3[var5] = var7.readAllBytes();
                  var4.update(var3[var5]);
               }
            }

            Path var23 = Path.of(System.getProperty("java.io.tmpdir"), "dk", HexFormat.of().formatHex(var4.digest())).toAbsolutePath();
            Files.createDirectories(var23);

            for (int var24 = 0; var24 < var2.length; var24++) {
               Path var25 = var23.resolve(var2[var24]);
               if (!matches(var25, var3[var24])) {
                  Path var8 = Files.createTempFile(var23, var2[var24], ".tmp");

                  try {
                     Files.write(var8, var3[var24]);

                     try {
                        Files.move(var8, var25, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                     } catch (AtomicMoveNotSupportedException var18) {
                        Files.move(var8, var25, StandardCopyOption.REPLACE_EXISTING);
                     } catch (IOException var19) {
                        if (!matches(var25, var3[var24])) {
                           throw var19;
                        }
                     }

                     if (!matches(var25, var3[var24])) {
                        throw new IOException("library digest mismatch: " + var2[var24]);
                     }
                  } finally {
                     Files.deleteIfExists(var8);
                  }
               }
            }

            return var23;
         } catch (NoSuchAlgorithmException | IOException var22) {
            throw new IllegalStateException("native library staging failed", var22);
         }
      } else {
         throw new IllegalStateException("unsupported platform for native libraries");
      }
   }

   private static boolean matches(Path var0, byte[] var1) throws IOException, NoSuchAlgorithmException {
      if (Files.isRegularFile(var0) && Files.size(var0) == var1.length) {
         MessageDigest var2 = MessageDigest.getInstance("SHA-256");
         return MessageDigest.isEqual(var2.digest(Files.readAllBytes(var0)), var2.digest(var1));
      } else {
         return false;
      }
   }
}
