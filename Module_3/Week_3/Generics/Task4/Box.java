package Module_3.Week_3.Generics.Task4;

import java.util.ArrayList;
import java.util.List;

public class Box<T> {
    private List<T> contents = new ArrayList<>(); // в дженериках нельзя инициализировать массивы таким образом, а коллекции можно.

    public Box() {
    }

    void add(T item){
        contents.add(item);
    }

    List<T> getContents() {
        return contents;
    }
}
