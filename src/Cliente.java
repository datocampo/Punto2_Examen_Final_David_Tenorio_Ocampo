import java.math.BigDecimal;


class Cliente extends Persona {
    private BigDecimal montoCompra;

    public Cliente(String id, String nombre, BigDecimal montoCompra) {
        super(id, nombre);
        this.montoCompra = montoCompra;
    }

    public BigDecimal getMontoCompra() {
        return montoCompra;
    }

    public void setMontoCompra(BigDecimal montoCompra) {
        this.montoCompra = montoCompra;
    }
}


