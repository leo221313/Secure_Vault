package securevaultservidor.pojo;

import java.util.Date;

public class Orden {
    private int idOrden;
    private int monto;
    private String beneficiario;
    private String descripcion;
    private String rutaDeDocumento;
    private String estado;
    private Date fecha;
    
    public Orden(){
        
    }
    
    public Orden(int idOrden, int monto, String beneficiario, String descripcion, String rutaDeDocumento, String estado, Date fecha) {
        this.idOrden = idOrden;
        this.monto = monto;
        this.beneficiario = beneficiario;
        this.descripcion = descripcion;
        this.rutaDeDocumento = rutaDeDocumento;
        this.estado = estado;
        this.fecha = fecha;
    }
    

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public int getMonto() {
        return monto;
    }

    public void setMonto(int monto) {
        this.monto = monto;
    }

    public String getBeneficiario() {
        return beneficiario;
    }

    public void setBeneficiario(String beneficiario) {
        this.beneficiario = beneficiario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getRutaDeDocumento() {
        return rutaDeDocumento;
    }

    public void setRutaDeDocumento(String rutaDeDocumento) {
        this.rutaDeDocumento = rutaDeDocumento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    
    
}
