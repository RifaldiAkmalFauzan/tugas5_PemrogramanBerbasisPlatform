package doc;

import java.util.ServiceLoader;

public class MainApp {
    public static void main(String[] args) {
        ServiceLoader<DocumentProcessor> loader = ServiceLoader.load(DocumentProcessor.class);
        for (DocumentProcessor processor : loader) {
            processor.process("Hello from ServiceLoader!");
        }
    }
}
