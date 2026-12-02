package hexlet.code.service;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Optional;

public final class UrlService {
    private UrlService() {
    }

    public static boolean isValid(String input) {
        return normalize(input).isPresent();
    }

    public static Optional<String> normalize(String input) {
        return parse(input).map(UrlService::toNormalized);
    }

    private static Optional<URI> parse(String input) {
        if (input == null || input.isBlank()) {
            return Optional.empty();
        }
        try {
            return Optional.of(new URI(input.trim()));
        } catch (URISyntaxException e) {
            return Optional.empty();
        }
    }

    private static String toNormalized(URI uri) {
        var scheme = uri.getScheme();
        if (scheme == null || !(scheme.equals("http") || scheme.equals("https"))) {
            return null;
        }
        var host = uri.getHost();
        if (host == null || host.isBlank()) {
            return null;
        }
        var port = uri.getPort();
        return port == -1
                ? scheme + "://" + host
                : scheme + "://" + host + ":" + port;
    }
}
