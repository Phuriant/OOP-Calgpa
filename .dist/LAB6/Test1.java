public class Test1{

    static int sq (int n){
        return n*n;
        
    }
    
    static double sq(float n){
        return n*n;
    }

    static double sq (double n){
        return n*n;
        //4.1)---------->>  sq(11.0) จะมาเรียก Method sq(double n)
    }

    public static void main (String []args){
        int x =sq(10);   //เรียกจาก sq (int n)
        double y =sq(11.0); //เรียกจาก sq(double n)
        System.out.println(x);
        System.out.println(y);

//         จะเลือก method ที่ตรงกับชนิดของ parameter มากที่สุดแบบ Overload Resolutionsq(10) → เรียก sq(int)
//                                                                                       // sq(11.0f) → เรียก sq(float)
                                                                                         // sq(11.0) → เรียก sq(double)
    }
}