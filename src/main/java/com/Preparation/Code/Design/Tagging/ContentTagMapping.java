package com.Preparation.Code.Design.Tagging;

import java.util.UUID;

public class ContentTagMapping {
    private final ContentRef contentRef;
    private final UUID tagId;

    public ContentTagMapping(ContentRef contentRef, UUID tagId) {
        this.contentRef = contentRef;
        this.tagId = tagId;
    }

    public ContentRef getContentRef() {
        return contentRef;
    }

    public UUID getTagId() {
        return tagId;
    }

    //static factory
    public static ContentTagMapping create(ContentRef contentRef, UUID tagId) {
        return new ContentTagMapping(contentRef, tagId);
    }
}
