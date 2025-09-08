CREATE TABLE tag {
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    slug TEXT NOT NULL UNIQUE,
    description TEXT NULL,
    parent_id UUID REFERENCES tags(id) --FK,

    --standard fields: created_by, created_on, updated_by, updated_on

}