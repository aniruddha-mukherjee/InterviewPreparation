package com.Preparation.Code.Design.Tagging.Exceptions;

import java.util.UUID;

public class TagNotFoundException extends TagServiceException {
    public TagNotFoundException(UUID id) { super("Tag not found: " + id); }
    public TagNotFoundException(String slug) { super("Tag not found: " + slug); }
}
