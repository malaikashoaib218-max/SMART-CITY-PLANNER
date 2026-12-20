import java.io.File;
import java.util.Scanner;

// Main class reads the city file and starts the application.
public class Main {
    public static void main(String[] args) {
        Graph city = new Graph(30);

        try {
            File dataFile = new File("data/city.txt");
            // Also support running when Eclipse uses the parent folder as its working directory.
            if (!dataFile.exists()) {
                dataFile = new File("SmartCityConnect/data/city.txt");
            }
            if (!dataFile.exists()) {
                // Last fallback: locate data beside the imported project using the class location.
                File classFolder = new File(Main.class.getProtectionDomain()
                        .getCodeSource().getLocation().toURI());
                File projectFolder = classFolder.isDirectory() ? classFolder : classFolder.getParentFile();
                for (int i = 0; i < 3 && projectFolder != null && !dataFile.exists(); i++) {
                    dataFile = new File(projectFolder, "data/city.txt");
                    projectFolder = projectFolder.getParentFile();
                }
            }
            if (!dataFile.exists()) {
                throw new java.io.FileNotFoundException("Could not locate data/city.txt");
            }
            Scanner file = new Scanner(dataFile);

            int locationCount = file.nextInt();
            int roadCount = file.nextInt();

            for (int i = 0; i < locationCount; i++) {
                String name = file.next();
                String type = file.next();
                city.addLocation(name, type);
            }

            for (int i = 0; i < roadCount; i++) {
                String from = file.next();
                String to = file.next();
                double distance = file.nextDouble();
                city.addRoad(from, to, distance);
            }

            file.close();

            System.out.println("City data loaded successfully.");
            System.out.println("Total locations: " + locationCount);
            System.out.println("Total roads: " + roadCount);

            city.runMenu();

        } catch (Exception e) {
            System.out.println("Could not load city data: " + e.getMessage());
            System.out.println("Keep the data folder (with city.txt) in the SmartCityConnect project.");
            e.printStackTrace();
        }
    }
}
