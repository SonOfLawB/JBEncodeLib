import primitives.BencoderDictionary;
import primitives.BencoderInteger;
import primitives.BencoderString;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    File test = new File("test.txt");
    test.createNewFile();

    BencoderDictionary dictionary = new BencoderDictionary();
    dictionary.addValue("TEST", new BencoderString("BRO"));

    BEncodeStream bEncodeStream = new BEncodeStream(new FileOutputStream(test));

    bEncodeStream
            .encode(new BencoderString("Hello World!"))
            .encode(new BencoderInteger(342341))
            .encode(dictionary);

    bEncodeStream.close();
}