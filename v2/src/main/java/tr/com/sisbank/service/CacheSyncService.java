package tr.com.sisbank.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tr.com.sisbank.model.BankAccount;
import tr.com.sisbank.model.Customer;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class CacheSyncService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;
    private static final String ACCOUNT_CACHE_PREFIX = "account:";

    @KafkaListener(topics = "dbserver.sisbank_v2.bank_accounts", groupId = "sisbank-v2-group")
    public void syncAccountCache(String message) {
        log.info("CDC Event received (Account): {}", message);
        syncEntity(message, BankAccount.class, ACCOUNT_CACHE_PREFIX, "account_number", (account) -> ((BankAccount)account).getAccountNumber());
    }

    @KafkaListener(topics = "dbserver.sisbank_v2.customers", groupId = "sisbank-v2-group")
    public void syncCustomerCache(String message) {
        log.info("CDC Event received (Customer): {}", message);
        syncEntity(message, Customer.class, "customer:", "id", (customer) -> ((Customer)customer).getId().toString());
    }

    private <T> void syncEntity(String message, Class<T> clazz, String prefix, String idFieldName, java.util.function.Function<T, String> idExtractor) {
        try {
            JsonNode root = objectMapper.readTree(message);
            JsonNode payload = root.has("payload") ? root.get("payload") : root;
            
            if (payload == null || !payload.has("op")) return;

            String op = payload.get("op").asText();
            
            if ("d".equals(op)) {
                JsonNode before = payload.get("before");
                if (before != null && before.has(idFieldName)) {
                    String id = before.get(idFieldName).asText();
                    redisTemplate.delete(prefix + id);
                    log.info("Entity {} removed from cache: {}", clazz.getSimpleName(), id);
                }
            } else if ("c".equals(op) || "u".equals(op) || "r".equals(op)) {
                JsonNode after = payload.get("after");
                if (after != null) {
                    T entity = objectMapper.treeToValue(after, clazz);
                    String id = idExtractor.apply(entity);
                    redisTemplate.opsForValue().set(prefix + id, entity, 1, TimeUnit.HOURS);
                    log.info("Entity {} cache updated: {}", clazz.getSimpleName(), id);
                }
            }
        } catch (Exception e) {
            log.error("Error syncing {}: ", clazz.getSimpleName(), e);
        }
    }
}
