CREATE TABLE tag_hierarchy {
    parent UUID NOT NULL REFERENCES tags(id),
    child UUID NOT NULL REFERENCES tags(id)
    PRIMARY_KEY (parent, parent)
}