package com.Preparation.Code.Design.Tagging;

import java.util.UUID;

public class Tag {
    private final UUID id;
    private final String slug, description;
    private final UUID parentId;

    public Tag(UUID id, String slug, String description) {
        this(id,  slug, description, null);
    }
    
    public Tag(UUID id, String slug, String description, UUID parentId) {
        this.id = id;
        this.slug = slug;
        this.description = description;
        this.parentId = parentId;
    }

    public UUID getId() {
        return id;
    }


    public String getSlug() {
        return slug;
    }

    public String getDescription() {
        return description;
    }

    public UUID getParentId() {
        return parentId;
    }

    //static factory
    public static Tag create(String slug, String description, UUID parentId) {
        return new Tag(UUID.randomUUID() ,slug, description, parentId);
    }

    //static factory
    public static Tag create(String slug, String description) {
        return new Tag(UUID.randomUUID() ,slug, description);
    }
}
