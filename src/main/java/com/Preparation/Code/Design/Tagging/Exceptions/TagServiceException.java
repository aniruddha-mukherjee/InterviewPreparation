package com.Preparation.Code.Design.Tagging.Exceptions;

public class TagServiceException extends RuntimeException {
    public TagServiceException(String msg) { super(msg); }
    public TagServiceException(String msg, Throwable cause) { super(msg, cause); }
}
