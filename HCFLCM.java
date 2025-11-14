public class HCFLCM {
    public static void main (String[] args){
        int a =0;
        int b=10;
        int hcf=findHCF(a,b);
        System.out.println(hcf);
        System.out.println((a*b)/hcf);

    }
    static int findHCF(int a,int b){
        if (b==0) return a;
        else{
            return findHCF(b,a%b);
        }
    }
}
