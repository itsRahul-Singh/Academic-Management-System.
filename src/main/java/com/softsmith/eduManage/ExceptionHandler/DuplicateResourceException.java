package com.softsmith.eduManage.ExceptionHandler;

public class DuplicateResourceException extends RuntimeException{
	public DuplicateResourceException(String message) {
		super(message);
	}

}
