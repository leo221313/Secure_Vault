package securevaultservidor.modelo.repositorio;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import securevaultservidor.modelo.ConexionBD;
import securevaultservidor.pojo.Orden;

public class OrdenesDAO {
    
     public boolean registrarOrden(Orden orden) {
         
        String query = "INSERT INTO Ordenes (idOrden, monto, beneficiario, descripcion, rutaDeDocumento, firma, estado, fecha) values (?,?,?,?,?,?,?,?)";
        
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(query)){
            
            ps.setInt(1,orden.getIdOrden());
            ps.setInt(2, orden.getMonto());
            ps.setString(3, orden.getBeneficiario());
            ps.setString(4, orden.getDescripcion());
            ps.setString(5, orden.getRutaDeDocumento());
            ps.setString(6, orden.getFirma());
            ps.setString(7, orden.getEstado());
            ps.setDate(8, (Date) orden.getFecha());
            
            int affectedRows = ps.executeUpdate();
            
            if(affectedRows > 0){
                return true;
            }
            
        }catch(SQLException e){
            
            e.printStackTrace();
            
        }
        
        return false;
        
     }
     
     public List<Orden> consultarOrdenesPendientes(){
         
         List<Orden> listaDeOrdenes = new ArrayList<>();
         String query = "Select idOrden From ordenes WHERE ordenes.estado = PENDIENTE";
         
         try(Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(query)){
             
             ResultSet rs = ps.executeQuery();
             
             while (rs.next()){
                 
                 Orden orden = new Orden();
                 orden.setIdOrden(rs.getInt("idOrden"));
                 orden.setMonto(rs.getInt("Monto"));
                 orden.setBeneficiario(rs.getString("beneficiario"));
                 
                 listaDeOrdenes.add(orden);
                 
             }
             
         }catch(SQLException e){
             e.printStackTrace();
         }
         
         return listaDeOrdenes;
         
     }
     
     public Orden consultarOrden(int idOrden){
         
         String query = "SELECT * From ordenes WHERE idOrden = ?";
         
         Orden orden = new Orden();
         
         try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(query)){
            
            ResultSet rs = ps.executeQuery();
            
            orden.setIdOrden(rs.getInt("idOrden "));
            orden.setMonto(rs.getInt("monto"));
            orden.setBeneficiario(rs.getString("beneficiario"));
            orden.setDescripcion(rs.getString("descripcion"));
            orden.setEstado(rs.getString("Estado"));
            orden.setFirma(rs.getString("firma"));
            orden.setRutaDeDocumento(rs.getString("rutaDeDocumento"));
            
        }catch(SQLException e){
            
            e.printStackTrace();
            
        }
         
        return orden;
        
     }
     
     public boolean actulizarOrden(String estado, int idOrden){
         
         String query = "UPDATE ordenes SET estado = ? WHERE idOrden = ?";
         
          try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(query)){
            
            ps.setString(1, estado);
            ps.setInt(2, idOrden);
            
            int affectedRows = ps.executeUpdate();
            
            if(affectedRows > 0){
                return true;
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
          
          return false;
          
     }
}
