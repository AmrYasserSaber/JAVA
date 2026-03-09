package LAB3.Exercise1;


interface Function <T,R> {
    R apply(T t);
}

public class Temp implements Function <Float,Float> {
    @Override
    public Float apply(Float t) {
        return (t*9/5)+32;
    }

}