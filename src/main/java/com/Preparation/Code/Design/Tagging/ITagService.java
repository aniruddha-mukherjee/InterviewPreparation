package com.Preparation.Code.Design.Tagging;

import java.util.List;
import java.util.UUID;

public interface ITagService {
    Tag createTag(String slug, String description, UUID parentId);

    Tag createTag(String slug, String description);

    void addTagToContent(ContentRef contentRef, UUID tagId);

    List<Tag> getTagsForContent(ContentRef content);

    List<ContentRef> getContentForTag(UUID tagID);

    List<Tag> searchTags(String query, int limit);
}
