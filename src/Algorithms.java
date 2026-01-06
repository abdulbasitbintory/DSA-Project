public class Algorithms {

    public void display(PropertyEstateAgency[] array, int size) {
        if (size <= 0) {
            System.out.println("NO PLOTS");
            return;
        }

        System.out.println("Property Estate Agency");
        for (int i = 0; i < size; i++) {
            System.out.println(array[i]);
        }
    }

    // Bubble sort by ID
    public void bubbleSortById(PropertyEstateAgency[] array, int size) {
        if (size <= 1) return;

        for (int i = 0; i < size - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < size - 1 - i; j++) {
                if (array[j].id > array[j + 1].id) {
                    PropertyEstateAgency temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) break;
        }
    }

    // Bubble sort by Price
    public void bubbleSortByPrice(PropertyEstateAgency[] array, int size) {
        if (size <= 1) return;

        for (int i = 0; i < size - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < size - 1 - i; j++) {
                if (array[j].price > array[j + 1].price) {
                    PropertyEstateAgency temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) break;
        }
    }

    // Binary Search by ID (array must be sorted by ID, only first 'size' elements)
    public int binarySearchById(int id, PropertyEstateAgency[] array, int size) {
        int left = 0;
        int right = size - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid].id == id) return mid;
            if (array[mid].id < id) left = mid + 1;
            else right = mid - 1;
        }

        return -1;
    }

    public int linearSearchByName(String name, PropertyEstateAgency[] array, int size) {
        if (name == null) return -1;
        String key = name.trim();

        for (int i = 0; i < size; i++) {
            if (array[i].name.equalsIgnoreCase(key)) {
                return i;
            }
        }
        return -1;
    }
}