    import java.util.*;
    public class wordfind {
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            char[][] word=new char[n][n];
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    word[i][j]=sc.next().charAt(0);
                }
            }
            String s=sc.next();
            int count=0;
            for(int i=0;i<word.length;i++){
                StringBuilder sb=new StringBuilder();
                for(int j=0;j<word[0].length;j++) {
                    sb.append(word[i][j]);

                }
                if(s.equals(sb.toString())){
                    count++;
                }
                if(s.equals(sb.reverse().toString())) count++;
            }
            for(int i=0;i<n;i++){
                StringBuilder sb=new StringBuilder();
                for(int j=0;j<n;j++){
                    sb.append(word[j][i]);
                }
                if(s.equals(sb.toString())) count++;

                if(s.equals(sb.reverse().toString())) count++;
            }
            StringBuilder sb=new StringBuilder();
            for(int i=0;i<n;i++){
                sb.append(word[i][i]);
            }
            if(s.equals(sb.toString())) count++;
            if(s.equals(sb.reverse().toString())) count++;
            StringBuilder ab=new StringBuilder();
            for(int i=0;i<n;i++){
                ab.append(word[i][n-1-i]);
            }
            if(s.equals(ab.toString())) count++;
            if(s.equals(ab.reverse().toString())) count++;

            System.out.println(count);
        }
    }
