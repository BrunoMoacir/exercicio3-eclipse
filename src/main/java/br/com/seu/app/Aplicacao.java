package br.com.seu.app;

import br.com.seu.service.CarroService;
import com.google.gson.Gson;

import static spark.Spark.*;

public class Aplicacao {
    public static void main(String[] args) {
        port(6789); 
        staticFiles.location("/public");

        CarroService service = new CarroService();
        Gson gson = new Gson();

        post("/carro", (req, res) -> service.add(req, res));

        get("/carro", (req, res) -> service.get(req, res));

        post("/carro/update", (req, res) -> service.update(req, res));

        post("/carro/delete", (req, res) -> service.remove(req, res));

        get("/carro/todos", (req, res) -> {
            res.type("application/json");
            return service.get(req, res); 
        });
    }
}
