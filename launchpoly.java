    class AeroPlane1{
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


	class CargoPlane1 extends AeroPlane1{
		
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

	class FighterPlane1 extends AeroPlane1{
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



	public class launchpoly{
	
      public static void main(String[] args) {
		
	
		CargoPlane1 cp = new CargoPlane1();
		                                                                  
		
		FighterPlane1 fp = new FighterPlane1();
		      
		AeroPlane1 aeroplane;
		
           aeroplane =cp;       // 1:M
		
           aeroplane.takingOff();
           aeroplane.fly();
           aeroplane.landing();
           
           System.out.println("****************************************");
           
           aeroplane =fp;
           aeroplane.takingOff();
           aeroplane.fly();
           aeroplane.landing();
           
           
           
      }
	}	