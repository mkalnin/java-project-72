package hexlet.code;

import hexlet.code.model.Url;
import hexlet.code.model.UrlCheck;
import hexlet.code.repository.UrlCheckRepository;
import hexlet.code.repository.UrlRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.sql.Timestamp;

import static org.assertj.core.api.Assertions.assertThat;

class UrlCheckRepositoryTest {
    private UrlRepository urlRepository;
    private UrlCheckRepository urlCheckRepository;

    @BeforeEach
    void setUp() throws Exception {
        Database.reset();
        urlRepository = new UrlRepository(Database.getDataSource());
        urlCheckRepository = new UrlCheckRepository(Database.getDataSource());
    }

    private Url createUrl(String name) throws SQLException {
        var url = new Url(name);
        urlRepository.save(url);
        return url;
    }

    @Test
    void testFindLastByUrlId() throws SQLException {
        var url = createUrl("https://example.com");
        urlCheckRepository.save(new UrlCheck(url.getId(), 200, "First", "H1", "Desc"));
        urlCheckRepository.save(new UrlCheck(url.getId(), 404, "Second", "H1", "Desc"));

        var last = urlCheckRepository.findLastByUrlId(url.getId());
        assertThat(last).isPresent();
        assertThat(last.get().getStatusCode()).isEqualTo(404);
        assertThat(last.get().getTitle()).isEqualTo("Second");
    }

    @Test
    void testFindLastByUrlIdEmpty() throws SQLException {
        var url = createUrl("https://example.com");
        assertThat(urlCheckRepository.findLastByUrlId(url.getId())).isEmpty();
    }

    @Test
    void testFindLastChecks() throws SQLException {
        var first = createUrl("https://first.com");
        var second = createUrl("https://second.com");
        urlCheckRepository.save(new UrlCheck(first.getId(), 200, "Old", null, null));
        urlCheckRepository.save(new UrlCheck(first.getId(), 500, "New", null, null));
        urlCheckRepository.save(new UrlCheck(second.getId(), 301, "Only", null, null));

        var lastChecks = urlCheckRepository.findLastChecks();
        assertThat(lastChecks).hasSize(2);
        assertThat(lastChecks.get(first.getId()).getStatusCode()).isEqualTo(500);
        assertThat(lastChecks.get(second.getId()).getStatusCode()).isEqualTo(301);
    }

    @Test
    void testSaveKeepsProvidedCreatedAt() throws SQLException {
        var url = createUrl("https://example.com");
        var createdAt = Timestamp.valueOf("2020-01-01 10:00:00");
        var check = new UrlCheck(url.getId(), 200, "Title", "H1", "Desc");
        check.setCreatedAt(createdAt);

        urlCheckRepository.save(check);

        assertThat(check.getId()).isNotNull();
        assertThat(check.getCreatedAt()).isEqualTo(createdAt);
        var saved = urlCheckRepository.findByUrlId(url.getId()).get(0);
        assertThat(saved.getCreatedAt()).isEqualTo(createdAt);
    }
}
