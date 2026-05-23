package SingletonDP;

public class Example
{
    //lazy way create singleton
    private static Example example;
    private Example() {
    }
    public static Example getEx() {
        if(example == null)
        {
            example = new Example();
        }
        return example;
    }

    //eager way to create single ton
    private static Example example2 = new Example();
    public static Example getExample2(){
        return example2;
    }

    public static void main(String[] args) {
        Example ex1 = Example.getEx();
        System.out.println(ex1.hashCode());

        Example ex2 = Example.getEx();
        System.out.println(ex2.hashCode());

        System.out.println(Example.getExample2().hashCode());
        System.out.println(Example.getExample2().hashCode());
    }
}
