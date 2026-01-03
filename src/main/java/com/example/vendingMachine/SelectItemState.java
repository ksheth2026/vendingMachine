package com.example.vendingMachine;

/**
 * @author kushalsheth
 * @since 03/01/26
 */
public class SelectItemState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine vendingMachine, int coin) {
        System.out.println("Cannot insert coin in SelectItemState");
    }

    @Override
    public void selectItem(VendingMachine vendingMachine) {
        System.out.println("Cannot select item in SelectItemState");
    }

    @Override
    public void dispense(VendingMachine vendingMachine) {
        vendingMachine.setCurrentState(vendingMachine.getNoCoinState());
    }
}
