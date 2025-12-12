package com.example.currconv.service;

import com.example.currconv.model.ConversionHistory;
import com.example.currconv.repository.HistoryRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.Map;
@Service
public class CurrencyService {
    private final HistoryRepository historyRepository;
    private final RestTemplate restTemplate = new RestTemplate();
    private final String apiUrl = "https://api.exchangerate-api.com/v4/latest/";
    
    public CurrencyService(HistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    public List<ConversionHistory> getConversionHistory() {
        return historyRepository.findAll();
    }


  public double convert(String from, String to, double amount) {
        String url = apiUrl + from.toUpperCase();
        
        // DEBUG: Afișăm URL-ul apelat
        System.out.println("Apelare URL: " + url);

        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            
            // DEBUG: Afișăm ce am primit
            System.out.println("Răspuns API: " + response);

            if (response != null && response.containsKey("rates")) {
                Map<String, Double> rates = (Map<String, Double>) response.get("rates");
                
                if (rates.containsKey(to.toUpperCase())) {
                    double rate = rates.get(to.toUpperCase());
                    double result = amount * rate;

                    ConversionHistory history = new ConversionHistory(from, to, amount, result, LocalDateTime.now());
                    historyRepository.save(history);

                    return result;
                } else {
                    System.out.println("Eroare: Moneda " + to + " nu a fost gasita ");
                }
            } else {
                System.out.println("Eroare: Raspunsul nu contine 'rates'.");
            }
        } catch (Exception e) {
            System.out.println("Eroare la apelul extern: " + e.getMessage());
            e.printStackTrace();
        }
        
        throw new RuntimeException("Conversia nu s a putut realiza");
    }
}