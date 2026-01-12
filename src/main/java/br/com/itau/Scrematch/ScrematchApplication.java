package br.com.itau.Scrematch;

import br.com.itau.Scrematch.Service.ConsumoApi;
import br.com.itau.Scrematch.Service.ConverteDados;
import br.com.itau.Scrematch.model.DadosSerie;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScrematchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScrematchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ConsumoApi consumoApi = new ConsumoApi();
		var json = consumoApi.obterDados("http://www.omdbapi.com/?t=gilmore+girls&apikey=26a3b810");
		System.out.println(json);
		ConverteDados conversor = new ConverteDados();
		DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
		System.out.println(dados);

	}
}
