import java.io.IOException;
import java.io.RandomAccessFile;

public class 7p {
   public static final int 28 = 0;
   public static final int 2 = 1;
   public static final int 9 = 2;
   public static final int 7 = 3;
   public static final int 1 = 4;
   public static final int 5 = 5;
   public static final int 3 = 6;
   public static final int 26 = 0;
   public static final int 6 = 1;
   public static final int 2X = 2;
   private 0I 0;
   protected int 8;
   protected RandomAccessFile 4 = null;

   public _p/* $VF was: 7p*/() {
      this.8 = 0;
      this.0 = new 0I(this);
      this.0.8 = 2("RIFF");
      this.0.5 = 0;
   }

   public int _/* $VF was: 1*/() {
      return this.8;
   }

   public int _/* $VF was: 7*/(String var1, int var2) {
      int var3 = 0;
      if (this.8 != 0) {
         var3 = this.6();
      }

      if (var3 == 0) {
         switch (var2) {
            case 1:
               try {
                  this.4 = new RandomAccessFile(var1, "rw");

                  try {
                     byte[] var13 = new byte[8];
                     var13[0] = (byte)(this.0.8 >>> 24 & 0xFF);
                     var13[1] = (byte)(this.0.8 >>> 16 & 0xFF);
                     var13[2] = (byte)(this.0.8 >>> 8 & 0xFF);
                     var13[3] = (byte)(this.0.8 & 0xFF);
                     byte var5 = (byte)(this.0.5 >>> 24 & 0xFF);
                     byte var6 = (byte)(this.0.5 >>> 16 & 0xFF);
                     byte var7 = (byte)(this.0.5 >>> 8 & 0xFF);
                     byte var8 = (byte)(this.0.5 & 0xFF);
                     var13[4] = var8;
                     var13[5] = var7;
                     var13[6] = var6;
                     var13[7] = var5;
                     this.4.write(var13, 0, 8);
                     this.8 = 1;
                  } catch (IOException var11) {
                     this.4.close();
                     this.8 = 0;
                  }
               } catch (IOException var12) {
                  this.8 = 0;
                  var3 = 3;
               }
               break;
            case 2:
               try {
                  this.4 = new RandomAccessFile(var1, "r");

                  try {
                     byte[] var4 = new byte[8];
                     this.4.read(var4, 0, 8);
                     this.8 = 2;
                     this.0.8 = var4[0] << 24 & 0xFF000000 | var4[1] << 16 & 0xFF0000 | var4[2] << 8 & 0xFF00 | var4[3] & 255;
                     this.0.5 = var4[4] << 24 & 0xFF000000 | var4[5] << 16 & 0xFF0000 | var4[6] << 8 & 0xFF00 | var4[7] & 255;
                  } catch (IOException var9) {
                     this.4.close();
                     this.8 = 0;
                  }
               } catch (IOException var10) {
                  this.8 = 0;
                  var3 = 3;
               }
               break;
            default:
               var3 = 4;
         }
      }

      return var3;
   }

   public int _/* $VF was: 6*/(byte[] var1, int var2) {
      if (this.8 != 1) {
         return 4;
      } else {
         try {
            this.4.write(var1, 0, var2);
            this.8 = 1;
         } catch (IOException var4) {
            return 3;
         }

         this.0.5 += var2;
         return 0;
      }
   }

   public int _/* $VF was: 8*/(short[] var1, int var2) {
      byte[] var3 = new byte[var2];
      int var4 = 0;

      for (byte var5 = 0; var5 < var2; var5 += 2) {
         var3[var5] = (byte)(var1[var4] & 255);
         var3[var5 + 1] = (byte)(var1[var4++] >>> 8 & 0xFF);
      }

      if (this.8 != 1) {
         return 4;
      } else {
         try {
            this.4.write(var3, 0, var2);
            this.8 = 1;
         } catch (IOException var6) {
            return 3;
         }

         this.0.5 += var2;
         return 0;
      }
   }

   public int _/* $VF was: 6*/(0I var1, int var2) {
      byte[] var3 = new byte[8];
      var3[0] = (byte)(var1.8 >>> 24 & 0xFF);
      var3[1] = (byte)(var1.8 >>> 16 & 0xFF);
      var3[2] = (byte)(var1.8 >>> 8 & 0xFF);
      var3[3] = (byte)(var1.8 & 0xFF);
      byte var4 = (byte)(var1.5 >>> 24 & 0xFF);
      byte var5 = (byte)(var1.5 >>> 16 & 0xFF);
      byte var6 = (byte)(var1.5 >>> 8 & 0xFF);
      byte var7 = (byte)(var1.5 & 0xFF);
      var3[4] = var7;
      var3[5] = var6;
      var3[6] = var5;
      var3[7] = var4;
      if (this.8 != 1) {
         return 4;
      } else {
         try {
            this.4.write(var3, 0, var2);
            this.8 = 1;
         } catch (IOException var9) {
            return 3;
         }

         this.0.5 += var2;
         return 0;
      }
   }

