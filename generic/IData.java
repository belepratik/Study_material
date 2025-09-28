package generic;

interface IBase<T>{} // interface can be generic

public interface IData<T> extends IBase<T> {
    public void setData(T data);
    public T getData();
}
