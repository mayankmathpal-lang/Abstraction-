class AeroPlane2{
		public void takingOff() {
			System.out.println("AeroPlaNE MUST take off to fly");
		}
		public void fly() {
			System.out.println("AeroPlane is flying");
		}
		public void landing() {
			System.out.println("AeroPlane is landing");
		}	
}

   class Airport  {
	   
	   public void Permit(AeroPlane2 aeroplane) {
		   aeroplane.takingOff();
		   aeroplane.fly();
		   aeroplane.landing();
		   }      	
}

	class CargoPlane2 extends AeroPlane2{
		
		public void takingOff(){
			System.out.println("CargoPlane requires longer runway to takeoff");
		}
		
		public void fly() {
			System.out.println("Cargoplane is flying");
		}
		public void landing() {
			System.out.println("Cargoplane is landing");
		}
		
	}

	class FighterPlane2 extends AeroPlane2{
		public void takingOff() {
			System.out.println("FighterPlane requires shorter runway to takeOff");
		}
		public void fly() {
			System.out.println("FighterPlane is flying");
		}
		public void landing() {
			System.out.println("FighterPlane is landing");
		}	
	}
	
	class PassengerPlane2 extends AeroPlane2{
		public void takingOff() {
			System.out.println("PassengerPlane1 requires medium runway to fly");
		}
		
		public void fly() {
			System.out.println("PassengerPlane is flying");
		}
		
		public void landing() {
			System.out.println("PassengerPlane is landing");
		}
	}
	

	

public class Launchpoly2 {
   public static void main(String[] args) {
	
	  CargoPlane2 cp = new CargoPlane2();
	   FighterPlane2 fp = new FighterPlane2();
	   PassengerPlane2 pp = new PassengerPlane2();
	  
	   
	   Airport a = new Airport();      //  Polymorphism
	   a.Permit(cp);
	   a.Permit(fp);
	   a.Permit(pp);
	  
	   
}
}
