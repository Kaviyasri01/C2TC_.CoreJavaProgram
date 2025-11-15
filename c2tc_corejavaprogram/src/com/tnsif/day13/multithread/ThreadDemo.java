package com.tnsif.day13.multithread;

import com.tnsif.day13.multithread.ChilThread;

public class ThreadDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChilThread threadOne = new ChilThread(5, "First"); // creating child thread object
		ChilThread threadTwo = new ChilThread(10, "Second"); // creating child thread object
		System.out.println("Current Thread: " + Thread.currentThread());// returns current thread

		threadOne.start();
		threadTwo.start();
		Thread.currentThread().setName("Parent Thread"); // assign name to thread
		Thread.currentThread().setPriority(Thread.MIN_PRIORITY); // changing priority of the thread
		System.out.println("Current Thread: " + Thread.currentThread());// returns current thread
		try {
			threadOne.join(); // wait current thread until t1 is dead
			threadTwo.join(300); // wait current thread until t2 is dead or time period is over
		} catch (InterruptedException e) {
			System.err.println("Thread interrupted: " + e.getMessage());
		}
		System.out.println("-----------------------End of Main--------------------------");
	}

	}


