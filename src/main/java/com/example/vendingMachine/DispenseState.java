package com.example.vendingMachine;

/**
 * @author kushalsheth
 * @since 03/01/26
 */
public class DispenseState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine vendingMachine, int coin) {
        System.out.println("Cannot insert coin in DispenseState");
    }

    @Override
    public void selectItem(VendingMachine vendingMachine) {
        System.out.println("Cannot select item in DispenseState");
    }

    @Override
    public void dispense(VendingMachine vendingMachine) {
        System.out.println("dispensing");
        vendingMachine.setCurrentState(vendingMachine.getNoCoinState());
    }
}
