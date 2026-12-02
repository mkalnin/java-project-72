package hexlet.code.service;

import hexlet.code.model.UrlCheck;
import org.jsoup.Jsoup;

public final class PageParser {
    private PageParser() {
    }

    public static UrlCheck parse(Long urlId, int statusCode, String html) {
        var document = Jsoup.parse(html);
        var title = document.title();
        var h1Element = document.selectFirst("h1");
        var h1 = h1Element == null ? null : h1Element.text();
        var descriptionElement = document.selectFirst("meta[name=description]");
        var description = descriptionElement == null ? null : descriptionElement.attr("content");
        return new UrlCheck(urlId, statusCode, title, h1, description);
    }
}
