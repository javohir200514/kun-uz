package dasturlash.uz.service;


import dasturlash.uz.dto.sms.SmsProviderTokenDTO;
import dasturlash.uz.dto.sms.SmsRequestDTO;
import dasturlash.uz.dto.sms.SmsTokenProviderResponse;
import dasturlash.uz.exp.AppBadException;
import dasturlash.uz.util.RandomUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

@Service
public class SmsSenderService {
    @Autowired
    private SmsHistoryService smsHistoryService;


    private static final String smsSendURL = "https://notify.eskiz.uz/api/message/sms/send";

    @Autowired
    private RestTemplate restTemplate;
    @Value("${sms.eskiz.email}")
    private String smsLogin;
    @Value("${sms.eskiz.password}")
    private String smsPassword;
    private static final String loginURL = "https://notify.eskiz.uz/api/auth/login";


    private String getToken() {
        try {
            SmsProviderTokenDTO body = new SmsProviderTokenDTO();
            body.setEmail(smsLogin);
            body.setPassword(smsPassword);

            SmsTokenProviderResponse response = restTemplate.postForObject(loginURL, body, SmsTokenProviderResponse.class);

            if (response != null && response.getData() != null) {
                return response.getData().getToken();
            } else {
                throw new RuntimeException("Token olishda xatolik: javob bo'sh keldi!");
            }

        } catch (HttpClientErrorException e) {
            System.err.println("HTTP xatolik: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            throw new RuntimeException("HTTP xatolik: " + e.getMessage(), e);

        } catch (ResourceAccessException e) {
            System.err.println("Serverga ulanib bo‘lmadi: " + e.getMessage());
            throw new RuntimeException("Serverga ulanib bo‘lmadi", e);

        } catch (Exception e) {
            System.err.println("Token olishda kutilmagan xatolik: " + e.getMessage());
            throw new RuntimeException("Token olishda xatolik", e);
        }
    }


    public void sendRegistrationSMS(String phone) {
        Integer smsCode = RandomUtil.fiveDigit();
        String body = "Bu Eskiz dan test";
        // test message
        // ...
        System.out.println(body);

        new Thread(()->{

            smsHistoryService.save(phone, body, String.valueOf(smsCode));
        }).start();
        // ...
        send(phone, body);
    }


    public void send(String phone, String text) {

        try {
            SmsRequestDTO body = new SmsRequestDTO();
            body.setMobile_phone(phone);
            body.setMessage(text);

            HttpHeaders headers = new HttpHeaders();
            headers.set("Content-Type", "application/json");
            headers.set("Authorization", "Bearer " + getToken());

            RequestEntity<SmsRequestDTO> request = RequestEntity
                    .post(smsSendURL)
                    .headers(headers)
                    .body(body);

            ResponseEntity<String> response = restTemplate.exchange(request, String.class);
            System.out.println(response.getBody());
        }catch (Exception e){
            e.printStackTrace(); // xatoni konsolga to‘liq chiqaradi
            throw new AppBadException("Error sending SMS: " + e.getMessage());
        }
    }




}
