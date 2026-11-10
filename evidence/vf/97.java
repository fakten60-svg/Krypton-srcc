import java.io.IOException;

public class 97 {
   private float[] 88;
   private float[] 8C;
   private float[] 8M;
   private int 5;
   private float[] 82;
   private int 8W;
   private float 8l;
   private float[] 8T;
   private float[] 8q = new float[32];
   private static final double 8Y = Math.PI;
   private static final float 8 = (float)(1.0 / (2.0 * Math.cos(0.04908738521234052)));
   private static final float 2 = (float)(1.0 / (2.0 * Math.cos(0.14726215563702155)));
   private static final float 3 = (float)(1.0 / (2.0 * Math.cos(0.2454369260617026)));
   private static final float 8H = (float)(1.0 / (2.0 * Math.cos(0.3436116964863836)));
   private static final float 8D = (float)(1.0 / (2.0 * Math.cos(0.44178646691106466)));
   private static final float 8a = (float)(1.0 / (2.0 * Math.cos(0.5399612373357456)));
   private static final float 85 = (float)(1.0 / (2.0 * Math.cos(0.6381360077604268)));
   private static final float 9 = (float)(1.0 / (2.0 * Math.cos(0.7363107781851077)));
   private static final float 8e = (float)(1.0 / (2.0 * Math.cos(0.8344855486097889)));
   private static final float 7 = (float)(1.0 / (2.0 * Math.cos(0.9326603190344698)));
   private static final float 8S = (float)(1.0 / (2.0 * Math.cos(1.030835089459151)));
   private static final float 8A = (float)(1.0 / (2.0 * Math.cos(1.1290098598838318)));
   private static final float 6 = (float)(1.0 / (2.0 * Math.cos(1.227184630308513)));
   private static final float 8_ = (float)(1.0 / (2.0 * Math.cos(1.325359400733194)));
   private static final float 83 = (float)(1.0 / (2.0 * Math.cos(1.423534171157875)));
   private static final float 4 = (float)(1.0 / (2.0 * Math.cos(1.521708941582556)));
   private static final float 8w = (float)(1.0 / (2.0 * Math.cos(0.09817477042468103)));
   private static final float 8N = (float)(1.0 / (2.0 * Math.cos(0.2945243112740431)));
   private static final float 8U = (float)(1.0 / (2.0 * Math.cos(0.4908738521234052)));
   private static final float 8R = (float)(1.0 / (2.0 * Math.cos(0.6872233929727672)));
   private static final float 1 = (float)(1.0 / (2.0 * Math.cos(0.8835729338221293)));
   private static final float 87 = (float)(1.0 / (2.0 * Math.cos(1.0799224746714913)));
   private static final float 8L = (float)(1.0 / (2.0 * Math.cos(1.2762720155208536)));
   private static final float 8O = (float)(1.0 / (2.0 * Math.cos(1.4726215563702154)));
   private static final float 8Z = (float)(1.0 / (2.0 * Math.cos(Math.PI / 16)));
   private static final float 0 = (float)(1.0 / (2.0 * Math.cos(0.5890486225480862)));
   private static final float 8F = (float)(1.0 / (2.0 * Math.cos(0.9817477042468103)));
   private static final float 8n = (float)(1.0 / (2.0 * Math.cos(1.3744467859455345)));
   private static final float 8b = (float)(1.0 / (2.0 * Math.cos(Math.PI / 8)));
   private static final float 8E = (float)(1.0 / (2.0 * Math.cos(Math.PI * 3.0 / 8.0)));
   private static final float 8k = (float)(1.0 / (2.0 * Math.cos(Math.PI / 4)));
   private static float[] 8B = null;
   private static float[][] 8i = (float[][])null;

   public _7/* $VF was: 97*/(int var1, float var2, float[] var3) {
      if (8B == null) {
         8B = 6();
         8i = 2(8B, 16);
      }

      this.88 = new float[512];
      this.8C = new float[512];
      this.82 = new float[32];
      this.8W = var1;
      this.8l = var2;
      this.0(this.8T);
      this.2();
   }

   public void _/* $VF was: 0*/(float[] var1) {
      this.8T = var1;
      if (this.8T == null) {
         this.8T = new float[32];

         for (int var2 = 0; var2 < 32; var2++) {
            this.8T[var2] = 1.0F;
         }
      }

      if (this.8T.length < 32) {
         throw new IllegalArgumentException("eq0");
      }
   }

   public void _/* $VF was: 2*/() {
      for (int var1 = 0; var1 < 512; var1++) {
         this.88[var1] = this.8C[var1] = 0.0F;
      }

      for (int var2 = 0; var2 < 32; var2++) {
         this.82[var2] = 0.0F;
      }

      this.8M = this.88;
      this.5 = 15;
   }

   public void _/* $VF was: 6*/(float var1, int var2) {
      this.82[var2] = this.8T[var2] * var1;
   }

   public void _/* $VF was: 2*/(float[] var1) {
      for (int var2 = 31; var2 >= 0; var2--) {
         this.82[var2] = var1[var2] * this.8T[var2];
      }
   }

