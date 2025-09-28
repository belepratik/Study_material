package generic;

class BaseData<T>{}

public class Data<T> extends BaseData<T> implements IData<T> {
    private T data;

    @Override
    public void setData(T data) {
        this.data = data;
    }

    public Data(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }
}
