public class codesnippet10 {
    public static void main(String[] args){
        System.out.println(new Double(12.4).intValue());
        System.out.println(new Integer(12).doubleValue());
        System.out.println(new Double(12.4).compareTo(new Double(12.3)));
        Double doubleObject = Double.valueOf("12.4");
        System.out.println(doubleObject.doubleValue());
        Integer integerObject = Integer.valueOf("12");
        System.out.println(integerObject.intValue());
        System.out.println(Integer.parseInt("11",2));
        System.out.println(Integer.parseInt("12",8));
        System.out.println(Integer.parseInt("13",10));
        System.out.println(Integer.parseInt("1A",16));



    }

}
