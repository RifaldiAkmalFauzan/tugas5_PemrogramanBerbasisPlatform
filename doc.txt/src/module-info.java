module doc.txt {
    requires doc.core;
    provides doc.DocumentProcessor with doc.txt.PlainTextProcessor;
}