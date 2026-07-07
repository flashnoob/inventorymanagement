package com.sachin.InventorySystem.exception;


public class DuplicateResourceException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 6474776153837603790L;

	public DuplicateResourceException(String message) {
        super(message);
    }
}