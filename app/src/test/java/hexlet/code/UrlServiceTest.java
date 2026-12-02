package hexlet.code;

import hexlet.code.service.UrlService;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UrlServiceTest {

    @Test
    void testIsValid() {
        assertThat(UrlService.isValid("https://example.com")).isTrue();
        assertThat(UrlService.isValid("http://example.com:8080/path")).isTrue();
        assertThat(UrlService.isValid("ftp://example.com")).isFalse();
        assertThat(UrlService.isValid("not-a-url")).isFalse();
        assertThat(UrlService.isValid("")).isFalse();
        assertThat(UrlService.isValid("   ")).isFalse();
        assertThat(UrlService.isValid(null)).isFalse();
    }

    @Test
    void testNormalize() {
        assertThat(UrlService.normalize("https://example.com/path?query=1"))
                .contains("https://example.com");
        assertThat(UrlService.normalize("  https://example.com:8080/path  "))
                .contains("https://example.com:8080");
        assertThat(UrlService.normalize("ftp://example.com")).isEmpty();
        assertThat(UrlService.normalize("not-a-url")).isEmpty();
        assertThat(UrlService.normalize(null)).isEmpty();
    }
}
