package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.DaoHeart;
import util.DBConnection;

public class DaoHeartDAO {

	public List<DaoHeart> getAllDaoHearts() {
	    List<DaoHeart> list = new ArrayList<>();

	    String sql = "SELECT * FROM dao_hearts WHERE active = true";

	    try (
	            Connection conn = DBConnection.getConnection();
	            PreparedStatement ps = conn.prepareStatement(sql);
	    ) {

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            DaoHeart heart = new DaoHeart();

	            heart.setDaoHeartId(rs.getInt("dao_heart_id"));
	            heart.setCode(rs.getString("code"));
	            heart.setName(rs.getString("name"));
	            heart.setRarityId(rs.getInt("rarity_id"));
	            heart.setWeight(rs.getInt("weight"));
	            heart.setBelief(rs.getString("belief"));
	            heart.setDescription(rs.getString("description"));

	            list.add(heart);

	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;

	}

    public DaoHeart findById(int daoHeartId) {

        String sql = "SELECT * FROM dao_hearts WHERE dao_heart_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, daoHeartId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                DaoHeart heart = new DaoHeart();

                heart.setDaoHeartId(rs.getInt("dao_heart_id"));
                heart.setCode(rs.getString("code"));
                heart.setName(rs.getString("name"));
                heart.setRarityId(rs.getInt("rarity_id"));
                heart.setWeight(rs.getInt("weight"));
                heart.setBelief(rs.getString("belief"));
                heart.setDescription(rs.getString("description"));

                return heart;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

}