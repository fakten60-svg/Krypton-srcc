public abstract class 9G {
   public abstract 1I _/* $VF was: 8*/() throws 6w;

   protected 1I _/* $VF was: 3*/(ClassLoader var1, String var2) throws ClassNotFoundException, IllegalAccessException, InstantiationException {
      Object var3 = null;
      Class var4 = null;
      if (var1 == null) {
         var4 = Class.forName(var2);
      } else {
         var4 = var1.loadClass(var2);
      }

      Object var5 = var4.newInstance();
      return (1I)var5;
   }
}
