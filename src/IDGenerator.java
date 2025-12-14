public class IDGenerator {

    private static int id = 100;

    public static int generateId() {
        return ++id;
    }
}
