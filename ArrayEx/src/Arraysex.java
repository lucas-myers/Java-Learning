
public class Arraysex {
    public static void main(String[] args) {
        double[] m1 = new double[5];
        System.out.println(m1.length);
        int[] iarr={2,3,4,5,6};
        int total=0;
        for(int i=0;i< m1.length;i++)
        {
            m1[i]=i;
            System.out.println(m1[i]+" ");
        }
        for (int i=0;i< m1.length;i++){
            total+=m1[i];
        }
        System.out.println("total " +total);

        for (int x: iarr)

    }
}