   private void _/* $VF was: 3*/() {
      float var32 = 0.0F;
      float var31 = 0.0F;
      float var30 = 0.0F;
      float var29 = 0.0F;
      float var28 = 0.0F;
      float var27 = 0.0F;
      float var26 = 0.0F;
      float var25 = 0.0F;
      float var24 = 0.0F;
      float var23 = 0.0F;
      float var22 = 0.0F;
      float var21 = 0.0F;
      float var20 = 0.0F;
      float var19 = 0.0F;
      float var18 = 0.0F;
      float var17 = 0.0F;
      float var16 = 0.0F;
      float var15 = 0.0F;
      float var14 = 0.0F;
      float var13 = 0.0F;
      float var12 = 0.0F;
      float var11 = 0.0F;
      float var10 = 0.0F;
      float var9 = 0.0F;
      float var8 = 0.0F;
      float var7 = 0.0F;
      float var6 = 0.0F;
      float var5 = 0.0F;
      float var4 = 0.0F;
      float var3 = 0.0F;
      float var2 = 0.0F;
      float var1 = 0.0F;
      float[] var33 = this.82;
      float var34 = var33[0];
      float var35 = var33[1];
      float var36 = var33[2];
      float var37 = var33[3];
      float var38 = var33[4];
      float var39 = var33[5];
      float var40 = var33[6];
      float var41 = var33[7];
      float var42 = var33[8];
      float var43 = var33[9];
      float var44 = var33[10];
      float var45 = var33[11];
      float var46 = var33[12];
      float var47 = var33[13];
      float var48 = var33[14];
      float var49 = var33[15];
      float var50 = var33[16];
      float var51 = var33[17];
      float var52 = var33[18];
      float var53 = var33[19];
      float var54 = var33[20];
      float var55 = var33[21];
      float var56 = var33[22];
      float var57 = var33[23];
      float var58 = var33[24];
      float var59 = var33[25];
      float var60 = var33[26];
      float var61 = var33[27];
      float var62 = var33[28];
      float var63 = var33[29];
      float var64 = var33[30];
      float var65 = var33[31];
      float var66 = var34 + var65;
      float var67 = var35 + var64;
      float var68 = var36 + var63;
      float var69 = var37 + var62;
      float var70 = var38 + var61;
      float var71 = var39 + var60;
      float var72 = var40 + var59;
      float var73 = var41 + var58;
      float var74 = var42 + var57;
      float var75 = var43 + var56;
      float var76 = var44 + var55;
      float var77 = var45 + var54;
      float var78 = var46 + var53;
      float var79 = var47 + var52;
      float var80 = var48 + var51;
      float var81 = var49 + var50;
      float var82 = var66 + var81;
      float var83 = var67 + var80;
      float var84 = var68 + var79;
      float var85 = var69 + var78;
      float var86 = var70 + var77;
      float var87 = var71 + var76;
      float var88 = var72 + var75;
      float var89 = var73 + var74;
      float var90 = (var66 - var81) * 8w;
      float var91 = (var67 - var80) * 8N;
      float var92 = (var68 - var79) * 8U;
      float var93 = (var69 - var78) * 8R;
      float var94 = (var70 - var77) * 1;
      float var95 = (var71 - var76) * 87;
      float var96 = (var72 - var75) * 8L;
      float var97 = (var73 - var74) * 8O;
      var66 = var82 + var89;
      var67 = var83 + var88;
      var68 = var84 + var87;
      var69 = var85 + var86;
      var70 = (var82 - var89) * 8Z;
      var71 = (var83 - var88) * 0;
      var72 = (var84 - var87) * 8F;
      var73 = (var85 - var86) * 8n;
      var74 = var90 + var97;
      var75 = var91 + var96;
      var76 = var92 + var95;
      var77 = var93 + var94;
      var78 = (var90 - var97) * 8Z;
      var79 = (var91 - var96) * 0;
      var80 = (var92 - var95) * 8F;
      var81 = (var93 - var94) * 8n;
      var82 = var66 + var69;
      var83 = var67 + var68;
      var84 = (var66 - var69) * 8b;
      var85 = (var67 - var68) * 8E;
      var86 = var70 + var73;
      var87 = var71 + var72;
      var88 = (var70 - var73) * 8b;
      var89 = (var71 - var72) * 8E;
      var90 = var74 + var77;
      var91 = var75 + var76;
      var92 = (var74 - var77) * 8b;
      var93 = (var75 - var76) * 8E;
      var94 = var78 + var81;
      var95 = var79 + var80;
      var96 = (var78 - var81) * 8b;
      var97 = (var79 - var80) * 8E;
      var66 = var82 + var83;
      var67 = (var82 - var83) * 8k;
      var68 = var84 + var85;
      var69 = (var84 - var85) * 8k;
      var70 = var86 + var87;
      var71 = (var86 - var87) * 8k;
      var72 = var88 + var89;
      var73 = (var88 - var89) * 8k;
      var74 = var90 + var91;
      var75 = (var90 - var91) * 8k;
      var76 = var92 + var93;
      var77 = (var92 - var93) * 8k;
      var78 = var94 + var95;
      var79 = (var94 - var95) * 8k;
      var80 = var96 + var97;
      var81 = (var96 - var97) * 8k;
      var20 = -(var5 = var73 + var71) - var72;
      var28 = -var72 - var73 - var70;
      var7 = (var11 = var81 + var77) + var79;
      var18 = -(var3 = var81 + var79 + var75) - var80;
      float var98;
      var22 = (var98 = -var80 - var81 - var76 - var77) - var79;
      var30 = -var80 - var81 - var78 - var74;
      var26 = var98 - var78;
      var32 = -var66;
      var24 = -var69 - var68;
      var66 = (var34 - var65) * 8;
      float var140 = (var35 - var64) * 2;
      var68 = (var36 - var63) * 3;
      float var150 = (var37 - var62) * 8H;
      var70 = (var38 - var61) * 8D;
      var71 = (var39 - var60) * 8a;
      var72 = (var40 - var59) * 85;
      float var170 = (var41 - var58) * 9;
      var74 = (var42 - var57) * 8e;
      var75 = (var43 - var56) * 7;
      var76 = (var44 - var55) * 8S;
      var77 = (var45 - var54) * 8A;
      var78 = (var46 - var53) * 6;
      var79 = (var47 - var52) * 8_;
      var80 = (var48 - var51) * 83;
      float var210 = (var49 - var50) * 4;
      var82 = var66 + var210;
      var83 = var140 + var80;
      var84 = var68 + var79;
      var85 = var150 + var78;
      var86 = var70 + var77;
      var87 = var71 + var76;
      var88 = var72 + var75;
      var89 = var170 + var74;
      var90 = (var66 - var210) * 8w;
      var91 = (var140 - var80) * 8N;
      var92 = (var68 - var79) * 8U;
      var93 = (var150 - var78) * 8R;
      var94 = (var70 - var77) * 1;
      var95 = (var71 - var76) * 87;
      var96 = (var72 - var75) * 8L;
      var97 = (var170 - var74) * 8O;
      var66 = var82 + var89;
      float var141 = var83 + var88;
      var68 = var84 + var87;
      float var151 = var85 + var86;
      var70 = (var82 - var89) * 8Z;
      var71 = (var83 - var88) * 0;
      var72 = (var84 - var87) * 8F;
      float var171 = (var85 - var86) * 8n;
      var74 = var90 + var97;
      var75 = var91 + var96;
      var76 = var92 + var95;
      var77 = var93 + var94;
      var78 = (var90 - var97) * 8Z;
      var79 = (var91 - var96) * 0;
      var80 = (var92 - var95) * 8F;
      float var211 = (var93 - var94) * 8n;
      var82 = var66 + var151;
      var83 = var141 + var68;
      var84 = (var66 - var151) * 8b;
      var85 = (var141 - var68) * 8E;
      var86 = var70 + var171;
      var87 = var71 + var72;
      var88 = (var70 - var171) * 8b;
      var89 = (var71 - var72) * 8E;
      var90 = var74 + var77;
      var91 = var75 + var76;
      var92 = (var74 - var77) * 8b;
      var93 = (var75 - var76) * 8E;
      var94 = var78 + var211;
      var95 = var79 + var80;
      var96 = (var78 - var211) * 8b;
      var97 = (var79 - var80) * 8E;
      var66 = var82 + var83;
      float var142 = (var82 - var83) * 8k;
      var68 = var84 + var85;
      float var152 = (var84 - var85) * 8k;
      var70 = var86 + var87;
      var71 = (var86 - var87) * 8k;
      var72 = var88 + var89;
      float var172 = (var88 - var89) * 8k;
      var74 = var90 + var91;
      var75 = (var90 - var91) * 8k;
      var76 = var92 + var93;
      var77 = (var92 - var93) * 8k;
      var78 = var94 + var95;
      var79 = (var94 - var95) * 8k;
      var80 = var96 + var97;
      float var212 = (var96 - var97) * 8k;
      var6 = (var12 = (var14 = var212 + var172) + var77) + var71 + var79;
      var8 = (var10 = var212 + var77 + var152) + var79;
      var17 = -(var2 = (var98 = var79 + var212 + var75) + var142) - var80;
      var19 = -(var4 = var98 + var71 + var172) - var72 - var80;
      var23 = (var98 = -var76 - var77 - var80 - var212) - var79 - var68 - var152;
      var21 = var98 - var79 - var71 - var72 - var172;
      var25 = var98 - var78 - var68 - var152;
      float var99;
      var27 = var98 - var78 - (var99 = var70 + var72 + var172);
      var31 = (var98 = -var74 - var78 - var80 - var212) - var66;
      var29 = var98 - var99;
      float[] var100 = this.8M;
      int var101 = this.5;
      var100[0 + var101] = var67;
      var100[16 + var101] = var2;
      var100[32 + var101] = var3;
      var100[48 + var101] = var4;
      var100[64 + var101] = var5;
      var100[80 + var101] = var6;
      var100[96 + var101] = var7;
      var100[112 + var101] = var8;
      var100[128 + var101] = var69;
      var100[144 + var101] = var10;
      var100[160 + var101] = var11;
      var100[176 + var101] = var12;
      var100[192 + var101] = var73;
      var100[208 + var101] = var14;
      var100[224 + var101] = var81;
      var100[240 + var101] = var212;
      var100[256 + var101] = 0.0F;
      var100[272 + var101] = -var212;
      var100[288 + var101] = -var81;
      var100[304 + var101] = -var14;
      var100[320 + var101] = -var73;
      var100[336 + var101] = -var12;
      var100[352 + var101] = -var11;
      var100[368 + var101] = -var10;
      var100[384 + var101] = -var69;
      var100[400 + var101] = -var8;
      var100[416 + var101] = -var7;
      var100[432 + var101] = -var6;
      var100[448 + var101] = -var5;
      var100[464 + var101] = -var4;
      var100[480 + var101] = -var3;
      var100[496 + var101] = -var2;
      var100 = this.8M == this.88 ? this.8C : this.88;
      var100[0 + var101] = -var67;
      var100[16 + var101] = var17;
      var100[32 + var101] = var18;
      var100[48 + var101] = var19;
      var100[64 + var101] = var20;
      var100[80 + var101] = var21;
      var100[96 + var101] = var22;
      var100[112 + var101] = var23;
      var100[128 + var101] = var24;
      var100[144 + var101] = var25;
      var100[160 + var101] = var26;
      var100[176 + var101] = var27;
      var100[192 + var101] = var28;
      var100[208 + var101] = var29;
      var100[224 + var101] = var30;
      var100[240 + var101] = var31;
      var100[256 + var101] = var32;
      var100[272 + var101] = var31;
      var100[288 + var101] = var30;
      var100[304 + var101] = var29;
      var100[320 + var101] = var28;
      var100[336 + var101] = var27;
      var100[352 + var101] = var26;
      var100[368 + var101] = var25;
      var100[384 + var101] = var24;
      var100[400 + var101] = var23;
      var100[416 + var101] = var22;
      var100[432 + var101] = var21;
      var100[448 + var101] = var20;
      var100[464 + var101] = var19;
      var100[480 + var101] = var18;
      var100[496 + var101] = var17;
   }

