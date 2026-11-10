import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest;
import io.netty.handler.codec.socksx.v4.Socks4ClientDecoder;
import io.netty.handler.codec.socksx.v4.Socks4ClientEncoder;
import io.netty.handler.codec.socksx.v4.Socks4CommandResponse;
import io.netty.handler.codec.socksx.v4.Socks4CommandStatus;
import io.netty.handler.codec.socksx.v4.Socks4CommandType;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

public class 2S extends 2b {
   private static final String 6 = "socks4";
   private static final String 9 = "username";
   private final String 0;
   private String 7;
   private String 5;

   public _S/* $VF was: 2S*/(SocketAddress var1) {
      this(var1, null);
   }

   public _S/* $VF was: 2S*/(SocketAddress var1, String var2) {
      super(var1);
      if (var2 != null && var2.isEmpty()) {
         var2 = null;
      }

      this.0 = var2;
   }

   @Override
   public String _/* $VF was: 2*/() {
      return "socks4";
   }

   @Override
   public String _/* $VF was: 3*/() {
      return this.0 != null ? "username" : "none";
   }

   public String _/* $VF was: 5*/() {
      return this.0;
   }

   @Override
   protected void _/* $VF was: 3*/(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      String var3 = var1.name();
      Socks4ClientDecoder var4 = new Socks4ClientDecoder();
      var2.addBefore(var3, null, var4);
      this.7 = var2.context(var4).name();
      this.5 = this.7 + ".encoder";
      var2.addBefore(var3, this.5, Socks4ClientEncoder.INSTANCE);
   }

   @Override
   protected void _/* $VF was: 7*/(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      var2.remove(this.5);
   }

   @Override
   protected void _/* $VF was: 9*/(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      var2.remove(this.7);
   }

   @Override
   protected Object _/* $VF was: 8*/(ChannelHandlerContext var1) throws Exception {
      InetSocketAddress var2 = (InetSocketAddress)this.9();
      String var3;
      if (var2.isUnresolved()) {
         var3 = var2.getHostString();
      } else {
         var3 = var2.getAddress().getHostAddress();
      }

      return new DefaultSocks4CommandRequest(Socks4CommandType.CONNECT, var3, var2.getPort(), this.0 != null ? this.0 : "");
   }

   @Override
   protected boolean _/* $VF was: 2*/(ChannelHandlerContext var1, Object var2) throws Exception {
      Socks4CommandResponse var3 = (Socks4CommandResponse)var2;
      Socks4CommandStatus var4 = var3.status();
      if (var4 == Socks4CommandStatus.SUCCESS) {
         return true;
      } else {
         throw new 1v(this.4("status: " + var4));
      }
   }
}
