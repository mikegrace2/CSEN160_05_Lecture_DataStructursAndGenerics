package com.csen160.B_RocketExample;


public class GenerickPlayer {
	public String name;
	public GenericRocket<Long> rightRocket;
	public GenericRocket<Long> leftRocket;
    public GenericRocket<Long> leftRocket2;
    public GenericRocket leftRocket3;
	
	public static void main(String[] args) {
		GenerickPlayer michael=new GenerickPlayer();
		michael.name = "Omar Arnold";
		
		GenericRocket<Long> rocketLeft=new GenericRocket<Long>(11111111111111L);
		michael.leftRocket=rocketLeft;
		
		GenericRocket<Long> rocketRight=new GenericRocket<Long>(22222222222222L);
		michael.rightRocket=rocketRight;
		
		Long val1=michael.leftRocket.getValue();
		Long val2=michael.rightRocket.getValue();

        GenericRocket leftRocket3=new GenericRocket(22222222222222L);
		
		System.out.println(val1.compareTo(val2) > 0 ? "Links" : "Right");
	}
}
