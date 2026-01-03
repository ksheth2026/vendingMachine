package com.example.vendingMachine;

/**
 * @author kushalsheth
 * @since 03/01/26
 */
public interface VendingMachineState {
    public void insertCoin(VendingMachine vendingMachine, int coin);
    public void selectItem(VendingMachine vendingMachine);
    public void dispense(VendingMachine vendingMachine);
}
