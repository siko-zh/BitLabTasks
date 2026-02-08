package Module_2.Week_4.Abstract.Task3;

abstract class Food {
    private String name;

    public Food(String name) {
        this.name = name;
    }

    public Food() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // добавьте абстрактный метод getCalories(), который возвращает количество калорий
    abstract double getCalories();
}
