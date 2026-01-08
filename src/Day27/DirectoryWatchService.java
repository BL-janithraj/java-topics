package Day27;
import java.nio.file.*;

public class DirectoryWatchService {

    public static void main(String[] args) throws Exception {

        WatchService watchService = FileSystems.getDefault().newWatchService();
        Path path = Paths.get("PayrollDir");

        path.register(watchService,
                StandardWatchEventKinds.ENTRY_CREATE,
                StandardWatchEventKinds.ENTRY_DELETE);

        System.out.println("Watching Directory...");

        WatchKey key = watchService.take();
        for (WatchEvent<?> event : key.pollEvents()) {
            System.out.println("Event: " + event.kind() + " File: " + event.context());
        }
        key.reset();
    }
}

