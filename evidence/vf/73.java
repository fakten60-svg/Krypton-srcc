public class 73 {
   public int 6;
   public int 9;
   public boolean 1;
   public float 0;
   public String 7;
   public String 3;
   public boolean 4;
   public int 2 = 3;

   public _3/* $VF was: 73*/() {
      this.6 = 0;
      this.1 = false;
      this.0 = 32768.0F;
      this.4 = false;
   }

   public boolean _/* $VF was: 5*/(String[] var1) {
      this.3 = null;
      3r[] var2 = new 3r[1];
      int var4 = var1.length;
      this.4 = false;
      this.9 = 0;
      this.7 = "";
      if (var4 >= 2 && !var1[1].equals("-h")) {
         for (int var3 = 1; var3 < var4; var3++) {
            if (var1[var3].charAt(0) == '-') {
               if (var1[var3].startsWith("-v")) {
                  this.4 = true;
                  if (var1[var3].length() > 2) {
                     try {
                        String var5 = var1[var3].substring(2);
                        this.2 = Integer.parseInt(var5);
                     } catch (NumberFormatException var6) {
                        System.err.println("Invalid verbose level. Using default.");
                     }
                  }

                  System.out.println("Verbose Activated (level " + this.2 + ")");
               } else {
                  if (!var1[var3].equals("-p")) {
                     return this.7();
                  }

                  if (++var3 == var4) {
                     System.out.println("Please specify an output filename after the -p option!");
                     System.exit(1);
                  }

                  this.7 = var1[var3];
               }
            } else {
               this.3 = var1[var3];
               System.out.println("FileName = " + var1[var3]);
               if (this.3 == null) {
                  return this.7();
               }
            }
         }

         return this.3 == null ? this.7() : true;
      } else {
         return this.7();
      }
   }

   public boolean _/* $VF was: 7*/() {
      System.out.println("JavaLayer Converter :");
      System.out.println("  -v[x]         verbose mode. ");
      System.out.println("                default = 2");
      System.out.println("  -p name    output as a PCM wave file");
      System.out.println("");
      System.out.println("  More info on http://www.javazoom.net");
      return false;
   }
}
