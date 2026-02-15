class StaticAndInstanceVariable {

    int instanceVar = 50;       // Instance Variable (to access it we need to create an object)
    static int staticVar = 100; // Static Variable	(due to we declear it as a static we can access it without create object )

    public static void main(String[] args) {
        StaticAndInstanceVariable obj = new StaticAndInstanceVariable();

        System.out.println("Instance Variable: " + obj.instanceVar);
        System.out.println("Static Variable: " + staticVar);
    }
}
