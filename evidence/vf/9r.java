public class 9r extends 9G {
   private boolean 3 = false;
   private static final String 7 = "2N";

   @Override
   public synchronized 1I _/* $VF was: 8*/() throws 6w {
      if (!this.3) {
         this.0();
         this.3 = true;
      }

      try {
         return this.4();
      } catch (Exception var2) {
         throw new 6w("unable to create JavaSound device: " + var2);
      } catch (LinkageError var3) {
         throw new 6w("unable to create JavaSound device: " + var3);
      }
   }

   protected 2N _/* $VF was: 4*/() throws 6w {
      ClassLoader var1 = this.getClass().getClassLoader();

      try {
         return (2N)this.3(var1, "2N");
      } catch (Exception var3) {
         throw new 6w("Cannot create JavaSound device", var3);
      } catch (LinkageError var4) {
         throw new 6w("Cannot create JavaSound device", var4);
      }
   }

   public void _/* $VF was: 0*/() throws 6w {
      2N var1 = this.4();
      var1.6();
   }
}
