//Thread using runnable interface:
package com.MultiThreading;

class MyThred implements Runnable{
	@Override 
	public void run() {
		for(int i = 1 ; i<=10; i++) {
			System.out.println("Child thread : " + i);
		}
	}
}
public class Test_02_RunnableInterface {
	public static void main(String[] args) {
		MyThred t = new MyThred();
		//t.start();//CTE
		Thread t1 = new Thread(t);//Understand below...
		t1.start();
	}
}


//Runnable interface is the best interface ?? Do_ask

//Thread class Contains this:

//@FunctionalInterface
//interface Runnable{
//	void run();
//}
//
//class Thread{
//	Runnable r; //Has-A
//	Thread(){};
//	Thread(Runnable r){
//		this.r = r;
//	}
//	p.v.start(){
//		if(r!=null) {
//			r.run();
//		}
//		else run();
//	}
//	p.v.run(){
//		
//	}
//}