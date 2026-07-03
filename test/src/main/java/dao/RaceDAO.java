package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Race;
import util.DBConnection;

public class RaceDAO {

	public Race getHumanRace() {

	    String sql = "SELECT * FROM races WHERE code = ?";

	    try (
	        Connection conn = DBConnection.getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql);
	    ) {

	        ps.setString(1, "HUMAN");

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            Race race = new Race();

	            race.setRaceId(rs.getInt("race_id"));
	            race.setCode(rs.getString("code"));
	            race.setName(rs.getString("name"));
	            race.setDescription(rs.getString("description"));

	            return race;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return null;
	}

    public Race findById(int raceId) {

        String sql = "SELECT * FROM races WHERE race_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, raceId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Race race = new Race();

                race.setRaceId(rs.getInt("race_id"));
                race.setCode(rs.getString("code"));
                race.setName(rs.getString("name"));
                race.setDescription(rs.getString("description"));

                return race;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

}