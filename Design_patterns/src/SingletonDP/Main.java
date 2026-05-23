package SingletonDP;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;


public class Main 
{
	public static void main(String[] args) throws NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, FileNotFoundException, IOException, ClassNotFoundException
	{
		Samosa samosa1 = Samosa.getSamosa();
		System.out.println("hashcode of samosa1 : "+samosa1.hashCode());
		
		Samosa samosa2 = Samosa.getSamosa();
		System.out.println("hashcode of samosa2 : "+samosa2.hashCode());
		
		Jalebi jalebi1 = Jalebi.getJalebi();
		Jalebi jalebi2 = Jalebi.getJalebi();
		
		System.out.println("hascode of jalebi1 : "+jalebi1.hashCode());
		System.out.println("hascode of jalebi2 : "+jalebi2.hashCode());
		
		
		//Reflection API to break singleton pattern
		Samosa s1 = Samosa.getSamosa();
		System.out.println(s1.hashCode());
		
		Constructor<Samosa> constructor = Samosa.class.getDeclaredConstructor();
		constructor.setAccessible(true);
		Samosa s2 = constructor.newInstance();
		System.out.println(s2.hashCode());
		
		
		//using enums
		Example2 ex2 = Example2.INSTANCE;
		System.out.println(ex2.hashCode());
		
		Example2 ex3 = Example2.INSTANCE;
		System.out.println(ex3.hashCode());
		
		/*
		//                   serialization and desirialization
		Samosa samosa = Samosa.getSamosa();
		ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("abc.ob"));
		oos.writeObject(samosa);
		
		System.out.println("serialization done");
		ObjectInputStream ois = new ObjectInputStream(new FileInputStream("abc.ob"));
		Samosa s3 = (Samosa)ois.readObject();
		System.out.println(s3.hashCode());
		
		*/
		
		
		
		
	}

}
