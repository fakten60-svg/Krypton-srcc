import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest;
import io.netty.handler.codec.socksx.v5.Socks5AddressType;
import io.netty.handler.codec.socksx.v5.Socks5AuthMethod;
import io.netty.handler.codec.socksx.v5.Socks5ClientEncoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponse;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandStatus;
import io.netty.handler.codec.socksx.v5.Socks5CommandType;
import io.netty.handler.codec.socksx.v5.Socks5InitialRequest;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponse;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Collections;

public class 2c extends 2b {
   private static final String 9 = "socks5";
   private static final String 5 = "password";
   private static final Socks5InitialRequest 8 = new DefaultSocks5InitialRequest(Collections.singletonList(Socks5AuthMethod.NO_AUTH));
   private static final Socks5InitialRequest 7 = new DefaultSocks5InitialRequest(Arrays.asList(Socks5AuthMethod.NO_AUTH, Socks5AuthMethod.PASSWORD));
   private final String 6;
   private final String 2;
   private String 3;
   private String 1;

   public _c/* $VF was: 2c*/(SocketAddress var1) {
      this(var1, null, null);
   }

   public _c/* $VF was: 2c*/(SocketAddress var1, String var2, String var3) {
      super(var1);
      if (var2 != null && var2.isEmpty()) {
         var2 = null;
      }

      if (var3 != null && var3.isEmpty()) {
         var3 = null;
      }

      this.6 = var2;
      this.2 = var3;
   }

   @Override
   public String _/* $VF was: 2*/() {
      return "socks5";
   }

   @Override
   public String _/* $VF was: 3*/() {
      return this.5() == Socks5AuthMethod.PASSWORD ? "password" : "none";
   }

   public String _/* $VF was: 7*/() {
      return this.6;
   }

   public String _/* $VF was: 1*/() {
      return this.2;
   }

   @Override
   protected void _/* $VF was: 3*/(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      String var3 = var1.name();
      Socks5InitialResponseDecoder var4 = new Socks5InitialResponseDecoder();
      var2.addBefore(var3, null, var4);
      this.3 = var2.context(var4).name();
      this.1 = this.3 + ".encoder";
      var2.addBefore(var3, this.1, Socks5ClientEncoder.DEFAULT);
   }

   @Override
   protected void _/* $VF was: 7*/(ChannelHandlerContext var1) throws Exception {
      var1.pipeline().remove(this.1);
   }

   @Override
   protected void _/* $VF was: 9*/(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      if (var2.context(this.3) != null) {
         var2.remove(this.3);
      }
   }

   @Override
   protected Object _/* $VF was: 8*/(ChannelHandlerContext var1) throws Exception {
      return this.5() == Socks5AuthMethod.PASSWORD ? 7 : 8;
   }

   @Override
   protected boolean _/* $VF was: 2*/(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof Socks5InitialResponse) {
         Socks5InitialResponse var7 = (Socks5InitialResponse)var2;
         Socks5AuthMethod var4 = this.5();
         Socks5AuthMethod var5 = var7.authMethod();
         if (var5 != Socks5AuthMethod.NO_AUTH && var5 != var4) {
            throw new 1v(this.4("unexpected authMethod: " + var7.authMethod()));
         } else {
            if (var5 == Socks5AuthMethod.NO_AUTH) {
               this.2(var1);
            } else {
               if (var5 != Socks5AuthMethod.PASSWORD) {
                  throw new Error();
               }

               var1.pipeline().replace(this.3, this.3, new Socks5PasswordAuthResponseDecoder());
               this.6(new DefaultSocks5PasswordAuthRequest(this.6 != null ? this.6 : "", this.2 != null ? this.2 : ""));
            }

            return false;
         }
      } else if (var2 instanceof Socks5PasswordAuthResponse) {
         Socks5PasswordAuthResponse var6 = (Socks5PasswordAuthResponse)var2;
         if (var6.status() != Socks5PasswordAuthStatus.SUCCESS) {
            throw new 1v(this.4("authStatus: " + var6.status()));
         } else {
            this.2(var1);
            return false;
         }
      } else {
         Socks5CommandResponse var3 = (Socks5CommandResponse)var2;
         if (var3.status() != Socks5CommandStatus.SUCCESS) {
            throw new 1v(this.4("status: " + var3.status()));
         } else {
            return true;
         }
      }
   }

   private Socks5AuthMethod _/* $VF was: 5*/() {
      Socks5AuthMethod var1;
      if (this.6 == null && this.2 == null) {
         var1 = Socks5AuthMethod.NO_AUTH;
      } else {
         var1 = Socks5AuthMethod.PASSWORD;
      }

      return var1;
   }

   private void _/* $VF was: 2*/(ChannelHandlerContext var1) throws Exception {
      InetSocketAddress var2 = (InetSocketAddress)this.9();
      Socks5AddressType var3;
      String var4;
      if (var2.isUnresolved()) {
         var3 = Socks5AddressType.DOMAIN;
         var4 = var2.getHostString();
      } else {
         var4 = var2.getAddress().getHostAddress();
         if (NetUtil.isValidIpV4Address(var4)) {
            var3 = Socks5AddressType.IPv4;
         } else {
            if (!NetUtil.isValidIpV6Address(var4)) {
               throw new 1v(this.4("unknown address type: " + StringUtil.simpleClassName(var4)));
            }

            var3 = Socks5AddressType.IPv6;
         }
      }

      var1.pipeline().replace(this.3, this.3, new Socks5CommandResponseDecoder());
      this.6(new DefaultSocks5CommandRequest(Socks5CommandType.CONNECT, var3, var4, var2.getPort()));
   }
}
