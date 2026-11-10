import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;

public class 3p {
   private final String 4;
   private final String 3;
   private final SocketAddress 2;
   private final SocketAddress 1;
   private String 7;

   public _p/* $VF was: 3p*/(String var1, String var2, SocketAddress var3, SocketAddress var4) {
      this.4 = (String)ObjectUtil.checkNotNull(var1, "protocol");
      this.3 = (String)ObjectUtil.checkNotNull(var2, "authScheme");
      this.2 = (SocketAddress)ObjectUtil.checkNotNull(var3, "proxyAddress");
      this.1 = (SocketAddress)ObjectUtil.checkNotNull(var4, "destinationAddress");
   }

   public String _/* $VF was: 4*/() {
      return this.4;
   }

   public String _/* $VF was: 5*/() {
      return this.3;
   }

   public SocketAddress _/* $VF was: 8*/() {
      return this.2;
   }

   public SocketAddress _/* $VF was: 4*/() {
      return this.1;
   }

   @Override
   public String toString() {
      if (this.7 != null) {
         return this.7;
      } else {
         StringBuilder var1 = new StringBuilder(128)
            .append(StringUtil.simpleClassName(this))
            .append('(')
            .append(this.4)
            .append(", ")
            .append(this.3)
            .append(", ")
            .append(this.2)
            .append(" => ")
            .append(this.1)
            .append(')');
         return this.7 = var1.toString();
      }
   }
}
