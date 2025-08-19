public class MonedaClase {
    private String origenMoneda;
    private String monedaConvertida;
    private String rangoConversion;
    private String valorInicial;
    private String valorConvertido;

    public MonedaClase(Moneda moneda, double valorInicial){
        this.origenMoneda = moneda.base_code();
        this.monedaConvertida = moneda.target_code();
        this.rangoConversion = String.valueOf(moneda.conversion_rate());
        this.valorInicial = String.valueOf(valorInicial);
        this.valorConvertido = String.valueOf(moneda.conversion_result());
    }

    public String getOrigenMoneda() {
        return origenMoneda;
    }

    public String getMonedaConvertida() {
        return monedaConvertida;
    }

    public String getRangoConversion() {
        return rangoConversion;
    }

    public String getValorInicial() {
        return valorInicial;
    }

    public String getValorConvertido() {
        return valorConvertido;
    }

    @Override
    public String toString(){
        return "El valor " + this.getValorInicial() + " [" + this.origenMoneda + "] corresponde al valor final de =>>" +
                " " + this.getValorConvertido() + "[" + this.monedaConvertida+"]";
    }
}
