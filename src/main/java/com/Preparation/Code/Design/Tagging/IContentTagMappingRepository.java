package com.Preparation.Code.Design.Tagging;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface IContentTagMappingRepository {

    void save(ContentTagMapping contentTagMapping);
    Set<UUID> findByContent(ContentRef contentRef);
    Set<ContentRef> findByTagId(UUID tag);

}
