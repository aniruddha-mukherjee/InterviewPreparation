package com.Preparation.Code.Design.Tagging;

import java.util.Objects;

public class ContentRef {
    private final String contentTable;
    private final String contentId;

    private ContentRef(String contentTable, String contentId) {
        this.contentTable = contentTable;
        this.contentId = contentId;
    }

    //static factory
    public static ContentRef of(String contentTable, String contentId) {
        return new ContentRef(contentTable, contentId);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ContentRef that = (ContentRef) o;
        return Objects.equals(contentTable, that.contentTable) && Objects.equals(contentId, that.contentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(contentTable, contentId);
    }

    public String getContentTable() {
        return contentTable;
    }

    public String getContentId() {
        return contentId;
    }
}
