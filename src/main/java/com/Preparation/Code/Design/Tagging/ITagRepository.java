package com.Preparation.Code.Design.Tagging;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ITagRepository {
    void save(Tag tag);
    Optional<Tag> findById(UUID uuid);

    Optional<Tag> findBySlug(String slug);

    List<Tag> findChildren(Tag tag);

    List<Tag> findParents(Tag tag);

    void remove(Tag tag);

    List<Tag> search(String query, int limit);
}
