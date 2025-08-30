package com.bbva.TPIntegrador1.config;

import com.bbva.TPIntegrador1.model.Producto;
import com.bbva.TPIntegrador1.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class MongoDataInitializer implements CommandLineRunner {

    private final ProductoRepository productoRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productoRepository.count() == 0) {


                Producto producto1 = new Producto();
                producto1.setDescripcion("Notebook Lenovo 15''");
                producto1.setCatalogo("Electrónica");
                producto1.setPrecio(new BigDecimal("850000.00"));
                producto1.setStock(10);

                Producto producto2 = new Producto();
                producto2.setDescripcion("Mouse Logitech Inalámbrico");
                producto2.setCatalogo("Accesorios");
                producto2.setPrecio(new BigDecimal("15000.00"));
                producto2.setStock(50);

                Producto producto3 = new Producto();
                producto3.setDescripcion("Teclado Mecánico Redragon");
                producto3.setCatalogo("Accesorios");
                producto3.setPrecio(new BigDecimal("35000.00"));
                producto3.setStock(30);

                Producto producto4 = new Producto();
                producto4.setDescripcion("Monitor Samsung 24'' Full HD");
                producto4.setCatalogo("Electrónica");
                producto4.setPrecio(new BigDecimal("120000.00"));
                producto4.setStock(15);


            productoRepository.save(producto1);
            productoRepository.save(producto2);
            productoRepository.save(producto3);
            productoRepository.save(producto4);

        }
    }
}
