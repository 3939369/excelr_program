package springBoot;

public class SiongleTonClass {

	public static void main(String[] args) {
		for(int i=0;i<10;i++) {
			SingleTon singleton = SingleTon.getInstance();
			System.out.println(singleton);
		}
	
		// TODO Auto-generated method stub

	}

}
