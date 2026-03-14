abstract class Animal1{     //if any single method of a class is abstracted than the class is abstracted class
     abstract public void eat();

     abstract public void running();     //abstracted method : it is used when method is overridden in every class
     
     public void landing() {
    	 System.out.println("Animal is landing");
     }
      
}
  class Tiger1 extends Animal1{        //this is pasted from previous classes that why some lines commented out.
	
	public void eat() {
		System.out.println("Tiger hunts and eat");
	}
	public void running() {
		System.out.println("Tiger is running to hunt");
	}
	
	  public void landing() {
	    	 System.out.println("Tiger is landing");
	     }
	
}

 abstract class Monkey1 extends Animal1{     //if child inherits any abstracted method then we need to used abstract keyword before the class name
	
	public void eat() {
           System.out.println("Monkey steals and eat");
	}
	
//	public void running() {
//		System.out.println("Monkey is running after stealing");
//	}
		public void landing() {
		    	 System.out.println("Monkey is landing");
		     }
	
}


class Forest1{
	public void permit(Animal1 animal) {
		animal.eat();
		animal.running();
	}
}

public class LaunchAbstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Tiger1 t  = new Tiger1();
//         Monkey1 m = new Monkey1();
         Forest1 f = new Forest1();
         
//          f.permit(m);
          f.permit(t);          //Run time polymorphism
         
	}

}