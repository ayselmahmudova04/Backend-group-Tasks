public class StringTasks {
    public static void main(String[] args) {
//        System.out.println(theLongest(sentence));
        numberOfLetters(word);
    }

    //        TASK1 Ən uzun söz: Boşluqlarla ayrılmış cümlədən ən uzun
//        sözü tapın. (Məsələn, "Bu gün hava çox gözəldir" → "gözəldir")
//    static String sentence =  "Bu gün hava çox gözəldir";
//
//    public static String theLongest(String sentence){
//        String [] arr= sentence.split(" ");
//        String longest= arr[0];
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i].length() > longest.length()){
//                longest=arr[i];
//
//            }
//        }
//        return longest;
//
//    }

    //    TASK2 Simvolların tezliyi: Verilmiş sözdə hər simvolun
//    neçə dəfə işləndiyini çap edin. (Məsələn, "banana" → b=1, a=3, n=2)
    static String word = "banana";

    public static void numberOfLetters(String word) {
        boolean[] checked = new boolean[word.length()];
        int count;
        for (int i = 0; i < word.length(); i++) {

            if (checked[i]) {
                continue;
            }
            count = 0;

            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(i) == word.charAt(j)) {
                    count++;
                    checked[j]=true;
                }
            }

            System.out.println(word.charAt(i) + " = " + count);



        }
    }
}
