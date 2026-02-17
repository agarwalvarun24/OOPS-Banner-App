public class OOPSBannerApp {
         public static String[] getOPattern()
     {
             return new String[]{"   ***   ",
                                 " **   ** ",
                                 "**     **",
                                 "**     **",
                                 "**     **",
                                 " **   ** ",
                                 "   ***   "};
         }

         // P pattern
         public static String[] getPPattern() {
             return new String[]{
                     "*****   ",
                     "**  **  ",
                     "**   ** ",
                     "******  ",
                     "**      ",
                     "**      ",
                     "**      "
             };
         }

         // S pattern
         public static String[] getSPattern() {
             return new String[]{
                     " ****",
                     "*    ",
                     "*    ",
                     " *** ",
                     "    *",
                     "    *",
                     "**** "
             };
         }

         public static void main(String[] args) {

             String[] oPattern1 = getOPattern();
             String[] oPattern2 = getOPattern();
             String[] pPattern  = getPPattern();
             String[] sPattern  = getSPattern();

             // loop to print banner
             for (int i = 0; i < oPattern1.length; i++) {
                 System.out.println(
                         oPattern1[i] + "  " +
                                 oPattern2[i] + "  " +
                                 pPattern[i]  + "  " +
                                 sPattern[i]
                 );
             }
         }
     }
