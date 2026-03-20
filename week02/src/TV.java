public class TV {

    String brand;
    int year;
    int size;
    String type;

    public TV(String brand, int year, int siz, String type){
        this.brand = brand;
        this.year = year;
        this.size = size;
        this.type = type;
    }

    public  void show(){
        System.out.printf("우리집 TV는 %s에서 만든 %d년형 %d인치 %s TV입니다\n",
                brand,year,size, type);
    }
}

