package cl.duoc.empresa.ubicaciones.scheduler;

import cl.duoc.empresa.ubicaciones.dto.UbicacionDTO;
import cl.duoc.empresa.ubicaciones.kafka.UbicacionProducer;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Random;

@Component
public class UbicacionScheduler {

    private final UbicacionProducer producer;
    private final Random random = new Random();

    public UbicacionScheduler(UbicacionProducer producer) {
        this.producer = producer;
    }

    @Scheduled(fixedRateString = "${empresa.scheduler.fixed-rate-ms}")
    public void generar() {
        UbicacionDTO dto = new UbicacionDTO(
                "BUS-" + (100 + random.nextInt(50)),
                -33.45 + random.nextDouble() * 0.01,
                -70.66 + random.nextDouble() * 0.01,
                Instant.now()
        );
        producer.send(dto);
    }
}