   private void _/* $VF was: 0*/() {
      float[] var1 = new float[32];
      float[] var2 = new float[16];
      float[] var3 = new float[16];

      for (int var4 = 31; var4 >= 0; var4--) {
         var1[var4] = 0.0F;
      }

      float[] var8 = this.82;
      var2[0] = var8[0] + var8[31];
      var2[1] = var8[1] + var8[30];
      var2[2] = var8[2] + var8[29];
      var2[3] = var8[3] + var8[28];
      var2[4] = var8[4] + var8[27];
      var2[5] = var8[5] + var8[26];
      var2[6] = var8[6] + var8[25];
      var2[7] = var8[7] + var8[24];
      var2[8] = var8[8] + var8[23];
      var2[9] = var8[9] + var8[22];
      var2[10] = var8[10] + var8[21];
      var2[11] = var8[11] + var8[20];
      var2[12] = var8[12] + var8[19];
      var2[13] = var8[13] + var8[18];
      var2[14] = var8[14] + var8[17];
      var2[15] = var8[15] + var8[16];
      var3[0] = var2[0] + var2[15];
      var3[1] = var2[1] + var2[14];
      var3[2] = var2[2] + var2[13];
      var3[3] = var2[3] + var2[12];
      var3[4] = var2[4] + var2[11];
      var3[5] = var2[5] + var2[10];
      var3[6] = var2[6] + var2[9];
      var3[7] = var2[7] + var2[8];
      var3[8] = (var2[0] - var2[15]) * 8w;
      var3[9] = (var2[1] - var2[14]) * 8N;
      var3[10] = (var2[2] - var2[13]) * 8U;
      var3[11] = (var2[3] - var2[12]) * 8R;
      var3[12] = (var2[4] - var2[11]) * 1;
      var3[13] = (var2[5] - var2[10]) * 87;
      var3[14] = (var2[6] - var2[9]) * 8L;
      var3[15] = (var2[7] - var2[8]) * 8O;
      var2[0] = var3[0] + var3[7];
      var2[1] = var3[1] + var3[6];
      var2[2] = var3[2] + var3[5];
      var2[3] = var3[3] + var3[4];
      var2[4] = (var3[0] - var3[7]) * 8Z;
      var2[5] = (var3[1] - var3[6]) * 0;
      var2[6] = (var3[2] - var3[5]) * 8F;
      var2[7] = (var3[3] - var3[4]) * 8n;
      var2[8] = var3[8] + var3[15];
      var2[9] = var3[9] + var3[14];
      var2[10] = var3[10] + var3[13];
      var2[11] = var3[11] + var3[12];
      var2[12] = (var3[8] - var3[15]) * 8Z;
      var2[13] = (var3[9] - var3[14]) * 0;
      var2[14] = (var3[10] - var3[13]) * 8F;
      var2[15] = (var3[11] - var3[12]) * 8n;
      var3[0] = var2[0] + var2[3];
      var3[1] = var2[1] + var2[2];
      var3[2] = (var2[0] - var2[3]) * 8b;
      var3[3] = (var2[1] - var2[2]) * 8E;
      var3[4] = var2[4] + var2[7];
      var3[5] = var2[5] + var2[6];
      var3[6] = (var2[4] - var2[7]) * 8b;
      var3[7] = (var2[5] - var2[6]) * 8E;
      var3[8] = var2[8] + var2[11];
      var3[9] = var2[9] + var2[10];
      var3[10] = (var2[8] - var2[11]) * 8b;
      var3[11] = (var2[9] - var2[10]) * 8E;
      var3[12] = var2[12] + var2[15];
      var3[13] = var2[13] + var2[14];
      var3[14] = (var2[12] - var2[15]) * 8b;
      var3[15] = (var2[13] - var2[14]) * 8E;
      var2[0] = var3[0] + var3[1];
      var2[1] = (var3[0] - var3[1]) * 8k;
      var2[2] = var3[2] + var3[3];
      var2[3] = (var3[2] - var3[3]) * 8k;
      var2[4] = var3[4] + var3[5];
      var2[5] = (var3[4] - var3[5]) * 8k;
      var2[6] = var3[6] + var3[7];
      var2[7] = (var3[6] - var3[7]) * 8k;
      var2[8] = var3[8] + var3[9];
      var2[9] = (var3[8] - var3[9]) * 8k;
      var2[10] = var3[10] + var3[11];
      var2[11] = (var3[10] - var3[11]) * 8k;
      var2[12] = var3[12] + var3[13];
      var2[13] = (var3[12] - var3[13]) * 8k;
      var2[14] = var3[14] + var3[15];
      var2[15] = (var3[14] - var3[15]) * 8k;
      var1[19] = -(var1[4] = (var1[12] = var2[7]) + var2[5]) - var2[6];
      var1[27] = -var2[6] - var2[7] - var2[4];
      var1[6] = (var1[10] = (var1[14] = var2[15]) + var2[11]) + var2[13];
      var1[17] = -(var1[2] = var2[15] + var2[13] + var2[9]) - var2[14];
      float var5;
      var1[21] = (var5 = -var2[14] - var2[15] - var2[10] - var2[11]) - var2[13];
      var1[29] = -var2[14] - var2[15] - var2[12] - var2[8];
      var1[25] = var5 - var2[12];
      var1[31] = -var2[0];
      var1[0] = var2[1];
      var1[23] = -(var1[8] = var2[3]) - var2[2];
      var2[0] = (var8[0] - var8[31]) * 8;
      var2[1] = (var8[1] - var8[30]) * 2;
      var2[2] = (var8[2] - var8[29]) * 3;
      var2[3] = (var8[3] - var8[28]) * 8H;
      var2[4] = (var8[4] - var8[27]) * 8D;
      var2[5] = (var8[5] - var8[26]) * 8a;
      var2[6] = (var8[6] - var8[25]) * 85;
      var2[7] = (var8[7] - var8[24]) * 9;
      var2[8] = (var8[8] - var8[23]) * 8e;
      var2[9] = (var8[9] - var8[22]) * 7;
      var2[10] = (var8[10] - var8[21]) * 8S;
      var2[11] = (var8[11] - var8[20]) * 8A;
      var2[12] = (var8[12] - var8[19]) * 6;
      var2[13] = (var8[13] - var8[18]) * 8_;
      var2[14] = (var8[14] - var8[17]) * 83;
      var2[15] = (var8[15] - var8[16]) * 4;
      var3[0] = var2[0] + var2[15];
      var3[1] = var2[1] + var2[14];
      var3[2] = var2[2] + var2[13];
      var3[3] = var2[3] + var2[12];
      var3[4] = var2[4] + var2[11];
      var3[5] = var2[5] + var2[10];
      var3[6] = var2[6] + var2[9];
      var3[7] = var2[7] + var2[8];
      var3[8] = (var2[0] - var2[15]) * 8w;
      var3[9] = (var2[1] - var2[14]) * 8N;
      var3[10] = (var2[2] - var2[13]) * 8U;
      var3[11] = (var2[3] - var2[12]) * 8R;
      var3[12] = (var2[4] - var2[11]) * 1;
      var3[13] = (var2[5] - var2[10]) * 87;
      var3[14] = (var2[6] - var2[9]) * 8L;
      var3[15] = (var2[7] - var2[8]) * 8O;
      var2[0] = var3[0] + var3[7];
      var2[1] = var3[1] + var3[6];
      var2[2] = var3[2] + var3[5];
      var2[3] = var3[3] + var3[4];
      var2[4] = (var3[0] - var3[7]) * 8Z;
      var2[5] = (var3[1] - var3[6]) * 0;
      var2[6] = (var3[2] - var3[5]) * 8F;
      var2[7] = (var3[3] - var3[4]) * 8n;
      var2[8] = var3[8] + var3[15];
      var2[9] = var3[9] + var3[14];
      var2[10] = var3[10] + var3[13];
      var2[11] = var3[11] + var3[12];
      var2[12] = (var3[8] - var3[15]) * 8Z;
      var2[13] = (var3[9] - var3[14]) * 0;
      var2[14] = (var3[10] - var3[13]) * 8F;
      var2[15] = (var3[11] - var3[12]) * 8n;
      var3[0] = var2[0] + var2[3];
      var3[1] = var2[1] + var2[2];
      var3[2] = (var2[0] - var2[3]) * 8b;
      var3[3] = (var2[1] - var2[2]) * 8E;
      var3[4] = var2[4] + var2[7];
      var3[5] = var2[5] + var2[6];
      var3[6] = (var2[4] - var2[7]) * 8b;
      var3[7] = (var2[5] - var2[6]) * 8E;
      var3[8] = var2[8] + var2[11];
      var3[9] = var2[9] + var2[10];
      var3[10] = (var2[8] - var2[11]) * 8b;
      var3[11] = (var2[9] - var2[10]) * 8E;
      var3[12] = var2[12] + var2[15];
      var3[13] = var2[13] + var2[14];
      var3[14] = (var2[12] - var2[15]) * 8b;
      var3[15] = (var2[13] - var2[14]) * 8E;
      var2[0] = var3[0] + var3[1];
      var2[1] = (var3[0] - var3[1]) * 8k;
      var2[2] = var3[2] + var3[3];
      var2[3] = (var3[2] - var3[3]) * 8k;
      var2[4] = var3[4] + var3[5];
      var2[5] = (var3[4] - var3[5]) * 8k;
      var2[6] = var3[6] + var3[7];
      var2[7] = (var3[6] - var3[7]) * 8k;
      var2[8] = var3[8] + var3[9];
      var2[9] = (var3[8] - var3[9]) * 8k;
      var2[10] = var3[10] + var3[11];
      var2[11] = (var3[10] - var3[11]) * 8k;
      var2[12] = var3[12] + var3[13];
      var2[13] = (var3[12] - var3[13]) * 8k;
      var2[14] = var3[14] + var3[15];
      var2[15] = (var3[14] - var3[15]) * 8k;
      var1[5] = (var1[11] = (var1[13] = (var1[15] = var2[15]) + var2[7]) + var2[11]) + var2[5] + var2[13];
      var1[7] = (var1[9] = var2[15] + var2[11] + var2[3]) + var2[13];
      var1[16] = -(var1[1] = (var5 = var2[13] + var2[15] + var2[9]) + var2[1]) - var2[14];
      var1[18] = -(var1[3] = var5 + var2[5] + var2[7]) - var2[6] - var2[14];
      var1[22] = (var5 = -var2[10] - var2[11] - var2[14] - var2[15]) - var2[13] - var2[2] - var2[3];
      var1[20] = var5 - var2[13] - var2[5] - var2[6] - var2[7];
      var1[24] = var5 - var2[12] - var2[2] - var2[3];
      float var6;
      var1[26] = var5 - var2[12] - (var6 = var2[4] + var2[6] + var2[7]);
      var1[30] = (var5 = -var2[8] - var2[12] - var2[14] - var2[15]) - var2[0];
      var1[28] = var5 - var6;
      float[] var7 = this.8M;
      var7[0 + this.5] = var1[0];
      var7[16 + this.5] = var1[1];
      var7[32 + this.5] = var1[2];
      var7[48 + this.5] = var1[3];
      var7[64 + this.5] = var1[4];
      var7[80 + this.5] = var1[5];
      var7[96 + this.5] = var1[6];
      var7[112 + this.5] = var1[7];
      var7[128 + this.5] = var1[8];
      var7[144 + this.5] = var1[9];
      var7[160 + this.5] = var1[10];
      var7[176 + this.5] = var1[11];
      var7[192 + this.5] = var1[12];
      var7[208 + this.5] = var1[13];
      var7[224 + this.5] = var1[14];
      var7[240 + this.5] = var1[15];
      var7[256 + this.5] = 0.0F;
      var7[272 + this.5] = -var1[15];
      var7[288 + this.5] = -var1[14];
      var7[304 + this.5] = -var1[13];
      var7[320 + this.5] = -var1[12];
      var7[336 + this.5] = -var1[11];
      var7[352 + this.5] = -var1[10];
      var7[368 + this.5] = -var1[9];
      var7[384 + this.5] = -var1[8];
      var7[400 + this.5] = -var1[7];
      var7[416 + this.5] = -var1[6];
      var7[432 + this.5] = -var1[5];
      var7[448 + this.5] = -var1[4];
      var7[464 + this.5] = -var1[3];
      var7[480 + this.5] = -var1[2];
      var7[496 + this.5] = -var1[1];
   }

