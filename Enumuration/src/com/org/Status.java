package com.org;

public enum Status {
	SUCCESS(200,"operation successfully","A"),
	ERROR(500,"Server error","B"),
	NOT_FOUND(404,"Resources not found","C");
	
	private final int code;
	private final String message;
	private final String title;
	
	private Status(int code , String message,String title) {
		this.code = code;
		this.message = message;
		this.title = title;
	}
	public int getCode() {
		return code;
	}
	public String getMessage() {
		return message;
	}
	public String getTitle() {
		return title;
	}
}
