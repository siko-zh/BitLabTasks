package Module_3.Week_3.Generics.Task3;

public class Product<T> {
    private String name; // название товара
    private float price; // цена товара
    private T category; // категория товара, где T - параметризованный тип, который может быть любым.

    public Product(String name, float price, T category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public Product() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public T getCategory() {
        return category;
    }

    public void setCategory(T category) {
        this.category = category;
    }

    String getData(){
        return "Product: {" + name + "}, Price: {" + price + "}, Category: {" + category + "}";
    }
}
