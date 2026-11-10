import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Line;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.DataLine.Info;

public class 2N extends 2u {
   private SourceDataLine 1 = null;
   private AudioFormat 3 = null;
   private byte[] 2 = new byte[4096];

   protected void _/* $VF was: 6*/(AudioFormat var1) {
      this.3 = var1;
   }

   protected AudioFormat _/* $VF was: 1*/() {
      if (this.3 == null) {
         3i var1 = this.4();
         this.3 = new AudioFormat(var1.5(), 16, var1.3(), true, false);
      }

      return this.3;
   }

   protected Info _/* $VF was: 0*/() {
      AudioFormat var1 = this.1();
      return new Info(SourceDataLine.class, var1);
   }

   public void _/* $VF was: 2*/(AudioFormat var1) throws 6w {
      if (!this.4()) {
         this.6(var1);
         this.7();
         this.9(true);
      }
   }

   @Override
   protected void _/* $VF was: 7*/() throws 6w {
   }

   protected void _/* $VF was: 9*/() throws 6w {
      Object var1 = null;

      try {
         Line var2 = AudioSystem.getLine(this.0());
         if (var2 instanceof SourceDataLine) {
            this.1 = (SourceDataLine)var2;
            this.1.open(this.3);
            this.1.start();
         }
      } catch (RuntimeException var3) {
         var1 = var3;
      } catch (LinkageError var4) {
         var1 = var4;
      } catch (LineUnavailableException var5) {
         var1 = var5;
      }

      if (this.1 == null) {
         throw new 6w("cannot obtain source audio line", (Throwable)var1);
      }
   }

   public int _/* $VF was: 3*/(AudioFormat var1, int var2) {
      return (int)(var2 * (var1.getSampleRate() * var1.getChannels() * var1.getSampleSizeInBits()) / 8000.0);
   }

   @Override
   protected void _/* $VF was: 3*/() {
      if (this.1 != null) {
         this.1.close();
      }
   }

   @Override
   protected void _/* $VF was: 3*/(short[] var1, int var2, int var3) throws 6w {
      if (this.1 == null) {
         this.9();
      }

      byte[] var4 = this.6(var1, var2, var3);
      this.1.write(var4, 0, var3 * 2);
   }

   protected byte[] _/* $VF was: 9*/(int var1) {
      if (this.2.length < var1) {
         this.2 = new byte[var1 + 1024];
      }

      return this.2;
   }

   protected byte[] _/* $VF was: 6*/(short[] var1, int var2, int var3) {
      byte[] var4 = this.9(var3 * 2);
      int var5 = 0;

      while (var3-- > 0) {
         short var6 = var1[var2++];
         var4[var5++] = (byte)var6;
         var4[var5++] = (byte)(var6 >>> 8);
      }

      return var4;
   }

   @Override
   protected void _/* $VF was: 5*/() {
      if (this.1 != null) {
         this.1.drain();
      }
   }

   @Override
   public int _/* $VF was: 6*/() {
      int var1 = 0;
      if (this.1 != null) {
         var1 = (int)(this.1.getMicrosecondPosition() / 1000L);
      }

      return var1;
   }

   public void _/* $VF was: 6*/() throws 6w {
      try {
         this.2(new AudioFormat(22050.0F, 16, 1, true, false));
         short[] var1 = new short[2205];
         this.9(var1, 0, var1.length);
         this.2();
         this.4();
      } catch (RuntimeException var2) {
         throw new 6w("Device test failed: " + var2);
      }
   }
}
