

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;    
import com.mongodb.client.MongoClients;
import com.mongodb.client.ListCollectionsIterable;
import org.bson.Document;

/**
 * MongoDB连接测试类（使用新API）
 * 用于诊断MongoDB连接问题
 */
public class MongoConnectionTest2 {
    public static void main1(String[] args) {
        MongoClient mongoClient = null;
        try {
            // 测试连接字符串
            String connectionString = "mongodb://root:123456@localhost:27017/literature_db?authSource=admin";
            System.out.println("尝试连接MongoDB: " + connectionString);

            // 创建MongoClient
            mongoClient = MongoClients.create(connectionString);
            System.out.println("MongoClient创建成功");

            // 获取数据库
            MongoDatabase database = mongoClient.getDatabase("literature_db");
            System.out.println("数据库获取成功: " + database.getName());

            // 列出集合
            ListCollectionsIterable<Document> collections = database.listCollections();
            System.out.println("集合列表:");
            for (Document collection : collections) {
                System.out.println("- " + collection.getString("name"));
            }

            // 关闭连接
            mongoClient.close();
            System.out.println("连接关闭成功");

            System.out.println("连接测试成功!");
        } catch (Exception e) {
            System.err.println("连接测试失败:");
            e.printStackTrace();
        } finally {
            if (mongoClient != null) {
                try {
                    mongoClient.close();
                } catch (Exception e) {
                    // 忽略关闭异常
                }
            }
        }
    }
}
