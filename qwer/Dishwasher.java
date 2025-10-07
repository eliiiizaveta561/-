package qwer;

public class Dishwasher extends Appliances{

    public int price;
    private boolean dry_kn;

    public Dishwasher(String brand, double weight) {
        super(brand, weight);
    }

    public Dishwasher(String brand, double weight, boolean dry_kn, int price) {
        super(brand, weight);
        this.dry_kn = dry_kn;
        this.price = price;
    }

        //Запуск мойки
    public void startWash() {
        System.out.println("Процесс мойки запущен");
    }

    @Override
    public void showInfo() {
        if (dry_kn)
            System.out.println("Посудомоечная машина: " + getValues() + ". Цена: " + price + "Посуда сухая, режим сушки выключен");
        else{
            System.out.println("Посудомоечная машина: " + getValues() + ". Цена: " + price + "Посуда пока сырая, режим сушки запущен");
        }
    }


    public void finishWash() {
        System.out.println("Процесс мойки остановлен, посуда чистая и сухая");
    }





}





