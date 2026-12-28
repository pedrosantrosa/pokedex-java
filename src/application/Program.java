package application;

import services.PokeApiService;
import entities.base;
import java.util.Locale;
import java.util.Scanner;
import java.net.http.HttpResponse;
import com.google.gson.Gson;

public class Program {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        base product = new base();

        System.out.print("Digite o nome ou o número do pokemon: ");
        product.name = sc.nextLine().trim().toLowerCase(Locale.ROOT);

        PokeApiService service = new PokeApiService();
        HttpResponse<String> response = service.buscar(product.name);

        System.out.println("Status: " + response.statusCode());
        System.out.println(response.body());

        if (response.statusCode() == 200) {
            Gson gson = new Gson();
            base encontrado = gson.fromJson(response.body(), base.class);

            System.out.println("Número: " + encontrado.id);
            System.out.println("Nome: " + encontrado.name);
            System.out.println("Altura: " + encontrado.height / 10.0 + " m");
            System.out.println("Peso: " + encontrado.weight / 10.0 + " kg");
        } else {
            System.out.println("Pokémon não encontrado.");
        }


    }
}
