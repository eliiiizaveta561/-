package qwer;


public class Fridge extends Appliances {

    private boolean have_freezer;


    public Fridge(String brand, double weight, String color) {
        super(brand, weight, color);
    }

    public Fridge(String brand, double weight, String color, boolean have_freezer) {
        super(brand, weight, color);
        this.have_freezer = have_freezer;
    }

    public void setFreezer(boolean freezer){
        have_freezer = freezer;
    }


    public void coolDown() {
        System.out.println(getValues() + "Охлаждение продуктов началось.");
    }

    public void defrost() {
        System.out.println(getValues() + "Запущен процесс разморозки.");
    }

    public void showInfo() {
        if (have_freezer)
            System.out.println("Морозильная камера присутствует");
        else {
            System.out.println("Морозильная камера отсутствует");
        }
    }

}