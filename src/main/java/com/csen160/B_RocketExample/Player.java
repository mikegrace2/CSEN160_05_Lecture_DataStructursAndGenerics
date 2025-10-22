package com.csen160.B_RocketExample;


public class Player {
	public String name;
	public Rocket rightRocket;
	public Rocket leftRocket;
	
	public static void main(String[] args) {
		Player michael=new Player();
		michael.name = "Omar Arnold";

        Rocket rocketLeft=new Rocket(11111111111111L);
		Rocket rocketLeft2=new Rocket("Test");
		michael.leftRocket=rocketLeft;
		
		Rocket rocketRight=new Rocket(22222222222222L);
		michael.rightRocket=rocketRight;
		
		Long val1=(Long)michael.leftRocket.getValue();
		Long val2=(Long)michael.rightRocket.getValue();
        String val3=(String)rocketLeft2.getValue();
		
		System.out.println(val1.compareTo(val2) > 0 ? "Links" : "Right");
	}
}