   public int _/* $VF was: 0*/(short var1, int var2) {
      short var3 = (short)(var1 >>> 8 & 0xFF | var1 << 8 & 0xFF00);
      if (this.8 != 1) {
         return 4;
      } else {
         try {
            this.4.writeShort(var3);
            this.8 = 1;
         } catch (IOException var5) {
            return 3;
         }

         this.0.5 += var2;
         return 0;
      }
   }

   public int _/* $VF was: 6*/(int var1, int var2) {
      short var3 = (short)(var1 >>> 16 & 65535);
      short var4 = (short)(var1 & 65535);
      short var5 = (short)(var3 >>> 8 & 0xFF | var3 << 8 & 0xFF00);
      short var6 = (short)(var4 >>> 8 & 0xFF | var4 << 8 & 0xFF00);
      int var7 = var6 << 16 & -65536 | var5 & '\uffff';
      if (this.8 != 1) {
         return 4;
      } else {
         try {
            this.4.writeInt(var7);
            this.8 = 1;
         } catch (IOException var9) {
            return 3;
         }

         this.0.5 += var2;
         return 0;
      }
   }

   public int _/* $VF was: 1*/(byte[] var1, int var2) {
      byte var3 = 0;

      try {
         this.4.read(var1, 0, var2);
      } catch (IOException var5) {
         var3 = 3;
      }

      return var3;
   }

   public int _/* $VF was: 9*/(String var1, int var2) {
      byte var3 = 0;
      int var4 = 0;

      try {
         while (var2-- != 0) {
            var3 = this.4.readByte();
            if (var3 != var1.charAt(var4++)) {
               return 3;
            }
         }

         return 0;
      } catch (IOException var6) {
         return 3;
      }
   }

   public int _/* $VF was: 6*/() {
      byte var1 = 0;
      switch (this.8) {
         case 1:
            try {
               this.4.seek(0L);

               try {
                  byte[] var2 = new byte[8];
                  var2[0] = (byte)(this.0.8 >>> 24 & 0xFF);
                  var2[1] = (byte)(this.0.8 >>> 16 & 0xFF);
                  var2[2] = (byte)(this.0.8 >>> 8 & 0xFF);
                  var2[3] = (byte)(this.0.8 & 0xFF);
                  var2[7] = (byte)(this.0.5 >>> 24 & 0xFF);
                  var2[6] = (byte)(this.0.5 >>> 16 & 0xFF);
                  var2[5] = (byte)(this.0.5 >>> 8 & 0xFF);
                  var2[4] = (byte)(this.0.5 & 0xFF);
                  this.4.write(var2, 0, 8);
                  this.4.close();
               } catch (IOException var4) {
                  var1 = 3;
               }
            } catch (IOException var5) {
               var1 = 3;
            }
            break;
         case 2:
            try {
               this.4.close();
            } catch (IOException var3) {
               var1 = 3;
            }
      }

      this.4 = null;
      this.8 = 0;
      return var1;
   }

   public long _/* $VF was: 7*/() {
      long var1;
      try {
         var1 = this.4.getFilePointer();
      } catch (IOException var4) {
         var1 = -1L;
      }

      return var1;
   }

   public int _/* $VF was: 1*/(long var1, 0I var3, int var4) {
      if (this.4 == null) {
         return 4;
      } else {
         try {
            this.4.seek(var1);
         } catch (IOException var6) {
            return 3;
         }

         return this.6(var3, var4);
      }
   }

   public int _/* $VF was: 8*/(long var1, byte[] var3, int var4) {
      if (this.4 == null) {
         return 4;
      } else {
         try {
            this.4.seek(var1);
         } catch (IOException var6) {
            return 3;
         }

         return this.6(var3, var4);
      }
   }

   protected int _/* $VF was: 9*/(long var1) {
      byte var3;
      try {
         this.4.seek(var1);
         var3 = 0;
      } catch (IOException var5) {
         var3 = 3;
      }

      return var3;
   }

   private String _/* $VF was: 5*/(int var1) {
      switch (var1) {
         case 0:
            return "DDC_SUCCESS";
         case 1:
            return "DDC_FAILURE";
         case 2:
            return "DDC_OUT_OF_MEMORY";
         case 3:
            return "DDC_FILE_ERROR";
         case 4:
            return "DDC_INVALID_CALL";
         case 5:
            return "DDC_USER_ABORT";
         case 6:
            return "DDC_INVALID_FILE";
         default:
            return "Unknown Error";
      }
   }

   public static int _/* $VF was: 2*/(String var0) {
      byte[] var1 = new byte[]{32, 32, 32, 32};
      var0.getBytes(0, 4, var1, 0);
      return var1[0] << 24 & 0xFF000000 | var1[1] << 16 & 0xFF0000 | var1[2] << 8 & 0xFF00 | var1[3] & 0xFF;
   }
}
