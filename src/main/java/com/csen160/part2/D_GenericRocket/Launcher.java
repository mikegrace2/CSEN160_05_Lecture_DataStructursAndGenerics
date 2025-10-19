package com.csen160.part2.D_GenericRocket;


public class Launcher {
	public static void main(String[] args) {
		GenericRocket<GenericRocket<String>> rocketOfRockets = new GenericRocket<GenericRocket<String>>();
		
		rocketOfRockets.set(new GenericRocket<String>());
		rocketOfRockets.get().set("InnerRocket");
		
		System.out.println(""+rocketOfRockets.get().get());
		
	}
}
