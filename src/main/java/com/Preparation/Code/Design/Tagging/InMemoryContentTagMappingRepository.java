package com.Preparation.Code.Design.Tagging;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryContentTagMappingRepository implements IContentTagMappingRepository{
    private final Map<ContentRef, Set<UUID>> contentVsTag;
    private final Map<UUID,Set<ContentRef>> tagIdVsContent;

    public InMemoryContentTagMappingRepository(){
        this.contentVsTag = new ConcurrentHashMap<>();
        this.tagIdVsContent = new ConcurrentHashMap<>();
    }

    @Override
    public void save(ContentTagMapping contentTagMapping) {
        ContentRef contentRef = contentTagMapping.getContentRef();
        UUID id =  contentTagMapping.getTagId();
        contentVsTag.putIfAbsent(contentRef, ConcurrentHashMap.newKeySet());
        contentVsTag.get(contentRef).add(id);
        tagIdVsContent.putIfAbsent(id, ConcurrentHashMap.newKeySet());
        tagIdVsContent.get(id).add(contentRef);
    }

    @Override
    public Set<UUID> findByContent(ContentRef contentRef) {
        return this.contentVsTag.getOrDefault(contentRef, Collections.emptySet());

    }

    @Override
    public Set<ContentRef> findByTagId(UUID tagId) {
        return this.tagIdVsContent.getOrDefault(tagId, Collections.emptySet());
    }
}
