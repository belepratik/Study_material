package generic;

public class generic_ex1 {
    public static void main(String[] args) {
        Data<String> data = new Data<>("Hello, World!");
        System.out.println(data.getData());
        
        Data<Integer> data2 = new Data<>(100);
        System.out.println(data2.getData());

        //generic Type : generic class or generic Interface
        
        //subclassing

        Data<String> d3 = new Data<>("Data 3");
        BaseData<String> b1 = d3;
        
        
    }
}
