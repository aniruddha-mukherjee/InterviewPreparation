package com.Preparation.Code.Design.Tagging;

import com.Preparation.Code.Design.Tagging.Exceptions.TagNotFoundException;

import java.util.*;

public class TagService implements  ITagService{
    private final ITagRepository tagRepository;
    private final IContentTagMappingRepository contentTagMappingRepository;

    public TagService(ITagRepository tagRepository, IContentTagMappingRepository contentTagMappingRepository) {
        this.tagRepository = tagRepository;
        this.contentTagMappingRepository = contentTagMappingRepository;
    }

    @Override
    public Tag createTag(String slug, String description, UUID parentTagId) {
        if (!isValid(slug))
            throw new IllegalArgumentException("Invalid Slug");
        if(!isValidParent(parentTagId))
            throw new IllegalArgumentException("Invalid parent");

        Optional<Tag> tagOptional = this.tagRepository.findBySlug(slug);
        if (tagOptional.isPresent())
            return tagOptional.get();

        Tag tag = Tag.create(slug,description,parentTagId);
        this.tagRepository.save(tag);
        return tag;
    }

    private boolean isValid(String slug) {
        if(slug == null || slug.isEmpty()) {
            return true;
        }
        return false;
    }

    private boolean isValidParent(UUID parentTagId) {
        if (parentTagId !=null && !tagRepository.findById(parentTagId).isPresent())
            return false;
        return true;
    }

    @Override
    public Tag createTag(String slug, String description) {
       return createTag(slug,description,null);
    }

    @Override
    public void addTagToContent(ContentRef contentRef, UUID tagId) {
        Tag tag = this.tagRepository.findById(tagId).orElseThrow(() -> new TagNotFoundException(tagId));
        ContentTagMapping contentTagMapping = ContentTagMapping.create(contentRef,tag.getId());
        this.contentTagMappingRepository.save(contentTagMapping);
    }

    @Override
    public List<Tag> getTagsForContent(ContentRef content) {
        Set<UUID> tagIds = this.contentTagMappingRepository.findByContent(content);
        List<Tag> foundTags = new ArrayList<>();
        for(UUID id: tagIds) {
            Optional<Tag> tagOptional =  this.tagRepository.findById(id);
            if(tagOptional.isPresent())
                foundTags.add(tagOptional.get());
        }
        return foundTags;
    }

    @Override
    public List<ContentRef> getContentForTag(UUID tagID) {
        return List.of();
    }

    @Override
    public List<Tag> searchTags(String query, int limit) {
        return List.of();
    }
}
