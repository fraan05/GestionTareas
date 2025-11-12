package dao;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.sql.Timestamp;

import model.Tarea;
import conexion.Conexion;

public class TareasDao {

    public List<Tarea> findAll(String filtroEstado) {
        String base = "SELECT id, titulo, descripcion, estado, fecha_creacion FROM tarea";
        String order = " ORDER BY id DESC";
        boolean filtrar = filtroEstado != null && !filtroEstado.equalsIgnoreCase("TODAS");
        String sql = filtrar ? base + " WHERE estado=?" + order : base + order;
        Conexion conexion =new Conexion();

        List<Tarea> out=null;
        
        try (Connection c = conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            if (filtrar) ps.setString(1, filtroEstado);
            
           

            try (ResultSet rs = ps.executeQuery()) {
              out = new ArrayList<>();
                while (rs.next()) {
                    Tarea t = new Tarea();
                    t.setId(rs.getInt("id"));
                    t.setTitulo(rs.getString("titulo"));
                    t.setDescripcion(rs.getString("descripcion"));
                    t.setEstado(rs.getString("estado"));
                    t.setFechaCreacion(rs.getDate("fecha_creacion"));
                    out.add(t);
                }
                return out;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error en findAll", e);
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        return out;
    }
    
    public void count() {
    	
    	
    	
    }

    public void insert(Tarea t) {
        String sql = "INSERT INTO tarea (titulo, descripcion, estado) VALUES (?, ?, 'PENDIENTE')";
        Conexion conexion =new Conexion();
        try (Connection c = conexion.getConexion();
        		
             PreparedStatement ps = c.prepareStatement(sql)) {
        	   c.setAutoCommit(true);

            ps.setString(1, t.getTitulo());
            ps.setString(2, t.getDescripcion());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error en insert", e);
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }

    public boolean marcarCompletada(int id) {
        String sql = "UPDATE tarea SET estado='COMPLETADA' WHERE id=?";
        Conexion conexion =new Conexion();
        try (Connection c =conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            int updated = ps.executeUpdate();
            return updated == 1;
        } catch (SQLException e) {
            throw new RuntimeException("Error en marcarCompletada", e);
        } catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
        return true;
    }
    public boolean marcarPendiente(int id) {
    	String sql = "UPDATE tarea SET estado='PENDIENTE' WHERE id=?";
    	Conexion conexion =new Conexion();
    	try (Connection c =conexion.getConexion();
    			PreparedStatement ps = c.prepareStatement(sql)) {
    		
    		ps.setInt(1, id);
    		int updated = ps.executeUpdate();
    		return updated == 1;
    	} catch (SQLException e) {
    		throw new RuntimeException("Error en marcarPendiente", e);
    	} catch (Exception e1) {
    		// TODO Auto-generated catch block
    		e1.printStackTrace();
    	}
    	
    	return true;
    }
    
public static BigDecimal totalTareas(){
		
		Conexion conexion=new Conexion();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		
		Double total= 0.0;
		
		ArrayList<Tarea> listadoGastos = new ArrayList<Tarea>();
		try {
			con=conexion.getConexion();
			
			String query="select count(*) as TOTAL from tarea";
			
			ps = con.prepareStatement(query);
			
			
			rs = ps.executeQuery();
			
			if(rs.next()) {return rs.getBigDecimal("TOTAL");};
			
			
		} catch (SQLException e) {
			System.out.println("Tratamiento del error");
			System.out.println(e.toString());
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(con!=null)
					con.close();
			}catch (SQLException e) {
				
				e.printStackTrace();
			}
		}	
		
		
		return BigDecimal.ZERO;
		
	}
public static BigDecimal totalTareasCompletadas(){
	
	Conexion conexion=new Conexion();
	Connection con=null;
	PreparedStatement ps=null;
	ResultSet rs=null;
	
	Double total= 0.0;
	
	ArrayList<Tarea> listadoGastos = new ArrayList<Tarea>();
	try {
		con=conexion.getConexion();
		
		String query="select count(*) as TOTAL from tarea where upper(estado) = 'PENDIENTE'";
		
		ps = con.prepareStatement(query);
		
		
		rs = ps.executeQuery();
		
		if(rs.next()) {return rs.getBigDecimal("TOTAL");};
		
		
	} catch (SQLException e) {
		System.out.println("Tratamiento del error");
		System.out.println(e.toString());
		
	} catch (Exception e) {
		e.printStackTrace();
	} finally {
		try {
			if(rs!=null)
				rs.close();
			if(ps!=null)
				ps.close();
			if(con!=null)
				con.close();
		}catch (SQLException e) {
			
			e.printStackTrace();
		}
	}	
	
	
	return BigDecimal.ZERO;
	
}
}

