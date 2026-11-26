package com.tcoded.lightlibs.bukkitversion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MCVersionTest {

    @Test
    void fromMcVersion_standard() {
        assertEquals(MCVersion.v1_20_4, MCVersion.fromMcVersion("1.20.4"));
        assertEquals(MCVersion.v1_21_3, MCVersion.fromMcVersion("1.21.3"));
        assertEquals(MCVersion.v26_1_2, MCVersion.fromMcVersion("26.1.2"));
        assertEquals(MCVersion.v26_2, MCVersion.fromMcVersion("26.2"));
        assertEquals(MCVersion.v26_3, MCVersion.fromMcVersion("26.3"));
    }

    @Test
    void fromMcVersion_unknown_returnsNull() {
        assertNull(MCVersion.fromMcVersion("99.0.0"));
    }

    @Test
    void fromMcVersion_null_throws() {
        assertThrows(NullPointerException.class, () -> MCVersion.fromMcVersion(null));
    }

    @Test
    void fromServerVersion_modernPaper() {
        assertEquals(MCVersion.v1_21_1, MCVersion.fromServerVersion("1.21.1-98-master@9b1ee0d"));
        assertEquals(MCVersion.v1_20_4, MCVersion.fromServerVersion("1.20.4-123-master@abc1234"));
        assertEquals(MCVersion.v26_1_2, MCVersion.fromServerVersion("26.1.2-5-d61d8df"));
        assertEquals(MCVersion.v26_2, MCVersion.fromServerVersion("26.2-30-dev/26.2@43f4dcd"));
        assertEquals(MCVersion.v26_3, MCVersion.fromServerVersion("26.3-12-dev/26.3@1a2b3c4"));
    }

    @Test
    void fromServerVersion_legacyPaper() {
        assertEquals(MCVersion.v1_20_4, MCVersion.fromServerVersion("git-Paper-496 (MC: 1.20.4)"));
    }

    @Test
    void fromServerVersion_legacySpigot() {
        assertEquals(MCVersion.v1_21_3, MCVersion.fromServerVersion("4352-Spigot-5eb8a94-55141ae (MC: 1.21.3)"));
    }

    @Test
    void fromServerVersion_legacyNewVersionScheme() {
        assertEquals(MCVersion.v26_1_2, MCVersion.fromServerVersion("some-build-123 (MC: 26.1.2)"));
        assertEquals(MCVersion.v26_2, MCVersion.fromServerVersion("26.2-30-dev/26.2@43f4dcd (MC: 26.2)"));
    }

    @Test
    void fromServerVersion_unknown_returnsNull() {
        assertNull(MCVersion.fromServerVersion("git-Paper-496 (MC: 99.0.0)"));
    }

    @Test
    void fromServerVersion_null_throws() {
        assertThrows(NullPointerException.class, () -> MCVersion.fromServerVersion(null));
    }

    @Test
    void mc26_2_mapsToBukkitV26R4() {
        assertEquals(BukkitVersion.v26_R4, MCVersion.v26_2.toBukkitVersion());
    }

    @Test
    void mc26_3_mapsToBukkitV26R5() {
        assertEquals(BukkitVersion.v26_R5, MCVersion.v26_3.toBukkitVersion());
        assertEquals(BukkitVersion.v26_R5, BukkitVersion.getLatest());
    }
}
