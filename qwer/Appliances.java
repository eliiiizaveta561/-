package qwer;

public abstract class Appliances {

    private static int objectCount = 0;

    public Appliances() {
        objectCount ++;
    }

    protected String brand;
    protected double weight;
    protected String color;



    public Appliances(String _brand, double _weight, String _color){
        this();
        setValues(_brand, _weight, _color);
        System.out.println(getValues());
    }

    public Appliances(String brand, double weight){
        this();
        this.brand = brand;
        this.weight = weight;
        System.out.println(getValues());
    }

    public void setValues(String brand, double weight, String color){
         this.brand = brand;
         this.weight = weight;
         this.color = color;

    }

    public abstract void showInfo();

    public static int getObjectCount(){
        return objectCount;
    }


    public String getValues(){
        return "Object brand: " + this.brand + ". Weight: " + this.weight + ". Color: " + this.color;

    }
}