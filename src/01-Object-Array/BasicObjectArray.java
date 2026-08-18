public class BasicObjectArray {

    public static void main(String[] args) {

        Object[] data = new Object[5];

        data[0] = 10;
        data[1] = 20;
        data[2] = 30;
        data[3] = 40;
        data[4] = 50;

        for (Object value : data) {
            System.out.println(value);
        }
    }
}