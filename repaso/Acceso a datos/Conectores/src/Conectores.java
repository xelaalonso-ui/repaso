import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conectores {

	private static Connection conexion;

	public static void abrirConexion(String bd, String servidor, String usuario, String password) {
		try {

			try {
				Class.forName("org.mariadb.jdbc.Driver");
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			String url = String.format("jdbc:mariadb://%s:3306/%s", servidor, bd);

			conexion = DriverManager.getConnection(url, usuario, password);
			if (conexion != null && !conexion.isClosed()) {
				System.out.println("Conectado a " + bd + " en " + servidor);
			} else {
				System.out.println("No conectado a " + bd + " en " + servidor);
			}
		} catch (SQLException e) {
			System.out.println("SQLException: " + e.getLocalizedMessage());
			System.out.println("SQLState: " + e.getSQLState());
			System.out.println("Código error: " + e.getErrorCode());
		}
	}

	public static void cerrarConexion() {
		try {
		conexion.close();
		} catch (SQLException e) {
			System.out.println("Error al cerrar la conexión: " + e.getLocalizedMessage());
		}
	}
	public static void insertar(int id,String nombre,String plataforma,double precioAlquiler,double precioVenta,int stockA,int stockV){
		
		try (Statement st=conexion.createStatement()){
			String consulta= "INSERT INTO juegos(id,nombre,plataforma,precioalquiler,precioventa,stockalquiler,stockventa) values('','','','','','','';)";
			int filas=st.executeUpdate(consulta);
			System.out.println("filas insertadas"+filas);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public static void main(String[] args) {
		abrirConexion("adfeb", "localhost", "root", "");
		insertar(10, "paco", "paco", 25.00, 25.00, 5, 6);
		cerrarConexion();
	}

}