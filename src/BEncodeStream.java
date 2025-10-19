import primitives.BencoderObject;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class BEncodeStream extends BufferedOutputStream {

    public BEncodeStream(OutputStream out) {
        super(out);
    }

    public BEncodeStream encode(BencoderObject<?> value) throws IOException {
        write(value.toEncodeString().getBytes());
        return this;
    }

}