   private void _/* $VF was: 2*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var7 = 8i[var5];
         float var6 = (
               var2[0 + var4] * var7[0]
                  + var2[15 + var4] * var7[1]
                  + var2[14 + var4] * var7[2]
                  + var2[13 + var4] * var7[3]
                  + var2[12 + var4] * var7[4]
                  + var2[11 + var4] * var7[5]
                  + var2[10 + var4] * var7[6]
                  + var2[9 + var4] * var7[7]
                  + var2[8 + var4] * var7[8]
                  + var2[7 + var4] * var7[9]
                  + var2[6 + var4] * var7[10]
                  + var2[5 + var4] * var7[11]
                  + var2[4 + var4] * var7[12]
                  + var2[3 + var4] * var7[13]
                  + var2[2 + var4] * var7[14]
                  + var2[1 + var4] * var7[15]
            )
            * this.8l;
         var3[var5] = var6;
         var4 += 16;
      }
   }

   private void _i/* $VF was: 6i*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[1 + var4] * var6[0]
                  + var2[0 + var4] * var6[1]
                  + var2[15 + var4] * var6[2]
                  + var2[14 + var4] * var6[3]
                  + var2[13 + var4] * var6[4]
                  + var2[12 + var4] * var6[5]
                  + var2[11 + var4] * var6[6]
                  + var2[10 + var4] * var6[7]
                  + var2[9 + var4] * var6[8]
                  + var2[8 + var4] * var6[9]
                  + var2[7 + var4] * var6[10]
                  + var2[6 + var4] * var6[11]
                  + var2[5 + var4] * var6[12]
                  + var2[4 + var4] * var6[13]
                  + var2[3 + var4] * var6[14]
                  + var2[2 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _0/* $VF was: 60*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[2 + var4] * var6[0]
                  + var2[1 + var4] * var6[1]
                  + var2[0 + var4] * var6[2]
                  + var2[15 + var4] * var6[3]
                  + var2[14 + var4] * var6[4]
                  + var2[13 + var4] * var6[5]
                  + var2[12 + var4] * var6[6]
                  + var2[11 + var4] * var6[7]
                  + var2[10 + var4] * var6[8]
                  + var2[9 + var4] * var6[9]
                  + var2[8 + var4] * var6[10]
                  + var2[7 + var4] * var6[11]
                  + var2[6 + var4] * var6[12]
                  + var2[5 + var4] * var6[13]
                  + var2[4 + var4] * var6[14]
                  + var2[3 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _/* $VF was: 6*/(0k var1) {
      float[] var2 = this.8M;
      boolean var3 = false;
      float[] var4 = this.8q;
      byte var5 = 0;

      for (int var6 = 0; var6 < 32; var6++) {
         float[] var7 = 8i[var6];
         float var8 = (
               var2[3 + var5] * var7[0]
                  + var2[2 + var5] * var7[1]
                  + var2[1 + var5] * var7[2]
                  + var2[0 + var5] * var7[3]
                  + var2[15 + var5] * var7[4]
                  + var2[14 + var5] * var7[5]
                  + var2[13 + var5] * var7[6]
                  + var2[12 + var5] * var7[7]
                  + var2[11 + var5] * var7[8]
                  + var2[10 + var5] * var7[9]
                  + var2[9 + var5] * var7[10]
                  + var2[8 + var5] * var7[11]
                  + var2[7 + var5] * var7[12]
                  + var2[6 + var5] * var7[13]
                  + var2[5 + var5] * var7[14]
                  + var2[4 + var5] * var7[15]
            )
            * this.8l;
         var4[var6] = var8;
         var5 += 16;
      }
   }

