public class ObjectArrayLoop {

    public static void main(String[] args) {

        Object[] data = {10, "Java", 25.5, true, 'A'};

        for (int i = 0; i < data.length; i++) {
            System.out.println(data[i]);
        }
    }
}