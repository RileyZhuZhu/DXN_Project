

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;

/**
 * MongoDB 连接测试类
 * 使用 Spring Boot 测试框架来测试 MongoDB 连接
 */
@SpringBootTest
public class MongoDBConnectionTest {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    public void testMongoDBConnection() {
        try {
            // 测试连接
            System.out.println("测试 MongoDB 连接...");
            System.out.println("MongoTemplate: " + mongoTemplate);
            
            // 测试数据库操作
            boolean result = mongoTemplate.getDb().runCommand(new org.bson.Document("ping", 1)).containsKey("ok");
            System.out.println("连接测试结果: " + result);
            
            if (result) {
                System.out.println("MongoDB 连接成功!");
            } else {
                System.out.println("MongoDB 连接失败!");
            }
        } catch (Exception e) {
            System.err.println("连接测试失败:");
            e.printStackTrace();
        }
    }

    public void setMongoTemplate(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public MongoTemplate getMongoTemplate() {
        return mongoTemplate;
    }
}
