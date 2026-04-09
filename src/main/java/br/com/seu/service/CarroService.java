package br.com.seu.service;

import java.util.List;

import com.google.gson.Gson;

import br.com.seu.dao.CarroDAO;
import br.com.seu.model.Carro;
import spark.Request;
import spark.Response;

public class CarroService {
    private final CarroDAO dao;
    private final Gson gson = new Gson();

    public CarroService() {
        dao = new CarroDAO();
    }

    public Object add(Request request, Response response) {
        try {
            String marca = request.queryParams("marca");
            String modelo = request.queryParams("modelo");
            String anoStr = request.queryParams("ano");
            String cor = request.queryParams("cor");
            String precoStr = request.queryParams("preco");
            String placa = request.queryParams("placa");

            Integer ano = (anoStr == null || anoStr.isEmpty()) ? null : Integer.parseInt(anoStr);
            Double preco = (precoStr == null || precoStr.isEmpty()) ? null : Double.parseDouble(precoStr);

            Carro c = new Carro(marca, modelo, ano, cor, preco, placa);
            dao.insert(c);
            response.status(201); 
            return gson.toJson(c);
        } catch (Exception e) {
            e.printStackTrace();
            response.status(500);
            return "Erro: " + e.getMessage();
        }
    }

    public Object get(Request request, Response response) {
        try {
            String idParam = request.queryParams("id");
            if (idParam == null || idParam.isEmpty()) {
                List<Carro> lista = dao.findAll();
                response.type("application/json");
                return gson.toJson(lista);
            } else {
                int id = Integer.parseInt(idParam);
                Carro c = dao.findById(id);
                if (c == null) {
                    response.status(404);
                    return "Not found";
                } else {
                    response.type("application/json");
                    return gson.toJson(c);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.status(500);
            return "Erro: " + e.getMessage();
        }
    }

    public Object update(Request request, Response response) {
        try {
            int id = Integer.parseInt(request.queryParams("id"));
            String marca = request.queryParams("marca");
            String modelo = request.queryParams("modelo");
            Integer ano = parseIntOrNull(request.queryParams("ano"));
            String cor = request.queryParams("cor");
            Double preco = parseDoubleOrNull(request.queryParams("preco"));
            String placa = request.queryParams("placa");

            Carro c = new Carro(id, marca, modelo, ano, cor, preco, placa);
            boolean ok = dao.update(c);
            response.status(ok ? 200 : 404);
            return ok ? "Atualizado" : "Id não encontrado";
        } catch (Exception e) {
            e.printStackTrace();
            response.status(500);
            return "Erro: " + e.getMessage();
        }
    }

    public Object remove(Request request, Response response) {
        try {
            int id = Integer.parseInt(request.queryParams("id"));
            boolean ok = dao.delete(id);
            response.status(ok ? 200 : 404);
            return ok ? "Removido" : "Id não encontrado";
        } catch (Exception e) {
            e.printStackTrace();
            response.status(500);
            return "Erro: " + e.getMessage();
        }
    }

    private Integer parseIntOrNull(String s) {
        if (s == null || s.isEmpty()) return null;
        try { return Integer.parseInt(s); } catch (NumberFormatException e) { return null; }
    }

    private Double parseDoubleOrNull(String s) {
        if (s == null || s.isEmpty()) return null;
        try { return Double.parseDouble(s); } catch (NumberFormatException e) { return null; }
    }
}
