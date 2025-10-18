public class square extends shape{
    //Attribute
    private int num;

    //Constructor
    public square (int num , int length , int width){
        super (length , width);
        this.num = num;
    }

    //set and get
    public void setNum(int num){
        this.num = num;
    }
    public int getNum(){
        return num;
    }

    //Method to count area
    public void CompareArea(){
        double area = this.length * this.width;
        System.out.println("Area of the square is: " + area);
    }


}
