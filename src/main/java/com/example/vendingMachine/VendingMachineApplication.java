package com.example.vendingMachine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VendingMachineApplication {

	public static void main(String[] args) {
		VendingMachine vendingMachine = new VendingMachine(0, 2);
		vendingMachine.getCurrentState().dispense(vendingMachine);

		vendingMachine.getCurrentState().insertCoin(vendingMachine, 10);
		System.out.println(vendingMachine.getCurrentState());

		vendingMachine.getCurrentState().dispense(vendingMachine);

		vendingMachine.getCurrentState().selectItem(vendingMachine);
		System.out.println(vendingMachine.getCurrentState());

		vendingMachine.getCurrentState().dispense(vendingMachine);
	}

}
