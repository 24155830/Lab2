class count {
    static int objectCount = 0;
    count() {
        objectCount++;
    }
    static int getObjectCount() {
        return objectCount;
    }
}
class Main {
    public static void main(String[] args) {
        count obj1 = new count();
        count obj2 = new count();
        count obj3 = new count();
        count obj4 = new count();
        System.out.println("No of objects=" + count.getObjectCount());
    }
}