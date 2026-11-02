class Rectangle implements Resizable{
private int width;
private int height;

public Rectangle(int width,int height){
this.width=width;
this.height=height;
}
public void resizeWidth(int width){
this.width=width;
System.out.println("Width Resized to:"+width);
}

public void resizeHeight(int height){
this.height=height;
System.out.println("Width Resized to:"+height);
}
public void display(){
System.out.println("Rectangle->Width:"+width+",Height:"+height);
}


}
