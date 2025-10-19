import primitives.*;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class BDecodeStream extends BufferedInputStream {

    public BDecodeStream(InputStream in) {
        super(in);
    }

    public BDecodeResult<BencoderInteger> tryDecodeInteger() throws IOException {
        if (peek() != 'i') {
            return new BDecodeResult<>(new BMalformedDecodeException(BencoderObjectType.INTEGER, "" + peek()));
        }

        Optional<Character> read;
        StringBuilder number = new StringBuilder();

        while (true) {
            read = char_read();

            if (read.isEmpty())
                return new BDecodeResult<>(new BMalformedDecodeException(BencoderObjectType.INTEGER, "END OF STREAM"));

            if (read.get() == 'e')
                break;

            number.append(read);
        }

        return new BDecodeResult<>(new BencoderInteger(Integer.parseInt(number.toString())));
    }


    private BDecodeResult<Map<BencoderString, BencoderObject<?>>> decodeDictionaryKey(Map<BencoderString, BencoderObject<?>> map) throws IOException {
        char character = peek();

        if (character == 'e') {
            char_read();
            return new BDecodeResult<>(map);
        }

        BDecodeResult<BencoderString> key = tryDecodeString();

        if (key.isFailure()) {
            return new BDecodeResult<>(new BMalformedDecodeException(BencoderObjectType.STRING, "NO KEY"));
        }

        char peek_char = peek();
        if (peek_char == 'i') {
            BDecodeResult<BencoderInteger> integer = tryDecodeInteger();
            if (integer.isFailure()) {
                return new BDecodeResult<>(integer.getException());
            }
            map.put(key.getValue(), integer.getValue());
        } else if (peek_char == 'l') {

            BDecodeResult<BencoderList> result = tryDecodeList();
            if (result.isFailure()) {
                return new BDecodeResult<>(result.getException());
            }
            map.put(key.getValue(), result.getValue());
        } else if (peek_char == 'd') {
            BDecodeResult<BencoderInteger> result = tryDecodeInteger();
            if (result.isFailure()) {
                return new BDecodeResult<>(result.getException());
            }

            map.put(key.getValue(), result.getValue());
        } else if (Character.isDigit(peek_char)) {
            BDecodeResult<BencoderString> result = tryDecodeString();
            if (result.isFailure()) {
                return new BDecodeResult<>(result.getException());
            }
            map.put(key.getValue(), result.getValue());
        }
        return decodeDictionaryKey(map);
    }

    public BDecodeResult<BencoderDictionary> tryDecodeDictionary() throws IOException {
        if (peek() != 'd') {
            return new BDecodeResult<>(new BMalformedDecodeException(BencoderObjectType.DICTIONARY, "" + peek()));
        }
        char_read();

        BDecodeResult<Map<BencoderString, BencoderObject<?>>> result = decodeDictionaryKey(new HashMap<>());

        if (result.isFailure()) {
            return new BDecodeResult<>(result.getException());
        }

        return new BDecodeResult<>(new BencoderDictionary(result.getValue()));
    }

    public BDecodeResult<BencoderString> tryDecodeString() throws IOException {
        Optional<Character> read;
        StringBuilder sb = new StringBuilder();

        while (true) {
            read = char_read();
            if (read.isEmpty())
                return new BDecodeResult<>(new BMalformedDecodeException(BencoderObjectType.STRING, "END OF STREAM"));

            if (read.get() == ':')
                break;

            sb.append(read);
        }

        int length = Integer.parseInt(sb.toString());
        sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            read = char_read();
            if (read.isEmpty()) {
                return new BDecodeResult<>(new BMalformedDecodeException(BencoderObjectType.STRING, "END OF STREAM"));
            }
            sb.append(read.get());
        }

        return new BDecodeResult<>(new BencoderString(sb.toString()));
    }

    public BDecodeResult<BencoderList> tryDecodeList() throws IOException {
        ArrayList<BencoderObject<?>> list = new ArrayList<>();
        Optional<Character> firstChar = char_read();

        if (firstChar.isEmpty()) {
            return new BDecodeResult<>(new BMalformedDecodeException(BencoderObjectType.LIST, "END OF STREAM"));
        }
        char c = peek();

        while (c != 'e') {
            // ITS A NUMBER
            if (c == 'i') {
                BDecodeResult<BencoderInteger> result = tryDecodeInteger();
                if (result.isFailure())
                    return new BDecodeResult<>(result.getException());

                list.add(result.getValue());
            }
            // ITS A LIST
            else if (c == 'l') {
                BDecodeResult<BencoderList> result = tryDecodeList();

                if (result.isFailure())
                    return new BDecodeResult<>(result.getException());

                list.add(result.getValue());
            }
            // DICTIONARY
            else if (c == 'd') {
                // TODO
                BDecodeResult<BencoderDictionary> result = tryDecodeDictionary();

                if (result.isFailure())
                    return new BDecodeResult<>(result.getException());

                list.add(result.getValue());
            }
            // STRING
            else if (Character.isDigit(c)) {
                BDecodeResult<BencoderInteger> result = tryDecodeInteger();
                if (result.isFailure())
                    return new BDecodeResult<>(result.getException());
                list.add(result.getValue());
            } else {
                return new BDecodeResult<>(new BMalformedDecodeException(BencoderObjectType.STRING, "NONE"));
            }

            c = peek();
        }

        return new BDecodeResult<>(new BencoderList(list));
    }

    private char peek() throws IOException {
        mark(10);
        char c = (char) read();
        reset();
        return c;
    }

    private Optional<Character> char_read() throws IOException {
        int read = read();

        if (read == -1) {
            return Optional.empty();
        }

        return Optional.of((char) read);
    }
}
