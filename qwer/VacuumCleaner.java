package qwer;

public class VacuumCleaner extends Appliances{

    private int power;

    public VacuumCleaner(String brand, double weight, String color, int power){
        super(brand, weight, color);
        this.power = power;
    }

    public void proverkaPower(){
        if (this.power > 0)
            System.out.println("Рабочий пылесос");
        else{
            System.out.println("Бракованный пылесос");
        }

    }


    public void zapuskVcl(){
        if (this.power > 0)
            System.out.println("Можно начинать работу");
        else{
            System.out.println("Пылесос не может начать работу");
        }

    }

    @Override
    public void showInfo() {
        System.out.println("Пылесос: " + getValues() + ". Мощность: " + power);
    }


}
