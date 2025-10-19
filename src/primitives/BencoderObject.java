package primitives;

public abstract class BencoderObject<T> {
    BencoderObjectType type;
    T value;


    public BencoderObject(BencoderObjectType type, T value) {
        this.type = type;
        this.value = value;
    }

    public BencoderObjectType getType() {
        return type;
    }

    public T getValue() {
        return value;
    }

    public abstract String toEncodeString();
}
