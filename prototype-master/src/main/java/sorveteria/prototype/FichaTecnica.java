package sorveteria.prototype;

public class FichaTecnica implements Cloneable {
    private String tipoLeite;
    private int calorias;

    public FichaTecnica(String tipoLeite, int calorias) {
        this.tipoLeite = tipoLeite;
        this.calorias = calorias;
    }

    public String getTipoLeite() {
        return tipoLeite;
    }

    public void setTipoLeite(String tipoLeite) {
        this.tipoLeite = tipoLeite;
    }

    public int getCalorias() {
        return calorias;
    }

    public void setCalorias(int calorias) {
        this.calorias = calorias;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "FichaTecnica{" +
                "tipoLeite='" + tipoLeite + '\'' +
                ", calorias=" + calorias +
                '}';
    }
}