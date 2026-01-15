import java.util.Scanner;

public class gioi2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("nhập số lượng phần tử: ");
        int n=sc.nextInt();
        if (n == 0) {
            System.out.println("Mảng không có phần tử!");
            return;
        }
        int[]nam=new int[n];
        int[]chan=new int[n];
        int[]le=new int[n];
        int[]p=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.printf("nhập phần tử [%d]",i+1);
            nam[i]=sc.nextInt();
        }
        int chan1=0;int le1=0;
for(int i=0;i<n;i++){
    if(nam[i]%2==0){
        chan[chan1++]=nam[i];
    }
    else{
        le[le1++]=nam[i];
    }
}
for(int i=0;i<chan1;i++){
    p[i]=chan[i];
}
for(int i=0;i<le1;i++){
    p[chan1+i]=le[i];
}



        for(int hi:p){

            System.out.print(hi+" ");
        }

    }
}
