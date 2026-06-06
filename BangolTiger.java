package Assignment;

public class BangolTiger extends Tiger {

	public BangolTiger() {
		System.out.println("object created");
	}
	@Override
	public void voice() {
		System.out.println("voice of b tiger");
		
	}
	
	
	
	public int run(int speed) {
		return speed;
	}

}
