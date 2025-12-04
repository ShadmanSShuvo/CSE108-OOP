public class MyMTAObject {
	//
	// TODO: Write appropriate member variable and constructor
	// to store a HeavyCompute implementation
	//
	MDSRHeaveyCompute hc;
	String certificate;
	boolean isCompute;
	Thread t = new Thread();

	

	//
	// TODO: Write appropriate implementation of doCompute()
	// NOTE: This method will be called from multiple threads.
	//
	// You have to first collect a certificate for computation.
	// Ensure that no two threads get the same certificate.
	//
	// Then call compute() with the certificate.
	// Write your code in a way to maximize parallelization.
	//
	public MyMTAObject(MDSRHeaveyCompute hc){
		this.hc = hc;
	}
    public MyMTAObject(String certificate, boolean isCompute) {
        this.certificate = certificate;
        this.isCompute = isCompute;
    }

	synchronized static public void doCompute(){
		System.out.println("computing");

	}

	synchronized public boolean compute(String certificate){

		return true;
	}
}
