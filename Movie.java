public class Movie{
    String title = "Raajasab";
    int rating = 4;
    int duration = 3;
    public void display(){
        System.out.println("Movie nameis:"+title+" " +"Rating is:"+rating+" "+"Duration of movie is:"+duration);
    }
    public static void main(String[] args){
        Movie m = new Movie();
        m.display();
    }
}

    