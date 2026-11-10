import java.io.IOException;
import java.io.InputStream;

public class 7T implements 3d {
   private final InputStream 0;

   public _T/* $VF was: 7T*/(InputStream var1) {
      if (var1 == null) {
         throw new NullPointerException("in");
      } else {
         this.0 = var1;
      }
   }

   @Override
   public int _/* $VF was: 3*/(byte[] var1, int var2, int var3) throws IOException {
      return this.0.read(var1, var2, var3);
   }

   @Override
   public boolean _/* $VF was: 5*/() {
      return true;
   }

   @Override
   public boolean _/* $VF was: 8*/() {
      return false;
   }

   @Override
   public long _/* $VF was: 1*/() {
      return -1L;
   }

   @Override
   public long _/* $VF was: 6*/(long var1) {
      return -1L;
   }

   @Override
   public long _/* $VF was: 0*/() {
      return -1L;
   }
}
