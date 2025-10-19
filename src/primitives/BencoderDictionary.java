package primitives;

import java.util.HashMap;
import java.util.Map;

public class BencoderDictionary extends BencoderObject<Map<BencoderString, BencoderObject<?>>> {
    public BencoderDictionary(Map<BencoderString, BencoderObject<?>> value) {
        super(BencoderObjectType.DICTIONARY, value);
    }

    public BencoderDictionary() {
        super(BencoderObjectType.DICTIONARY, new HashMap<>());
    }

    public void addValue(String key, BencoderObject<?> value)
    {
        this.value.put(new BencoderString(key), value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb
                .append("{")
                .append('\n');
        for (Map.Entry<BencoderString, BencoderObject<?>> entry : value.entrySet()) {
            sb.append('\t')
                    .append(entry.getKey())
                    .append(" : ")
                    .append(entry.getValue())
                    .append(",\n");
        }
        sb.append('}');
        return sb.toString();
    }

    @Override
    public String toEncodeString() {
        StringBuilder sb = new StringBuilder();

        sb.append('d');

        for (Map.Entry<BencoderString, BencoderObject<?>> entry : value.entrySet())
            sb.append(entry.getKey().toEncodeString())
                    .append(entry.getValue().toEncodeString());

        sb.append('e');

        return sb.toString();
    }
}
