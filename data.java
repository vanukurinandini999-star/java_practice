import java.util.*; 
class data{
    public static void main(String[] args){
        String input = "java is awesome";
        List<String> output = new ArrayList<String>();

        

        String[] words = input.split(" ");
        for(String word:words){
            String o = word.substring(0,1).toUpperCase() + word.substring(1).toLowerCase();
            output.add(o);
        }
        System.out.println(String.join(" ", output));
    }
}
