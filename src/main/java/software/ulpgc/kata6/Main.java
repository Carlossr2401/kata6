package software.ulpgc.kata6;

import io.javalin.Javalin;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Stream;

public class Main {
    static void main() {
        Javalin app = Javalin.create().start(9000);
        app.get("/hello", Main::hello);
        app.get("/factorial", Main::factorial);
        app.get("/movies", Main::movies);
        app.get("/movies/{year}", Main::movies);
    }

    private static void movies(@NotNull Context context) {
        String year = context.pathParamMap().getOrDefault("year", "");
        List<String> genres = context.queryParams("genre");
    }

    private static void factorial(@NotNull Context context) {
        List<Factorial> result = factorial(context.queryParams("n").stream()).toList();
        context.json(result);
    }

    private static Stream<Factorial> factorial(Stream<String> values) {
        return values.map(Main::toInteger).map(Factorial::of);
    }

    private static int toInteger(String s) {
        return Integer.parseInt(s);
    }

    private static void hello(Context context) {
        context.status(200);
        context.result("Hello World");
    }
}
