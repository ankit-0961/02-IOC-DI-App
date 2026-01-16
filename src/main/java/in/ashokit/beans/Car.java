package in.ashokit.beans;

public class Car {

	private IEngine eng;
	
	
	public void setEng(IEngine eng) {
		System.out.println("SetEng () method called...");
		this.eng=eng;
		
	}
//	public Car  () {
//		System.out.println("Car :: Zero Param-constructor");
//		
//	}
//	 
//	public Car (IEngine eng) {
//		System.out.println("Car:: param- constructor Constructor");
//		this.eng=eng;
//		
//	}
	
	public void drive() {
	int status =eng.start();
	if(status >=1) {
		System.out.println("Journey Started...");
	} else {
		System.out.println("Engine trouble.. ");
	}
	}
}
