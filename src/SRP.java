
public class SRP {

	public static void main(String[] args) {
		House h=new House();
		h.display();
	}
}
class Room{
	public void display() {
		System.out.println("5 Rooms");
	}
}
class House{
	private Room room;
	House(){
		room=new Room();
	}
	void display() {
		room.display();
	}
}