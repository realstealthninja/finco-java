/**
 * A Singleton to manage access to the the HikariCP connection pool. 
 * This class also manages the initialisation of the database.
 * @author stealthninja
 * @license GPLv3
 */
package site.stealthy.finco;


import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javafx.application.Platform;

class DataSource {
	private static DataSource instance;
	private final HikariDataSource source;
	private final Logger logger = LoggerFactory.getLogger(DataSource.class);;
	private DataSource() {
		HikariConfig poolConfig = new HikariConfig();
		poolConfig.setJdbcUrl("jdbc:sqlite:sample.db");
		
		this.source = new HikariDataSource(poolConfig);
		
		try (Connection conn = source.getConnection()) {
			logger.trace("Initialising Database");
			String sql = new String(DataSource.class.getResourceAsStream("schema.sql").readAllBytes());
			
			PreparedStatement statement = conn.prepareStatement(sql);
			statement.execute();
			logger.info("Database initialised");
			
		} catch (SQLException error) {
	        logger.error(error.getLocalizedMessage());
	        close();
	        Platform.exit();
		} catch (IOException error) {
			logger.error(error.getLocalizedMessage());
			close();
			Platform.exit();
		}
	}
	
	/**
	 * Retrieve an instance of the singleton.
	 * @return an instance containing a HikariCP DataSource.
	 */
	static DataSource getInstance() {
		if (instance == null) {
			instance = new DataSource();
		}
		
		return instance;
	}
	
	/**
	 * Retrieves a database connection from the HikariCP connection pool.
	 * @return A connection to the database
	 * @throws SQLException
	 */
	public Connection getConnection() throws SQLException {
		return this.source.getConnection();
	}
	
	
	/**
	 * Closes the connection pool.
	 */
	public void close() {
		this.source.close();
	}
}
