import java.util.Arrays;

public class ArrayOperations {

    int larelem(int b[]) {
        int max = 0;
        for (int i = 0; i < b.length; i++) {
            if (b[i] > max) {
                max = b[i];
            }
        }
        return max;
    }

    int smalelem(int b[]) {
        int min = b[0];
        for (int i = 0; i < b.length; i++) {
            if (b[i] < min) {
                min = b[i];
            }
        }
        return min;
    }

    int[] Bubblesortarray(int b[]) {
        for (int i = 0; i < b.length - 1; i++) {
            for (int j = 0; j < b.length - 1 - i; j++) {
                if (b[j] > b[j + 1]) {
                    int t = b[j];
                    b[j] = b[j + 1];
                    b[j + 1] = t;
                }
            }
        }
        return b;
    }
    int nthmax(int n, int b[]){
        for(int i=0;i<b.length;i++) {
            if (b[i]> n) {
                n = b[i];
                return n;
            }

        }
        return 0;
    }

    int kthsearch(int s,int b[]){
        int f=0;
       for(int i=0;i<b.length;i++){
           if(b[i]==s){
               f=i;
               return f;
            }
        }
          return 0;
    }

    int minele(int b[]){
        int min=b[0];
        for(int i=0;i<b.length;i++){
            if(min>b[i]){
                min=b[i];
                return min;
            }
        }
        return 0;
    }

    int sumele(int b[]){
        int s=0;
        for(int i=0;i<b.length;i++){
            s=s+b[i];
            return s;
        }
        return 0;
    }

    int countevenodd(int b[]){
        int e=0,o=0;
        for(int i=0;i<b.length;i++){
            if(b[i]%2==0){
                e=e+1;
                return e;
            }
            else {
                o=o+1;
                return o;
            }
        }
        return 0;
    }
    String reversearray(int[] b){
        for(int i=b.length-1;i>=0;i--){
         return b[i]+" ";
        }
        return null;
    }

    public static void main(String[] args) {
        int a [] = {3,6,8,10,2};
        ArrayOperations ao = new ArrayOperations();
        System.out.println(ao.larelem(a));
        System.out.println(ao.smalelem(a));
        System.out.println(Arrays.toString(ao.Bubblesortarray(a)));
        System.out.println(ao.nthmax(5,a));
        System.out.println(ao.kthsearch(8,a));
        System.out.println(ao.minele(a));
        System.out.println(ao.sumele(a));
        System.out.println("total count ="+ (ao.countevenodd(a)));
        System.out.print(ao.reversearray(a));
    }
}
