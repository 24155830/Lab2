class OddEven {

    public static void main(String[] args) {


        for(int i=0; i<args.length; i++) {
            System.out.println("args["+i+"]:"+args[i]);
        }

        System.out.println("Even numbers");
        for(int i=0; i<args.length; i++) {

            if(Integer.parseInt(args[i]) % 2 == 0) {
                System.out.println("args["+i+"]:"+args[i]);
            }
        }

        System.out.println("Odd numbers");
        for(int i=0; i<args.length; i++) {

            if(Integer.parseInt(args[i]) % 2 != 0) {
                System.out.println("args["+i+"]:"+args[i]);
            }
        }
    }
}