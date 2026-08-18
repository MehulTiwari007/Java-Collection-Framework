public class MixedObjectArray {

    public static void main(String[] args) {

        Object[] data = new Object[5];

        data[0] = 100;
        data[1] = "Java";
        data[2] = 25.5;
        data[3] = true;
        data[4] = 'A';

        for (Object value : data) {
            System.out.println(value);
        }
    }
}