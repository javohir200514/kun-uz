
package dasturlash.uz.service;


import dasturlash.uz.util.RandomUtil;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailSenderService {
    @Value("${spring.mail.username}")
    private String fromAccount;
    @Autowired
    private JavaMailSender javaMailSender;
    @Autowired
    private SmsHistoryService smsHistoryService;

    public void sendRegistrationEmail(String toAccount) {
        Integer smsCode = RandomUtil.fiveDigit();
        String body = "dasturlash.uz partali - ro'yhatdan o'tish uchun tasdiqlash kodi: " + smsCode; // test message
        // ...
        smsHistoryService.save(toAccount, body, String.valueOf(smsCode));
        // ...
        sendSimpleMessage(toAccount, "Complete registration", body);
    }


    public String sendSimpleMessage(String toAccount, String subject, String text) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setFrom(fromAccount);
        msg.setTo(toAccount);
        msg.setSubject(subject);
        msg.setText(text);
        javaMailSender.send(msg);

        return "Mail was send";
    }

    public String sendMimeMessage(String toAccount, String subject, String text) {
        MimeMessage msg = javaMailSender.createMimeMessage();
        try {
            msg.setFrom(fromAccount);

            MimeMessageHelper helper = new MimeMessageHelper(msg, true);
            helper.setTo(toAccount);
            helper.setSubject(subject);
            helper.setText(text, true);
            javaMailSender.send(msg);

        } catch (MessagingException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        return "Mail was send";
    }

    public void sendRegistrationEmail2(String toAccount, String name) {
        Integer smsCode = RandomUtil.fiveDigit();

        String body = """
        <html>
        <head>
            <style>
                body {
                    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                    background-color: #f4f6f8;
                    padding: 30px;
                }
                .container {
                    background-color: #ffffff;
                    border-radius: 12px;
                    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                    max-width: 480px;
                    margin: auto;
                    padding: 25px;
                    text-align: center;
                }
                h2 {
                    color: #2b2b2b;
                }
                p {
                    color: #555;
                    font-size: 16px;
                }
                .code {
                    background-color: #007bff;
                    color: white;
                    font-size: 24px;
                    font-weight: bold;
                    padding: 12px 25px;
                    border-radius: 8px;
                    display: inline-block;
                    margin: 20px 0;
                    letter-spacing: 3px;
                }
                footer {
                    font-size: 13px;
                    color: #888;
                    margin-top: 25px;
                }
            </style>
        </head>
        <body>
            <div class="container">
                <h2>Assalomu alaykum, %s!</h2>
                <p>Ro‘yxatdan o‘tishni yakunlash uchun quyidagi tasdiqlash kodini kiriting:</p>
                <div class="code">%s</div>
                <p>Bu kod 5 daqiqa davomida amal qiladi.</p>
                <footer>
                    © 2025 Sizning Loyihangiz. Barcha huquqlar himoyalangan.
                </footer>
            </div>
        </body>
        </html>
        """.formatted(name, smsCode);

        smsHistoryService.save(toAccount, body, String.valueOf(smsCode));
        sendMimeMessage(toAccount, "Tasdiqlash kodi", body);
    }




}
