package dasturlash.uz.service;


import dasturlash.uz.entity.SmsHistoryEntity;
import dasturlash.uz.exp.AppBadException;
import dasturlash.uz.repository.SmsHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class SmsHistoryService {
    @Autowired
    private SmsHistoryRepository smsHistoryRepository;

    public void save(String phone, String body, String code) {
        SmsHistoryEntity entity = new SmsHistoryEntity();
        entity.setPhoneNumber(phone);
        entity.setBody(body);
        entity.setCode(code);
        entity.setCreatedDate(LocalDateTime.now());
        smsHistoryRepository.save(entity);
    }

    public SmsHistoryEntity getByPhone(String phone){
        Optional<SmsHistoryEntity> optional = smsHistoryRepository.findTopByPhoneNumberOrderByCreatedDateDesc(phone);
        if (optional.isEmpty()){
            throw new AppBadException("Invalid phone number");
        }
        return optional.get();
    }

    public boolean isSmsSendToPhone(String phone, String code) {
        SmsHistoryEntity smsHistoryEntity = getByPhone(phone);
        Integer attemptCount = smsHistoryRepository.getAttemptCount(phone);
        long secondsBetween = Duration.between(smsHistoryEntity.getCreatedDate(), LocalDateTime.now()).getSeconds();
        if(secondsBetween>120){
            throw new AppBadException("Your code is no longer valid.");
        }

        if(attemptCount>3){
            throw new AppBadException("Invalid code. Remaining attempts:" + Math.max(0, 3));
        }
        // attempt count (3) TODO
        if (!code.equals(smsHistoryEntity.getCode())) {
            return false;
        }

        smsHistoryRepository.deleteById(smsHistoryEntity.getId());


        return true;
    }
}
