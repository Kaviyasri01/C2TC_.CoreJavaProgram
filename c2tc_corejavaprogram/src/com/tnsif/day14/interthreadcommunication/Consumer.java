package com.tnsif.day14.interthreadcommunication;

import com.tnsif.day14.interthreadcommunication.Q;

public class Consumer extends Thread {
	Q obj; 

	public Consumer(Q obj) {
		this.obj = obj;
		start();
	}

	public void run() {
			while (true) {
			try {
				Thread.sleep(3000);
			} catch (Exception e) {
				System.out.println(e);
			}
			obj.get();
		}
	}
	
	

}
