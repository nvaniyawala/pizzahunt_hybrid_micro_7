/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB31/SingletonEjbClass.java to edit this template
 */
package EJB;

import fish.payara.cloud.connectors.kafka.api.KafkaConnection;
import fish.payara.cloud.connectors.kafka.api.KafkaConnectionFactory;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import org.apache.kafka.clients.producer.ProducerRecord;

/**
 *
 * @author 91800
 */
//@Singleton
//@Startup
public class warmupbean {

  private static final Logger LOGGER = Logger.getLogger(warmupbean.class.getName());

    @Resource(lookup = "java:app/kafka/factory")
    private KafkaConnectionFactory kafka;

    private KafkaConnection con;

    //@PostConstruct
    private void warmUpKafkaProducer() {
       /* try {
            con = kafka.createConnection();
            LOGGER.log(Level.INFO, "Kafka connection initialized successfully during deployment.");

            // Sending warm-up message
            String msg = "warmup message";
            con.send(new ProducerRecord<>("payment-request", "warmup-key", msg));
            LOGGER.log(Level.INFO, "Kafka warm-up message sent successfully during deployment.");

            // Optionally trigger sendMessage
           // sendMessage("Warmup Order JSON", "warmup-correlation-id");

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Kafka warm-up failed: {0}", e.getMessage());
        }*/
    }

    public KafkaConnection getConnection() {
        return con;
    }

   /* public void sendMessage(String orderJson, String correlationId) {
        try {
            con.send(new ProducerRecord<>("payment-request", correlationId, orderJson));
            LOGGER.log(Level.INFO, "Message sent successfully to Kafka with CorrelationId: {0}", correlationId);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to send message to Kafka: {0}", e.getMessage());
        }
    }*/
}
