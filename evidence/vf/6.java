import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;

public class 6 {
   private static 9N 2 = null;

   public static Object _/* $VF was: 3*/(InputStream var0, Class var1) throws IOException {
      if (var1 == null) {
         throw new NullPointerException("cls");
      } else {
         Object var2 = 3(var0, var1);
         if (!var1.isInstance(var2)) {
            throw new InvalidObjectException("type of deserialized instance not of required class.");
         } else {
            return var2;
         }
      }
   }

   public static Object _/* $VF was: 7*/(InputStream var0) throws IOException {
      if (var0 == null) {
         throw new NullPointerException("in");
      } else {
         ObjectInputStream var1 = new ObjectInputStream(var0);

         try {
            return var1.readObject();
         } catch (ClassNotFoundException var4) {
            throw new InvalidClassException(var4.toString());
         }
      }
   }

   public static Object _/* $VF was: 6*/(InputStream var0, Class var1, int var2) throws IOException {
      if (var1 == null) {
         throw new NullPointerException("elemType");
      } else if (var2 < -1) {
         throw new IllegalArgumentException("length");
      } else {
         Object var3 = 7(var0);
         Class var4 = var3.getClass();
         if (!var4.isArray()) {
            throw new InvalidObjectException("object is not an array");
         } else {
            Class var5 = var4.getComponentType();
            if (var5 != var1) {
               throw new InvalidObjectException("unexpected array component type");
            } else {
               if (var2 != -1) {
                  int var6 = Array.getLength(var3);
                  if (var6 != var2) {
                     throw new InvalidObjectException("array length mismatch");
                  }
               }

               return var3;
            }
         }
      }
   }

   public static Object _/* $VF was: 9*/(String var0, Class var1, int var2) throws IOException {
      InputStream var3 = 9(var0);
      if (var3 == null) {
         throw new IOException("unable to load resource '" + var0 + "'");
      } else {
         return 6(var3, var1, var2);
      }
   }

   public static void _/* $VF was: 9*/(OutputStream var0, Object var1) throws IOException {
      if (var0 == null) {
         throw new NullPointerException("out");
      } else if (var1 == null) {
         throw new NullPointerException("obj");
      } else {
         ObjectOutputStream var2 = new ObjectOutputStream(var0);
         var2.writeObject(var1);
      }
   }

   public static synchronized void _/* $VF was: 3*/(9N var0) {
      2 = var0;
   }

   public static synchronized 9N _/* $VF was: 2*/() {
      return 2;
   }

   public static synchronized InputStream _/* $VF was: 9*/(String var0) {
      InputStream var1 = null;
      if (2 != null) {
         var1 = 2.6(var0);
      } else {
         Class<6> var2 = 6.class;
         var1 = var2.getResourceAsStream(var0);
      }

      return var1;
   }
}
