package cl.duoc.empresa.ubicaciones.kafka;

import cl.duoc.empresa.ubicaciones.dto.UbicacionDTO;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class UbicacionProducer {

    private final KafkaTemplate<String, UbicacionDTO> kafkaTemplate;
    private final String topic;

    public UbicacionProducer(KafkaTemplate<String, UbicacionDTO> kafkaTemplate,
                             @Value("${empresa.kafka.topic.ubicaciones}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void send(UbicacionDTO dto) {
        kafkaTemplate.send(topic, dto.getVehicleId(), dto);
    }
}
