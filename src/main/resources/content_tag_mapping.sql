CREATE TABLE content_tag_mapping {
    content_table TEXT NOT NULL,
    content_id TEXT NOT NULL,
    tag_id UUID REFERENCES tag(id),
    PRIMARY KEY (content_table, content_id, tag_id)
    --standard fields: created_by, created_at, updated_by, updated_at
}