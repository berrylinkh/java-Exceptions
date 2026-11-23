package exceptions.eleventwenty;

public class RethrowingException {
    public static void someMethod2() throws Exception {
        throw new Exception("Fail to load");
    }

    public static void someMethod() throws Exception {
        try {
            someMethod2();
        } catch (Exception e) {
            System.out.println("Exception in Method");
        }
    }
    public static void main(String[]args){
            try{
                someMethod();
            }catch(Exception e){
            System.out.println("Exception caught in main");

            }
        }
}

