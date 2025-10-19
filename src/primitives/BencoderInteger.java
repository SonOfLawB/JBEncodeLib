package primitives;

public class BencoderInteger extends BencoderObject<Integer> {
    public BencoderInteger(Integer value) {
        super(BencoderObjectType.INTEGER, value);
    }

    @Override
    public String toString() {
        return value.toString();
    }

    @Override
    public String toEncodeString() {
        return 'i' + value.toString() + 'e';
    }
}
