class VarArgMethods{

    // Varargs: "int... numbers" means the method accepts any number of int arguments.
    // Inside the method, 'numbers' behaves like an int[] array.
    static int add(int... numbers){
        int sum = 0;
        for(int n : numbers){
            sum += n;
        }
        return sum;
    }

    public static void main(String[] args){
        // Call with different numbers of arguments - same method
        System.out.println("No numbers    : " + add());
        System.out.println("One number    : " + add(5));
        System.out.println("Two numbers   : " + add(10, 20));
        System.out.println("Five numbers  : " + add(1, 2, 3, 4, 5));

        // You can also pass an array directly
        int[] data = {7, 8, 9};
        System.out.println("From an array : " + add(data));
    }
}
