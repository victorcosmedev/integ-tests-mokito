import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.json.JSONException;
import org.json.JSONObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class PrevisaoTempoTest {

	private static final String PATH_JSON = "src\\test\\resources\\";
	private static JSONObject response_200;
	private static JSONObject response_404;

	private static PrevisaoTempo previsaoTempo;

	@BeforeAll
	public static void setUp() throws IOException {
		try{
			String arquivo = new String(Files.readAllBytes(Paths.get(PATH_JSON+"response_200.json")));
			response_200 = new JSONObject(arquivo);
		} catch(Exception e){
			System.out.println("Arquivo response_200.json não encontrado");
		}

		try{
			String arquivo = new String(Files.readAllBytes(Paths.get(PATH_JSON+"response_404.sjon")));
			response_404 = new JSONObject(arquivo);
		} catch(Exception e){
			System.out.println("Arquivo response_404.json não encontrado");
		}

		previsaoTempo = new PrevisaoTempo();
	}
	
	@Test
	public void testPrevisaoPorCidade() throws JSONException, IOException {
		
		String cidade_teste = "Osasco";
		String pais_teste = "BR";
		
		JSONObject previsao = previsaoTempo.getForecastByCityName(cidade_teste);
		
		String respostaHTTP = previsao.getString("cod");
		assertEquals("200", respostaHTTP);
    	
		String paisAPI = previsao.getJSONObject("city").getString("country");
    	String cidadeAPI = previsao.getJSONObject("city").getString("name");
    	
    	// assertAll agrupa os asserts e verifica todos do grupo, mesmo que algum deles falhe,
    	// que é diferente de simplesmente enfileirar asserts "normais" (que faria o código parar na primeira falha)
    	Assertions.assertAll("Verifica Cidade e País retornados pela API",
    		() -> assertEquals(cidade_teste, cidadeAPI),
    		() -> assertEquals(pais_teste, paisAPI)
    		);
	}
	
	@Test
	public void testPrevisaoPorCoordenadas() throws JSONException, IOException {
		
		String cidade_teste = "São Paulo";
		String pais_teste = "BR";
		double latitude = -23.547500;
		double longitude = -46.636100;
		
		JSONObject previsao = previsaoTempo.getForecastByCoord(latitude, longitude);
		
		String respostaHTTP = previsao.getString("cod");
		assertEquals("200", respostaHTTP);
		
		String paisAPI = previsao.getJSONObject("city").getString("country");
    	String cidadeAPI = previsao.getJSONObject("city").getString("name");
    	double latAPI = previsao.getJSONObject("city").getJSONObject("coord").getDouble("lat");
    	double lonAPI = previsao.getJSONObject("city").getJSONObject("coord").getDouble("lon");
    	
    	// assertAll agrupa os asserts e verifica todos do grupo, mesmo que algum deles falhe,
    	// que é diferente de simplesmente enfileirar asserts "normais" (que faria o código parar na primeira falha)
    	Assertions.assertAll("Verifica local retornado pela API",
    		() -> assertEquals(cidade_teste, cidadeAPI),
    		() -> assertEquals(pais_teste, paisAPI),
    		() -> assertEquals(latitude, latAPI),
    		() -> assertEquals(longitude, lonAPI)
    		);
    	
	}
	
}