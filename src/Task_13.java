public class Task_13 {
    public static void main(String[] args) {
        Task_13_list list = new Task_13_list();
        System.out.println(list);
        System.out.println(list);
        list.add("q");
        list.add("w");
        list.add("s");
        list.add("d");
        System.out.println(list);
        list.add("e");
        list.add("f");
        list.add("g");
        list.add("h");
        System.out.println(list);

        list.delete("h");
        System.out.println(list);
        list.find("a");
        System.out.println(list);

    }
}
