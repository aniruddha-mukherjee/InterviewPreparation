package com.Preparation.Code.Design.Tagging.Exceptions;

public class DuplicateSlugException extends TagServiceException {
    public DuplicateSlugException(String slug) { super("Tag slug already exists: " + slug); }
}
