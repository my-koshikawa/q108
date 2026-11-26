import java.util.Scanner;

public class q108 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
 
        String line = sc.nextLine();
        String[] tmp = line.split(" ");
        int n = Integer.parseInt(tmp[0]);//n人のラグビー選手
        int q = Integer.parseInt(tmp[1]);//q回のイベント

        int[] yellowctr = new int[n];//イエローカードカウンター配列
        int[] red = new int[n];//退場判定配列

        String answer = "";//発言ストック

        for (int k = 0; k < q; k++){
            String lineP = sc.nextLine();
            String[] tmpP = lineP.split(" ");
            int p = Integer.parseInt(tmpP[0]);//イベントの分類
            int i = Integer.parseInt(tmpP[1]);//対象選手
            
            
                switch (p){
                case 1:
                    yellowctr[i-1]++;//i番目の選手のイエロー回数を足す
                    if (yellowctr[i-1] > 1)
                        red[i-1]++; //イエロー二枚いってたら退場にする
                    break;
                case 2:
                    red[i-1]++;
                    break;
                    //i番目の選手を退場にする
                case 3:
                    if (red[i-1] > 0)
                        answer += "Yes\n";
                    else 
                        answer += "No\n";
                    //改行したい
                }           
            }
            System.out.println(answer);
}   
}
        