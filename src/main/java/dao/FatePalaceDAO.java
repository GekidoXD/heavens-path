package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.FatePalace;
import util.DBConnection;
import util.WeightedRandom;

public class FatePalaceDAO {

    public List<FatePalace> findAll() {

        List<FatePalace> list = new ArrayList<>();

        String sql = "SELECT * FROM fate_palaces";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                FatePalace fatePalace = new FatePalace();

                fatePalace.setFatePalaceId(rs.getInt("fate_palace_id"));
                fatePalace.setCode(rs.getString("code"));
                fatePalace.setName(rs.getString("name"));
                fatePalace.setRarityId(rs.getInt("rarity_id"));
                fatePalace.setWeight(rs.getInt("weight"));
                fatePalace.setDescription(rs.getString("description"));

                list.add(fatePalace);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public FatePalace findById(int fatePalaceId) {

        String sql = "SELECT * FROM fate_palaces WHERE fate_palace_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, fatePalaceId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                FatePalace fatePalace = new FatePalace();

                fatePalace.setFatePalaceId(rs.getInt("fate_palace_id"));
                fatePalace.setCode(rs.getString("code"));
                fatePalace.setName(rs.getString("name"));
                fatePalace.setRarityId(rs.getInt("rarity_id"));
                fatePalace.setWeight(rs.getInt("weight"));
                fatePalace.setDescription(rs.getString("description"));

                return fatePalace;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public FatePalace getRandomFatePalace() {

        List<FatePalace> all = findAll();

        return WeightedRandom.pick(all);
    }

}