package primitives;

import java.util.List;

public class BencoderList extends BencoderObject<List<BencoderObject<?>>> {
    public BencoderList(List<BencoderObject<?>> value) {
        super(BencoderObjectType.LIST, value);
    }

    @Override
    public String toEncodeString() {
        StringBuilder sb = new StringBuilder();

        sb.append("l");
        for (BencoderObject<?> value : value) sb.append(value.toEncodeString());
        sb.append('e');

        return sb.toString();
    }
}
