package librarymanagement.data;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class FileStorage {

    public static void save(String fileName, Object list) throws Exception {
        ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fileName));
        output.writeObject(list);
        output.close();
    }

    public static Object load(String fileName) throws Exception {
        ObjectInputStream input = new ObjectInputStream(new FileInputStream(fileName));
        Object list = input.readObject();
        input.close();
        return list;
    }
}
