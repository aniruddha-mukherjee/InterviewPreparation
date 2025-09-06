package com.Preparation.DSAlgo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PopularityServiceTest {

    @Test
    void testOneContent() {
        PopularityService service = new PopularityService();
        service.increase("video1");
        assertEquals("video1", service.getMostPopular());
    }

    @Test
    void testIncreaseAndMostPopular() {
        PopularityService service = new PopularityService();

        service.increase("video1");
        service.increase("photo1");
        service.increase("video1");  // video1 = 2
        service.increase("post1");

        assertEquals("video1", service.getMostPopular());
    }

    @Test
    void testDecreaseAffectsPopularity() {
        PopularityService service = new PopularityService();

        service.increase("video1");
        service.increase("video1"); // video1 = 2
        service.increase("photo1"); // photo1 = 1

        assertEquals("video1", service.getMostPopular());

        service.decrease("video1"); // video1 = 1

        // Now either video1 or photo1 could be returned
        String mostPopular = service.getMostPopular();
        assertTrue(mostPopular.equals("video1") || mostPopular.equals("photo1"));
    }

    @Test
    void testPopularityShift() {
        PopularityService service = new PopularityService();

        service.increase("video1");
        service.increase("photo1");
        service.increase("photo1");
        service.increase("photo1"); // photo1 = 3

        assertEquals("photo1", service.getMostPopular());
    }

    @Test
    void testDecreaseToZeroRemovesContent() {
        PopularityService service = new PopularityService();

        service.increase("post1");
        service.decrease("post1"); // count = 0, should remove

        assertEquals("",service.getMostPopular());
    }
}

