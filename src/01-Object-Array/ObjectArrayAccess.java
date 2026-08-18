public class ObjectArrayAccess {

    public static void main(String[] args) {

        Object[] data = {"Java", 100, 25.5, true};

        System.out.println(data[0]);
        System.out.println(data[1]);

        data[0] = "Collection";
        data[1] = 200;

        System.out.println(data[0]);
        System.out.println(data[1]);
    }
}