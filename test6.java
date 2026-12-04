class Counter {
    static int staticCount = 0; // Shared across all objects
    int instanceCount = 0;      // Unique to each object

    void increment() {
        staticCount++;
        instanceCount++;
        System.out.println("Static: " + staticCount + " | Instance: " + instanceCount);
    }
}

public class test6 {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        c1.increment(); // Static: 1 | Instance: 1

        Counter c2 = new Counter();
        c2.increment(); // Static: 2 | Instance: 1

        Counter c3 = new Counter();
        c3.increment(); // Static: 3 | Instance: 1
    }
}