public class classex {
    public static void main(String[] args){
        //System.out.println(Integer.parseInt("10"));
        //System.out.println(Integer.parseInt("10",10));
        //System.out.println(Integer.parseInt("10",16));
        //System.out.println(Integer.parseInt("11"));
        //System.out.println(Integer.parseInt("11",10));
        //Integer obj1 = new Integer(2);
        //System.out.println("Welcome".replace('e', 'A'));
        //System.out.println("Welcome".replaceFirst("e", "AB"));
        //System.out.println("Welcome".replace("e", "AB"));

        //String[] tokens = "Java#HTML#Perl".split("#");
        //for (int i = 0; i < tokens.length; i++)
            //System.out.print(tokens[i] + " ");

        //String s = "a+b$#c".replaceAll("[$+#]","NNN");
        //System.out.println(s);

        //char[] chars = "java".toCharArray();

        //char[] dst = {'J','A','V','A','1','3','0','1'};
        //"CS3720".getChars(2,6,dst,4);
        //for (int i=0; i<dst.length;i++){
            //System.out.println(dst[i]);
        //}

        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Welcome");
        stringBuilder.append(' ');
        stringBuilder.append("to");
        stringBuilder.append(' ');
        stringBuilder.append("Java");
        //stringBuilder.append("Lucas");
        System.out.println(stringBuilder);

        stringBuilder.insert(11,"HTML and ");
        System.out.println(stringBuilder);

        stringBuilder.delete(8,11);
        System.out.println(stringBuilder);
        stringBuilder.deleteCharAt(8);
        System.out.println(stringBuilder);
        stringBuilder.reverse();
        System.out.println(stringBuilder);
        stringBuilder.replace(11,15,"HTML");
        System.out.println(stringBuilder);
        stringBuilder.setCharAt(0,'w');
        System.out.println(stringBuilder);








    }
}
