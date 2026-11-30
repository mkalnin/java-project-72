package hexlet.code.controller;

import io.javalin.http.Context;
import io.javalin.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;

public final class Flash {
    private Flash() {
    }

    public static void renderNotFound(Context ctx) {
        ctx.status(HttpStatus.NOT_FOUND);
        var model = new HashMap<String, Object>();
        put(ctx, model);
        ctx.render("errors/404.jte", model);
    }

    public static void set(Context ctx, String message, String type) {
        ctx.sessionAttribute("flash", message);
        ctx.sessionAttribute("flashType", type);
    }

    public static void put(Context ctx, Map<String, Object> model) {
        model.put("flash", ctx.sessionAttribute("flash"));
        model.put("flashType", ctx.sessionAttribute("flashType"));
        ctx.consumeSessionAttribute("flash");
        ctx.consumeSessionAttribute("flashType");
    }
}
