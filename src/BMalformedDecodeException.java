import primitives.BencoderObjectType;

public class BMalformedDecodeException extends Exception {
    public BMalformedDecodeException(BencoderObjectType type, String found)
    {
        super("EXPECTED STRING" + type.toString() + " found: " + found);
    }
}
