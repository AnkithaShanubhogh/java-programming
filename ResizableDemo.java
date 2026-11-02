interface Resizable{
void resizeWidth(int width);
void resizeHeight(int height);
}

public class ResizableDemo{
public static void main(String[] args){
Rectangle rect=new Rectangle(10,5);

System.out.println("Initial dimensions:");
rect.display();

rect.resizeWidth(20);
rect.resizeHeight(15);

System.out.println("After Resizing:");
rect.display();
}
}