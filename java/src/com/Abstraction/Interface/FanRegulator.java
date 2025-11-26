package com.Abstraction.Interface;

interface Regulator{
	void increaseSpeed();
	void decreaseSpeed();
}
interface Switch{
	void on();
	void off();
}
class Fan implements Regulator, Switch{
	@Override
	public void on() {
		System.out.println("Fan is on");
	}
	@Override
	public void off() {
		System.out.println("Fan is off");
	}
	@Override
	public void increaseSpeed() {
		System.out.println("Speed increased");
	}
	@Override
	public void decreaseSpeed() {
		System.out.println("Speed decreased");
	}
}
public class FanRegulator {
	public static void main(String[] args) {
		Regulator r = new Fan();
		r.increaseSpeed();
		r.decreaseSpeed();
		Fan f = (Fan)r;
		f.on();
		f.off();
		Switch s = new Fan();
		s.on();
		s.off();
		//s.increaseSpeed(); //CTE
		//s.decreaseSpeed(); //CTE
	}
}
