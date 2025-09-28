package generic_collection;

import java.util.List;

public class Box<T> {

    private List<T> t;

    public Box(List<T> t) {
        this.t = t;

    }
    
    public void set(List<T> t) {
        this.t = t;
    }
    
    public List<T> get() {
        return this.t;
    }

}
