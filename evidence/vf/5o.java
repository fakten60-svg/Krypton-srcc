import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

public class 5o implements 1f {
   static byte 8 = 0;
   static byte 6f = 1;
   private static final int 4 = 433;
   private final int[] 61 = new int[433];
   private int 6x;
   private byte[] 6k = new byte[1732];
   private int 0;
   private int 6L;
   private int 6l;
   private int 6z = 0;
   private boolean 5;
   private final int[] 1 = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071};
   private final PushbackInputStream 9;
   private final 1e 2 = new 1e();
   private final byte[] 3 = new byte[4];
   private 3r[] 6 = new 3r[1];
   private byte[] 60 = null;
   private boolean 7 = true;

   public _o/* $VF was: 5o*/(InputStream var1) {
      if (var1 == null) {
         throw new NullPointerException("in");
      } else {
         BufferedInputStream var2 = new BufferedInputStream(var1);
         this.8(var2);
         this.7 = true;
         this.9 = new PushbackInputStream(var2, 1732);
         this.5();
      }
   }

   public int _/* $VF was: 0*/() {
      return this.6z;
   }

   private void _/* $VF was: 8*/(InputStream var1) {
      int var2 = -1;

      try {
         var1.mark(10);
         var2 = this.9(var1);
         this.6z = var2;
      } catch (IOException var14) {
      } finally {
         try {
            var1.reset();
         } catch (IOException var12) {
         }
      }

      try {
         if (var2 > 0) {
            this.60 = new byte[var2];
            var1.read(this.60, 0, this.60.length);
         }
      } catch (IOException var13) {
      }
   }

   private int _/* $VF was: 9*/(InputStream var1) throws IOException {
      byte[] var2 = new byte[4];
      int var3 = -10;
      var1.read(var2, 0, 3);
      if (var2[0] == 73 && var2[1] == 68 && var2[2] == 51) {
         var1.read(var2, 0, 3);
         byte var4 = var2[0];
         byte var5 = var2[1];
         var1.read(var2, 0, 4);
         var3 = (var2[0] << 21) + (var2[1] << 14) + (var2[2] << 7) + var2[3];
      }

      return var3 + 10;
   }

   public InputStream _/* $VF was: 4*/() {
      return this.60 == null ? null : new ByteArrayInputStream(this.60);
   }

   public void _/* $VF was: 8*/() throws 6R {
      try {
         this.9.close();
      } catch (IOException var2) {
         throw this.7(258, var2);
      }
   }

   public 1e _/* $VF was: 3*/() throws 6R {
      1e var1 = null;

      try {
         var1 = this.8();
         if (this.7) {
            var1.3(this.6k);
            this.7 = false;
         }
      } catch (6R var5) {
         if (var5.0() == 261) {
            try {
               this.5();
               var1 = this.8();
            } catch (6R var4) {
               if (var4.0() != 260) {
                  throw this.7(var4.0(), var4);
               }
            }
         } else if (var5.0() != 260) {
            throw this.7(var5.0(), var5);
         }
      }

      return var1;
   }

   private 1e _/* $VF was: 8*/() throws 6R {
      if (this.6x == -1) {
         this.7();
      }

      return this.2;
   }

   private void _/* $VF was: 7*/() throws 6R {
      this.2.1(this, this.6);
   }

   public void _/* $VF was: 6*/() throws 6R {
      if (this.0 == -1 && this.6L == -1 && this.6x > 0) {
         try {
            this.9.unread(this.6k, 0, this.6x);
         } catch (IOException var2) {
            throw this.0(258);
         }
      }
   }

   public void _/* $VF was: 5*/() {
      this.6x = -1;
      this.0 = -1;
      this.6L = -1;
   }

   public boolean _/* $VF was: 6*/(int var1) throws 6R {
      int var2 = this.1(this.3, 0, 4);
      int var3 = this.3[0] << 24 & 0xFF000000 | this.3[1] << 16 & 0xFF0000 | this.3[2] << 8 & 0xFF00 | this.3[3] << 0 & 0xFF;

      try {
         this.9.unread(this.3, 0, var2);
      } catch (IOException var5) {
      }

      boolean var4 = false;
      switch (var2) {
         case 0:
            var4 = true;
            break;
         case 4:
            var4 = this.8(var3, var1, this.6l);
      }

      return var4;
   }

   public int _/* $VF was: 6*/(int var1) {
      return this.0(var1);
   }

   public int _/* $VF was: 4*/(int var1) {
      return this.0(var1);
   }

   protected 6R _/* $VF was: 0*/(int var1) {
      return new 6R(var1, null);
   }

   protected 6R _/* $VF was: 7*/(int var1, Throwable var2) {
      return new 6R(var1, var2);
   }

   int _/* $VF was: 0*/(byte var1) throws 6R {
      int var4 = this.1(this.3, 0, 3);
      if (var4 != 3) {
         throw this.7(260, null);
      } else {
         int var3 = this.3[0] << 16 & 0xFF0000 | this.3[1] << 8 & 0xFF00 | this.3[2] << 0 & 0xFF;

         boolean var2;
         do {
            var3 <<= 8;
            if (this.1(this.3, 3, 1) != 1) {
               throw this.7(260, null);
            }

            var3 |= this.3[3] & 255;
            var2 = this.8(var3, var1, this.6l);
         } while (!var2);

         return var3;
      }
   }

   public boolean _/* $VF was: 8*/(int var1, int var2, int var3) {
      boolean var4 = false;
      if (var2 == 8) {
         var4 = (var1 & -2097152) == -2097152;
      } else {
         var4 = (var1 & -521216) == var3 && (var1 & 192) == 192 == this.5;
      }

      if (var4) {
         var4 = (var1 >>> 10 & 3) != 3;
      }

      if (var4) {
         var4 = (var1 >>> 17 & 3) != 0;
      }

      if (var4) {
         var4 = (var1 >>> 19 & 3) != 1;
      }

      return var4;
   }

   int _/* $VF was: 7*/(int var1) throws 6R {
      int var2 = 0;
      var2 = this.4(this.6k, 0, var1);
      this.6x = var1;
      this.0 = -1;
      this.6L = -1;
      return var2;
   }

   void _/* $VF was: 2*/() throws 6R {
      int var1 = 0;
      byte[] var2 = this.6k;
      int var3 = this.6x;

      for (byte var4 = 0; var4 < var3; var4 += 4) {
         boolean var5 = false;
         byte var6 = 0;
         byte var7 = 0;
         byte var8 = 0;
         byte var9 = 0;
         var6 = var2[var4];
         if (var4 + 1 < var3) {
            var7 = var2[var4 + 1];
         }

         if (var4 + 2 < var3) {
            var8 = var2[var4 + 2];
         }

         if (var4 + 3 < var3) {
            var9 = var2[var4 + 3];
         }

         this.61[var1++] = var6 << 24 & 0xFF000000 | var7 << 16 & 0xFF0000 | var8 << 8 & 0xFF00 | var9 & 255;
      }

      this.0 = 0;
      this.6L = 0;
   }

   public int _/* $VF was: 0*/(int var1) {
      int var2 = 0;
      int var3 = this.6L + var1;
      if (this.0 < 0) {
         this.0 = 0;
      }

      if (var3 <= 32) {
         var2 = this.61[this.0] >>> 32 - var3 & this.1[var1];
         if ((this.6L += var1) == 32) {
            this.6L = 0;
            this.0++;
         }

         return var2;
      } else {
         int var4 = this.61[this.0] & 65535;
         this.0++;
         int var5 = this.61[this.0] & -65536;
         var2 = var4 << 16 & -65536 | var5 >>> 16 & 65535;
         var2 >>>= 48 - var3;
         var2 &= this.1[var1];
         this.6L = var3 - 32;
         return var2;
      }
   }

   void _/* $VF was: 3*/(int var1) {
      this.6l = var1 & -193;
      this.5 = (var1 & 192) == 192;
   }

   private int _/* $VF was: 4*/(byte[] var1, int var2, int var3) throws 6R {
      int var4 = 0;

      try {
         while (var3 > 0) {
            int var5 = this.9.read(var1, var2, var3);
            if (var5 == -1) {
               while (var3-- > 0) {
                  var1[var2++] = 0;
               }
               break;
            }

            var4 += var5;
            var2 += var5;
            var3 -= var5;
         }

         return var4;
      } catch (IOException var6) {
         throw this.7(258, var6);
      }
   }

   private int _/* $VF was: 1*/(byte[] var1, int var2, int var3) throws 6R {
      int var4 = 0;

      try {
         while (var3 > 0) {
            int var5 = this.9.read(var1, var2, var3);
            if (var5 == -1) {
               break;
            }

            var4 += var5;
            var2 += var5;
            var3 -= var5;
         }

         return var4;
      } catch (IOException var6) {
         throw this.7(258, var6);
      }
   }
}
