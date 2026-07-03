package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Soul;
import util.DBConnection;
import util.WeightedRandom;

public class SoulDAO {

    public List<Soul> findAll() {

        List<Soul> list = new ArrayList<>();

        String sql = "SELECT * FROM souls";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Soul soul = new Soul();

                soul.setSoulId(rs.getInt("soul_id"));
                soul.setCode(rs.getString("code"));
                soul.setName(rs.getString("name"));
                soul.setRarityId(rs.getInt("rarity_id"));
                soul.setWeight(rs.getInt("weight"));
                soul.setDescription(rs.getString("description"));

                list.add(soul);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Soul findById(int soulId) {

        String sql = "SELECT * FROM souls WHERE soul_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, soulId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Soul soul = new Soul();

                soul.setSoulId(rs.getInt("soul_id"));
                soul.setCode(rs.getString("code"));
                soul.setName(rs.getString("name"));
                soul.setRarityId(rs.getInt("rarity_id"));
                soul.setWeight(rs.getInt("weight"));
                soul.setDescription(rs.getString("description"));

                return soul;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public Soul getRandomSoul() {

        List<Soul> allSouls = findAll();

        return WeightedRandom.pick(allSouls);
    }

}