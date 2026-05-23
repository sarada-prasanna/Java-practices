package SingletonDP;

public class EagerSingleton
{
    private static final EagerSingleton instanc = new EagerSingleton();

    private EagerSingleton(){

    }
    public static EagerSingleton getInstance()
    {
        return instanc;
    }
}
