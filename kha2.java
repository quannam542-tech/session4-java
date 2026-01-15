import java.util.Scanner;

public class kha2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập số hàng của mảng:");
        int c = sc.nextInt();
        System.out.println("nhập số cột của mảng :");
        int  b= sc.nextInt();

        int[][] nam=new int[c][b];
        for(int i=0;i<c;i++)
            for(int j=0;j<b;j++)
            {
                System.out.println("nhập các phần tử của mảng:");
                nam[i][j]=sc.nextInt();
    }int sum =0;
        int hieu=0;
        for(int i=0;i<c;i++)
            for(int j=0;j<b;j++)
            {

             if(nam[i][j]%2==0){

                 sum+=nam[i][j];


}
if(!(nam[i][j]%2==0)){
    hieu+=nam[i][j];
}
            }
        System.out.println("tổng số chẵn :"+sum);
        System.out.println("tổng các số lể:"+hieu);

    }
}
