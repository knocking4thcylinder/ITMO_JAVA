package lab34.records;

public record Location(String street, Integer position) {
    @Override
    public String toString() {
        return street + " " + position;
    }
}
