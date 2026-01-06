public class PropertyEstateAgency {
    public int id;
    public String name;
    public String location;
    public int price;
    public boolean isBooked;

    public PropertyEstateAgency(int id, String name, String location, int price) {
        this.id = id;
        this.name = (name == null) ? "" : name.trim();
        this.location = (location == null) ? "" : location.trim();
        this.price = price;
        this.isBooked = false;
    }

    // Keep file format simple: id,name,price,location,YES/NO
    public String toCsvLine() {
        return id + "," + clean(name) + "," + price + "," + clean(location) + "," + (isBooked ? "YES" : "NO");
    }

    public static PropertyEstateAgency fromCsvLine(String line) {
        if (line == null) return null;
        line = line.trim();
        if (line.isEmpty()) return null;

        String[] data = line.split(",", -1);
        if (data.length < 5) return null;

        int id = Integer.parseInt(data[0].trim());
        String name = data[1].trim();
        int price = Integer.parseInt(data[2].trim());
        String location = data[3].trim();
        boolean booked = data[4].trim().equalsIgnoreCase("YES");

        PropertyEstateAgency p = new PropertyEstateAgency(id, name, location, price);
        p.isBooked = booked;
        return p;
    }

    // Avoid breaking CSV if user types commas
    private static String clean(String s) {
        return s.replace(",", " ");
    }

    @Override
    public String toString() {
        return "ID = " + id +
                ", name = '" + name + '\'' +
                ", location = '" + location + '\'' +
                ", price = Rs " + price +
                ", BOOKED STATUS = " + (isBooked ? "YES" : "NO");
    }
}