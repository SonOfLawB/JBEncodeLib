package primitives;

public class BencoderString extends BencoderObject<String> {
    public BencoderString(String value) {
        super(BencoderObjectType.STRING, value);
    }




    @Override
    public String toString() {
        return value;
    }

    @Override
    public String toEncodeString() {
        return value.length() + ":" + value;
    }
}
