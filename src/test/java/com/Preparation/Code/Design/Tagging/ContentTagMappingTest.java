package com.Preparation.Code.Design.Tagging;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContentTagMappingTest {
    @Test
    public void testBasic() {
        Tag javaTag = Tag.create("java", "Java programming language");

        ContentTagMapping mapping = ContentTagMapping.create(ContentRef.of("incident","sysId1"),javaTag.getId());

        // assertions
        assertEquals("java", javaTag.getSlug());
        assertEquals("Java programming language", javaTag.getDescription());
        assertEquals("incident", mapping.getContentRef().getContentTable());
        assertEquals("sysId1", mapping.getContentRef().getContentId());
        assertEquals(javaTag.getId(), mapping.getTagId());

    }
}