   private void _/* $VF was: 1*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[4 + var4] * var6[0]
                  + var2[3 + var4] * var6[1]
                  + var2[2 + var4] * var6[2]
                  + var2[1 + var4] * var6[3]
                  + var2[0 + var4] * var6[4]
                  + var2[15 + var4] * var6[5]
                  + var2[14 + var4] * var6[6]
                  + var2[13 + var4] * var6[7]
                  + var2[12 + var4] * var6[8]
                  + var2[11 + var4] * var6[9]
                  + var2[10 + var4] * var6[10]
                  + var2[9 + var4] * var6[11]
                  + var2[8 + var4] * var6[12]
                  + var2[7 + var4] * var6[13]
                  + var2[6 + var4] * var6[14]
                  + var2[5 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _7/* $VF was: 67*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[5 + var4] * var6[0]
                  + var2[4 + var4] * var6[1]
                  + var2[3 + var4] * var6[2]
                  + var2[2 + var4] * var6[3]
                  + var2[1 + var4] * var6[4]
                  + var2[0 + var4] * var6[5]
                  + var2[15 + var4] * var6[6]
                  + var2[14 + var4] * var6[7]
                  + var2[13 + var4] * var6[8]
                  + var2[12 + var4] * var6[9]
                  + var2[11 + var4] * var6[10]
                  + var2[10 + var4] * var6[11]
                  + var2[9 + var4] * var6[12]
                  + var2[8 + var4] * var6[13]
                  + var2[7 + var4] * var6[14]
                  + var2[6 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _/* $VF was: 7*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[6 + var4] * var6[0]
                  + var2[5 + var4] * var6[1]
                  + var2[4 + var4] * var6[2]
                  + var2[3 + var4] * var6[3]
                  + var2[2 + var4] * var6[4]
                  + var2[1 + var4] * var6[5]
                  + var2[0 + var4] * var6[6]
                  + var2[15 + var4] * var6[7]
                  + var2[14 + var4] * var6[8]
                  + var2[13 + var4] * var6[9]
                  + var2[12 + var4] * var6[10]
                  + var2[11 + var4] * var6[11]
                  + var2[10 + var4] * var6[12]
                  + var2[9 + var4] * var6[13]
                  + var2[8 + var4] * var6[14]
                  + var2[7 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _/* $VF was: 5*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[7 + var4] * var6[0]
                  + var2[6 + var4] * var6[1]
                  + var2[5 + var4] * var6[2]
                  + var2[4 + var4] * var6[3]
                  + var2[3 + var4] * var6[4]
                  + var2[2 + var4] * var6[5]
                  + var2[1 + var4] * var6[6]
                  + var2[0 + var4] * var6[7]
                  + var2[15 + var4] * var6[8]
                  + var2[14 + var4] * var6[9]
                  + var2[13 + var4] * var6[10]
                  + var2[12 + var4] * var6[11]
                  + var2[11 + var4] * var6[12]
                  + var2[10 + var4] * var6[13]
                  + var2[9 + var4] * var6[14]
                  + var2[8 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _4/* $VF was: 64*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[8 + var4] * var6[0]
                  + var2[7 + var4] * var6[1]
                  + var2[6 + var4] * var6[2]
                  + var2[5 + var4] * var6[3]
                  + var2[4 + var4] * var6[4]
                  + var2[3 + var4] * var6[5]
                  + var2[2 + var4] * var6[6]
                  + var2[1 + var4] * var6[7]
                  + var2[0 + var4] * var6[8]
                  + var2[15 + var4] * var6[9]
                  + var2[14 + var4] * var6[10]
                  + var2[13 + var4] * var6[11]
                  + var2[12 + var4] * var6[12]
                  + var2[11 + var4] * var6[13]
                  + var2[10 + var4] * var6[14]
                  + var2[9 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _/* $VF was: 3*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[9 + var4] * var6[0]
                  + var2[8 + var4] * var6[1]
                  + var2[7 + var4] * var6[2]
                  + var2[6 + var4] * var6[3]
                  + var2[5 + var4] * var6[4]
                  + var2[4 + var4] * var6[5]
                  + var2[3 + var4] * var6[6]
                  + var2[2 + var4] * var6[7]
                  + var2[1 + var4] * var6[8]
                  + var2[0 + var4] * var6[9]
                  + var2[15 + var4] * var6[10]
                  + var2[14 + var4] * var6[11]
                  + var2[13 + var4] * var6[12]
                  + var2[12 + var4] * var6[13]
                  + var2[11 + var4] * var6[14]
                  + var2[10 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _/* $VF was: 9*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[10 + var4] * var6[0]
                  + var2[9 + var4] * var6[1]
                  + var2[8 + var4] * var6[2]
                  + var2[7 + var4] * var6[3]
                  + var2[6 + var4] * var6[4]
                  + var2[5 + var4] * var6[5]
                  + var2[4 + var4] * var6[6]
                  + var2[3 + var4] * var6[7]
                  + var2[2 + var4] * var6[8]
                  + var2[1 + var4] * var6[9]
                  + var2[0 + var4] * var6[10]
                  + var2[15 + var4] * var6[11]
                  + var2[14 + var4] * var6[12]
                  + var2[13 + var4] * var6[13]
                  + var2[12 + var4] * var6[14]
                  + var2[11 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _/* $VF was: 4*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[11 + var4] * var6[0]
                  + var2[10 + var4] * var6[1]
                  + var2[9 + var4] * var6[2]
                  + var2[8 + var4] * var6[3]
                  + var2[7 + var4] * var6[4]
                  + var2[6 + var4] * var6[5]
                  + var2[5 + var4] * var6[6]
                  + var2[4 + var4] * var6[7]
                  + var2[3 + var4] * var6[8]
                  + var2[2 + var4] * var6[9]
                  + var2[1 + var4] * var6[10]
                  + var2[0 + var4] * var6[11]
                  + var2[15 + var4] * var6[12]
                  + var2[14 + var4] * var6[13]
                  + var2[13 + var4] * var6[14]
                  + var2[12 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _w/* $VF was: 6w*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[12 + var4] * var6[0]
                  + var2[11 + var4] * var6[1]
                  + var2[10 + var4] * var6[2]
                  + var2[9 + var4] * var6[3]
                  + var2[8 + var4] * var6[4]
                  + var2[7 + var4] * var6[5]
                  + var2[6 + var4] * var6[6]
                  + var2[5 + var4] * var6[7]
                  + var2[4 + var4] * var6[8]
                  + var2[3 + var4] * var6[9]
                  + var2[2 + var4] * var6[10]
                  + var2[1 + var4] * var6[11]
                  + var2[0 + var4] * var6[12]
                  + var2[15 + var4] * var6[13]
                  + var2[14 + var4] * var6[14]
                  + var2[13 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _Y/* $VF was: 6Y*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[13 + var4] * var6[0]
                  + var2[12 + var4] * var6[1]
                  + var2[11 + var4] * var6[2]
                  + var2[10 + var4] * var6[3]
                  + var2[9 + var4] * var6[4]
                  + var2[8 + var4] * var6[5]
                  + var2[7 + var4] * var6[6]
                  + var2[6 + var4] * var6[7]
                  + var2[5 + var4] * var6[8]
                  + var2[4 + var4] * var6[9]
                  + var2[3 + var4] * var6[10]
                  + var2[2 + var4] * var6[11]
                  + var2[1 + var4] * var6[12]
                  + var2[0 + var4] * var6[13]
                  + var2[15 + var4] * var6[14]
                  + var2[14 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _/* $VF was: 0*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var6 = 8i[var5];
         float var7 = (
               var2[14 + var4] * var6[0]
                  + var2[13 + var4] * var6[1]
                  + var2[12 + var4] * var6[2]
                  + var2[11 + var4] * var6[3]
                  + var2[10 + var4] * var6[4]
                  + var2[9 + var4] * var6[5]
                  + var2[8 + var4] * var6[6]
                  + var2[7 + var4] * var6[7]
                  + var2[6 + var4] * var6[8]
                  + var2[5 + var4] * var6[9]
                  + var2[4 + var4] * var6[10]
                  + var2[3 + var4] * var6[11]
                  + var2[2 + var4] * var6[12]
                  + var2[1 + var4] * var6[13]
                  + var2[0 + var4] * var6[14]
                  + var2[15 + var4] * var6[15]
            )
            * this.8l;
         var3[var5] = var7;
         var4 += 16;
      }
   }

   private void _n/* $VF was: 6n*/(0k var1) {
      float[] var2 = this.8M;
      float[] var3 = this.8q;
      byte var4 = 0;

      for (int var5 = 0; var5 < 32; var5++) {
         float[] var7 = 8i[var5];
         float var6 = (
               var2[15 + var4] * var7[0]
                  + var2[14 + var4] * var7[1]
                  + var2[13 + var4] * var7[2]
                  + var2[12 + var4] * var7[3]
                  + var2[11 + var4] * var7[4]
                  + var2[10 + var4] * var7[5]
                  + var2[9 + var4] * var7[6]
                  + var2[8 + var4] * var7[7]
                  + var2[7 + var4] * var7[8]
                  + var2[6 + var4] * var7[9]
                  + var2[5 + var4] * var7[10]
                  + var2[4 + var4] * var7[11]
                  + var2[3 + var4] * var7[12]
                  + var2[2 + var4] * var7[13]
                  + var2[1 + var4] * var7[14]
                  + var2[0 + var4] * var7[15]
            )
            * this.8l;
         var3[var5] = var6;
         var4 += 16;
      }
   }

