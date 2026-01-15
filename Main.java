import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int [] nam=null;
        int n;

            System.out.println("nhâp số lượng phần tử:");
          n=input.nextInt();
          nam=new int[n];
            for (int i=0;i<n;i++){
                System.out.printf("nhập phần tử thứ [%d]:",i+1);
                nam[i]=input.nextInt();
                System.out.println("hiện thị:"+nam[i]);
            }


            for(int i= nam.length-1;i>=0;i--){
                for (int j= nam.length-i-1;j>=0;j--){
                   if(nam[nam.length-1]<nam[nam.length-2]){
                       int temp =nam[nam.length-1];
                       nam[nam.length-1]=nam[nam.length-2];
                       nam[nam.length-2]=temp;

                   }
                }
            }
            for(int hi : nam){
                System.out.println(hi);
            }

    }

}