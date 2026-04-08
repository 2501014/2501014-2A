public class Movie {

    String title;
    String director;
    int open;
    String mainActor;
    double rankPoint;

    public Movie(String title, String director, int open, String mainActor, double rankPoint) {
        this.title = title;
        this.director = director;
        this.open = open;
        this.mainActor = mainActor;
        this.rankPoint = rankPoint;
    }

    public void show(){
        System.out.printf("제목 : %s\n", title);
        System.out.printf("감독 : %s\n", director);
        System.out.printf("개봉 : %s\n", open);
        System.out.printf("주연 : %s\n", mainActor);
        System.out.printf("평점 : %s\n", rankPoint);
    }
}

