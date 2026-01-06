import java.io.*;
import java.util.Scanner;

public class DynamicFunction {
    private int size;
    private PropertyEstateAgency[] array;

    private final Algorithms a = new Algorithms();
    private static final String FILE_NAME = "plot.txt";

    public DynamicFunction() {
        size = 0;
        array = new PropertyEstateAgency[4];
        loadFromFile();
    }

    // ---------- Input Helpers (no nextInt/nextLine problems) ----------
    private int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("INVALID NUMBER. TRY AGAIN.");
            }
        }
    }

    private String readString(Scanner sc, String prompt) {
        System.out.println(prompt);
        return sc.nextLine().trim();
    }

    // ---------- Array Helpers ----------
    private void ensureCapacity() {
        if (size < array.length) return;

        PropertyEstateAgency[] temp = new PropertyEstateAgency[array.length * 2];
        for (int i = 0; i < size; i++) temp[i] = array[i];
        array = temp;
    }

    private boolean idExists(int id) {
        for (int i = 0; i < size; i++) {
            if (array[i].id == id) return true;
        }
        return false;
    }

    private void addInternal(PropertyEstateAgency plot) {
        if (plot == null) return;
        ensureCapacity();
        array[size++] = plot;
    }

    // ---------- Features ----------
    public void addPlot(Scanner sc) {
        int id;
        while (true) {
            id = readInt(sc, "ENTER THE ID OF THE PLOT:");
            if (idExists(id)) System.out.println("ID ALREADY EXISTS. TRY AGAIN.");
            else break;
        }

        String name = readString(sc, "ENTER THE NAME OF THE PLOT:");
        int price = readInt(sc, "ENTER THE PRICE OF THE PLOT:");
        String location = readString(sc, "ENTER THE LOCATION OF THE PLOT:");

        addInternal(new PropertyEstateAgency(id, name, location, price));
        System.out.println("PLOT ADDED SUCCESSFULLY");
        saveToFile();
    }

    public void viewAllById() {
        if (size == 0) {
            System.out.println("NO PLOTS");
            return;
        }
        a.bubbleSortById(array, size);
        a.display(array, size);
    }

    public void viewAllByPrice() {
        if (size == 0) {
            System.out.println("NO PLOTS");
            return;
        }
        a.bubbleSortByPrice(array, size);
        a.display(array, size);
    }

    public void bookPlot(Scanner sc) {
        if (size == 0) {
            System.out.println("NO PLOTS AVAILABLE");
            return;
        }

        a.bubbleSortById(array, size);
        int id = readInt(sc, "ENTER THE PLOT ID:");

        int index = a.binarySearchById(id, array, size);
        if (index == -1) {
            System.out.println("NO SUCH PLOT WITH THAT ID FOUND");
            return;
        }

        if (!array[index].isBooked) {
            array[index].isBooked = true;
            System.out.println(array[index]);
            System.out.println("SUCCESSFULLY BOOKED");
            saveToFile();
        } else {
            System.out.println("ALREADY BOOKED");
        }
    }

    public void removePlot(Scanner sc) {
        if (size == 0) {
            System.out.println("NO PLOTS TO REMOVE");
            return;
        }

        a.bubbleSortById(array, size);
        int id = readInt(sc, "ENTER THE ID OF THE PLOT YOU WANT TO REMOVE:");

        int index = a.binarySearchById(id, array, size);
        if (index == -1) {
            System.out.println("NO SUCH PLOT WITH THAT ID");
            return;
        }

        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        array[size - 1] = null;
        size--;

        System.out.println("REMOVED SUCCESSFULLY");
        saveToFile();
    }

    public void updatePlot(Scanner sc) {
        if (size == 0) {
            System.out.println("NO PLOTS AVAILABLE");
            return;
        }

        a.bubbleSortById(array, size);
        int id = readInt(sc, "ENTER THE ID OF THE PLOT YOU WANT TO UPDATE:");

        int index = a.binarySearchById(id, array, size);
        if (index == -1) {
            System.out.println("NO SUCH PLOT FOUND WITH THAT ID.");
            return;
        }

        String newName = readString(sc, "ENTER THE NEW NAME OF THE PLOT:");
        int newPrice = readInt(sc, "ENTER THE NEW PRICE OF THE PLOT:");
        String newLocation = readString(sc, "ENTER THE NEW LOCATION OF THE PLOT:");

        array[index].name = newName;
        array[index].price = newPrice;
        array[index].location = newLocation;

        System.out.println("PLOT UPDATED SUCCESSFULLY.");
        saveToFile();
    }

    public void searchPlotByName(Scanner sc) {
        if (size == 0) {
            System.out.println("NO PLOTS AVAILABLE");
            return;
        }

        String name = readString(sc, "ENTER THE NAME OF THE PLOT:");
        int index = a.linearSearchByName(name, array, size);

        if (index == -1) {
            System.out.println("NOT FOUND");
        } else {
            System.out.println("FOUND!");
            System.out.println(array[index]);
        }
    }

    // ---------- File Handling ----------
    public void saveToFile() {
        File file = new File(FILE_NAME);

        try (BufferedWriter w = new BufferedWriter(new FileWriter(file))) {
            for (int i = 0; i < size; i++) {
                w.write(array[i].toCsvLine());
                w.newLine();
            }
            System.out.println("DATA SAVED TO FILE: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("ERROR SAVING DATA: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            // Not an error; first run may not have file yet
            return;
        }

        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = r.readLine()) != null) {
                try {
                    PropertyEstateAgency p = PropertyEstateAgency.fromCsvLine(line);
                    if (p != null) addInternal(p);
                } catch (Exception ignoredBadLine) {
                    // skip bad lines
                }
            }
        } catch (IOException e) {
            System.out.println("ERROR LOADING DATA: " + e.getMessage());
        }
    }
}