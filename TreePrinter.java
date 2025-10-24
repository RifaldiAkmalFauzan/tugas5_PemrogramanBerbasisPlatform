import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class TreePrinter {
    public static void main(String[] args) throws IOException {
        Path start = args.length > 0 ? Paths.get(args[0]) : Paths.get(".");
        if (!Files.exists(start)) {
            System.err.println("Path not found: " + start);
            System.exit(1);
        }
        final Path base = start.toAbsolutePath().normalize();
        System.out.println(base);
        Files.walkFileTree(base, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                if (!dir.equals(base)) print(dir);
                return FileVisitResult.CONTINUE;
            }
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                print(file);
                return FileVisitResult.CONTINUE;
            }
            private void print(Path p) {
                Path rel = base.relativize(p);
                int depth = rel.getNameCount();
                String indent = "  ".repeat(Math.max(0, depth - 1));
                String prefix = depth == 0 ? "" : (depth == 1 ? "+-- " : "|-- ");
                System.out.println(indent + prefix + rel.getFileName());
            }
        });
    }
}