   private void _/* $VF was: 8*/(0k var1) {
      switch (this.5) {
         case 0:
            this.2(var1);
            break;
         case 1:
            this.6i(var1);
            break;
         case 2:
            this.60(var1);
            break;
         case 3:
            this.6(var1);
            break;
         case 4:
            this.1(var1);
            break;
         case 5:
            this.67(var1);
            break;
         case 6:
            this.7(var1);
            break;
         case 7:
            this.5(var1);
            break;
         case 8:
            this.64(var1);
            break;
         case 9:
            this.3(var1);
            break;
         case 10:
            this.9(var1);
            break;
         case 11:
            this.4(var1);
            break;
         case 12:
            this.6w(var1);
            break;
         case 13:
            this.6Y(var1);
            break;
         case 14:
            this.0(var1);
            break;
         case 15:
            this.6n(var1);
      }

      if (var1 != null) {
         var1.3(this.8W, this.8q);
      }
   }

   public void _z/* $VF was: 6z*/(0k var1) {
      this.3();
      this.8(var1);
      this.5 = this.5 + 1 & 15;
      this.8M = this.8M == this.88 ? this.8C : this.88;

      for (int var2 = 0; var2 < 32; var2++) {
         this.82[var2] = 0.0F;
      }
   }

   private static float[] _/* $VF was: 6*/() {
      try {
         Class var0 = float.class;
         Object var1 = 6.9("sfd.ser", var0, 512);
         return (float[])var1;
      } catch (IOException var2) {
         throw new ExceptionInInitializerError(var2);
      }
   }

   private static float[][] _/* $VF was: 2*/(float[] var0, int var1) {
      int var2 = var0.length / var1;
      float[][] var3 = new float[var2][];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = 2(var0, var4 * var1, var1);
      }

      return var3;
   }

   private static float[] _/* $VF was: 2*/(float[] var0, int var1, int var2) {
      if (var1 + var2 > var0.length) {
         var2 = var0.length - var1;
      }

      if (var2 < 0) {
         var2 = 0;
      }

      float[] var3 = new float[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = var0[var1 + var4];
      }

      return var3;
   }
}
