# Property Estate Agency (Java)

Console-based **Property Estate Agency** management system written in Java. The project stores plot records in a custom **dynamic array** (no Java collection classes are used) and supports **sorting**, **searching**, **booking**, **updating**, and **deleting** plots. Data is persisted to a local text file (`plot.txt`) using a simple CSV-like format.

## Features
- Password-protected access (hardcoded in `Main.java`)
- Add new plot (unique ID enforced)
- View all plots:
  - Sorted by **Price**
  - Sorted by **ID**
- Update plot details (name, price, location)
- Remove a plot by ID
- Book a plot by ID (prevents double booking)
- Search a plot by name (case-insensitive)
- File persistence (auto-load on start, save after changes)

## Project Files
- `Main.java`  
  Menu-driven program + password check + calls features from `DynamicFunction`.
- `DynamicFunction.java`  
  Core logic: dynamic array handling, add/update/remove/book/search, file I/O.
- `Algorithms.java`  
  Sorting + searching utilities:
  - Bubble Sort by ID
  - Bubble Sort by Price
  - Binary Search by ID (requires sorted-by-ID array)
  - Linear Search by Name
- `PropertyEstateAgency.java`  
  Model class for a plot + CSV conversion methods.

## Data Storage
- File name: `plot.txt` (created in the program’s working directory)
- Format per line:
  ```txt
  id,name,price,location,YES/NO
  ```
  Example:
  ```txt
  101,Green Villa,5000000,Lahore,NO
  ```

Notes:
- Commas in `name` and `location` are replaced with spaces when saving to keep parsing simple.
- Bad/invalid lines in the file are skipped during loading.

## Algorithms Used
### Sorting
- **Bubble Sort** is used to sort plots by:
  - ID (`bubbleSortById`)
  - Price (`bubbleSortByPrice`)
- Time Complexity: **O(n²)** average/worst, **O(n)** best (with early-exit optimization)

### Searching
- **Binary Search by ID** (`binarySearchById`)  
  Requires the array to be sorted by ID first.  
  Time Complexity: **O(log n)**, Space: **O(1)**
- **Linear Search by Name** (`linearSearchByName`)  
  Case-insensitive match using `equalsIgnoreCase`.  
  Time Complexity: **O(n)**, Space: **O(1)**

### Dynamic Array (Custom Resizing)
- Plots are stored in a manually managed array that doubles in size when full.
- `ensureCapacity()` performs resizing.
- Append operation: **O(1) amortized**, resize cost **O(n)** occasionally.

## Notes / Limitations
- Password is hardcoded in `Main.java`.
- Booking status is stored as `YES/NO` in the file.
- Sorting uses Bubble Sort for simplicity (not optimized for large datasets).
- Program assumes valid integer ranges for `id` and `price` (input is validated as integer format, not range).
