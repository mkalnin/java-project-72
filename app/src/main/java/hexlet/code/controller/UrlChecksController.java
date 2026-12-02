package hexlet.code.controller;

import hexlet.code.repository.UrlCheckRepository;
import hexlet.code.repository.UrlRepository;
import hexlet.code.service.PageParser;
import io.javalin.http.Context;
import kong.unirest.Unirest;

import java.sql.SQLException;

public class UrlChecksController {
    private static final int MAX_TEXT_LENGTH = 200;

    private final UrlRepository urlRepository;
    private final UrlCheckRepository urlCheckRepository;

    public UrlChecksController(UrlRepository urlRepository, UrlCheckRepository urlCheckRepository) {
        this.urlRepository = urlRepository;
        this.urlCheckRepository = urlCheckRepository;
    }

    public void create(Context ctx) throws SQLException {
        var id = ctx.pathParamAsClass("id", Long.class).get();
        var url = urlRepository.findById(id).orElse(null);
        if (url == null) {
            Flash.renderNotFound(ctx);
            return;
        }

        try {
            var response = Unirest.get(url.getName()).asString();
            var statusCode = response.getStatus();
            if (statusCode >= 400) {
                Flash.set(ctx, "Произошла ошибка при проверке", "error");
                ctx.redirect("/urls/" + id);
                return;
            }

            var check = PageParser.parse(id, statusCode, response.getBody());
            urlCheckRepository.save(check);

            Flash.set(ctx, "Страница успешно проверена", "success");
        } catch (Exception e) {
            Flash.set(ctx, "Произошла ошибка при проверке", "error");
        }
        ctx.redirect("/urls/" + id);
    }

    public static String truncate(String value) {
        if (value == null) {
            return "";
        }
        return value.length() > MAX_TEXT_LENGTH
                ? value.substring(0, MAX_TEXT_LENGTH) + "..."
                : value;
    }
}
