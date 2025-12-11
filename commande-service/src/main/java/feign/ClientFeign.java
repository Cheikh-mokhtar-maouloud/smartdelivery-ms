package feign;

import com.app.commandeservice.dto.ClientDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "client-service")
public interface ClientFeign {

    @GetMapping("/api/client/{id}")
    ClientDTO getClientById(@PathVariable("id") int id);
}

