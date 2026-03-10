package Lesson1;
//class Constructor

public class Cube {
	int length;
	int breath;
	int hight;
	public int getCubeVolume() {
		return (length*breath*hight);
			}

	Cube(){
		length=10;
		breath=20;
		hight=10;		
		
	}
	//Constructor Overloding
	
	Cube (int l,int b,int h){
		length=l;
		breath=b;
		hight=h;
		
	}
	
}
