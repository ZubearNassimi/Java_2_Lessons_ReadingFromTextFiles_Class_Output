/**
 * @author Zubear Nassimi
 */
package ReadingFromTextFiles.Class;
import java.io.*;
import java.util.*;

public class Class_Output 
{
    public static void main(String[] args) throws IOException, ClassNotFoundException
    {
        File                metaData    = new File("people.bin");
        FileOutputStream    stream      = new FileOutputStream(metaData);
        ObjectOutputStream  output      = new ObjectOutputStream(stream);
        
        ArrayList<Person>   people      = new ArrayList<>();
        
        Person              andy        = new Person("Andy ", 20);
        Person              bob         = new Person("Bob  ", 21);
        Person              calia       = new Person("Calia", 22);
        
        people.add(andy );
        people.add(bob  );
        people.add(calia);
        
        output.writeObject(people);
        
        output.close();
        stream.close();
    }
}

class Person implements Serializable
{
    String name;
    int    age;
    
    public Person(String name, int age)
    {
        this.name = name;
        this.age  = age;
    }
}