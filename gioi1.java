import java.util.Scanner;

public class gioi1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("nhập số lượng phần tử: ");
        int n=sc.nextInt();
        int[]nam=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.printf("nhập phần tử [%d]",i+1);
            nam[i]=sc.nextInt();
        }
        for(int i=0;i<nam.length-1;i++)
            for(int j=0;j<nam.length-i-1;j++)
            {
                    if(nam[j]<nam[j+1])
                    {
                        int temp=nam[j];
                        nam[j]=nam[j+1];
                        nam[j+1]=temp;
                    }

            }
        for(int hi:nam)
        {
            System.out.print(hi+" ");
        }
        System.out.println("\n nhập số cần tìm :");
int b=sc.nextInt();
        for(int i=0;i<nam.length-1;i++){
            if(b==nam[i]){
                System.out.printf("số %d nằm ở vị trí thứ %d",b,i);
            }

        }



        int trai=0; int phai=nam.length-1;
        while (trai<=phai){
            int mid =trai+(phai-trai)/2;
            if(b==nam[mid]){
                System.out.printf("\n số %d nằm ở vị trí thứ %d",b,mid);
                return;
            }
else if(b>nam[mid]){
    trai=mid+1;
            }
else if(b<nam[mid]){
    phai=mid-1;
            }
        }




    }
}
