package rectangular;

public class Area {
    private double height;
    private double width;

    public double getWidth(){
        return width;
    }
    public void setWidth(double width){
        if (width > 0){
            this.width = width;
            System.out.println("The width of rectangle: " + width);
        }

    }
    public double getHeight(){
        return height;
    }
    public void setHeight(double height){
        if (height > 0){
            this.height = height;
            System.out.println("The height of rectangle: " + height);
        }
    }

    public void getArea(){
        double area = width * height;
        System.out.println("The area for rectangle: " + area);
    }

}
