package com.Preparation.Code.Design.Tagging;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryTagRepository implements ITagRepository {
    private final Map<UUID, Tag> byID;
    private final Map<String, UUID> slugIndex;

    public InMemoryTagRepository() {
        this.byID = new ConcurrentHashMap<>();
        this.slugIndex = new ConcurrentHashMap<>();
    }

    @Override
    public void save(Tag tag) {
        if (this.byID.containsKey(tag.getId())) throw new IllegalArgumentException("Tag already exists");
        this.byID.put(tag.getId(), tag);
        slugIndex.put(tag.getSlug(), tag.getId());

    }

    @Override
    public Optional<Tag> findById(UUID uuid) {
        return Optional.ofNullable(byID.get(uuid));
    }

    @Override
    public Optional<Tag> findBySlug(String slug) {
        UUID id = slugIndex.get(slug);
        if (id == null) return Optional.empty();
        return findById(id);
    }

    @Override
    public List<Tag> findChildren(Tag tag) {
        return byID.values().stream().filter(t -> t.getParentId() == tag.getParentId()).collect(Collectors.toList());
    }

    @Override
    public List<Tag> findParents(Tag tag) {
        List<Tag> parents = new ArrayList<>();
        Tag current = tag;
        while (current != null && current.getParentId() != null) {
            Tag parent = byID.get(current.getParentId());
            if (parent == null) break;
            parents.add(parent);
            current = parent;
        }
        return parents;
    }

    @Override
    public void remove(Tag tag) {
        this.byID.remove(tag.getId());
        this.slugIndex.remove(tag.getSlug());
    }

    @Override
    public List<Tag> search(String query, int limit) {
        if (query == null || query.isEmpty()) return Collections.emptyList();
        String q = query.toLowerCase(Locale.ROOT);
        return byID.values().stream().filter(t -> {
            return (t.getSlug().contains(q) || (t.getDescription() != null && t.getDescription().contains(q)));
        }).sorted(Comparator.comparing(tag -> tag.getSlug())).limit(limit).collect(Collectors.toList());
    }
}
