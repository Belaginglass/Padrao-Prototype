package sorveteria.prototype;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SorveteTest {

    @Test
    void testClone() throws CloneNotSupportedException {
        FichaTecnica ficha = new FichaTecnica("Integral", 250);
        Sorvete sorveteOriginal = new Sorvete("Baunilha", "Massa", ficha);

        Sorvete sorveteClone = sorveteOriginal.clone();

        sorveteClone.setSabor("Baunilha Diet");
        sorveteClone.getFichaTecnica().setTipoLeite("Desnatado");
        sorveteClone.getFichaTecnica().setCalorias(150);

        assertEquals("Sorvete{sabor='Baunilha', tipo='Massa', fichaTecnica=FichaTecnica{tipoLeite='Integral', calorias=250}}", sorveteOriginal.toString());

        assertEquals("Sorvete{sabor='Baunilha Diet', tipo='Massa', fichaTecnica=FichaTecnica{tipoLeite='Desnatado', calorias=150}}", sorveteClone.toString());
    }
}