public class rectangle extends shape {
    //Attribute
    private String color;

    //Constructor
    public rectangle (String color , int length , int width){
        super (length , width);
        this.color = color;
    }

    //set and get
    public void setColor(String color){
        this.color = color;
    }
    public String getColor(){
        return color;
    }

    //Method for counting rectangle's area
    public void CompareArea(){
        double area = this.length * this.width;
        System.out.println("Area of the rectangle is: " + area );

    }

}
