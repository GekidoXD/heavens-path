package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Bloodline;
import util.DBConnection;

public class BloodlineDAO {

    public List<Bloodline> getAllBloodlines() {

        List<Bloodline> list = new ArrayList<>();

        String sql = "SELECT * FROM bloodlines";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Bloodline bloodline = new Bloodline();

                bloodline.setBloodlineId(rs.getInt("bloodline_id"));
                bloodline.setCode(rs.getString("code"));
                bloodline.setName(rs.getString("name"));
                bloodline.setRarityId(rs.getInt("rarity_id"));
                bloodline.setWeight(rs.getInt("weight"));
                bloodline.setDescription(rs.getString("description"));

                list.add(bloodline);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Bloodline findById(int bloodlineId) {

        String sql = "SELECT * FROM bloodlines WHERE bloodline_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, bloodlineId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Bloodline bloodline = new Bloodline();

                bloodline.setBloodlineId(rs.getInt("bloodline_id"));
                bloodline.setCode(rs.getString("code"));
                bloodline.setName(rs.getString("name"));
                bloodline.setRarityId(rs.getInt("rarity_id"));
                bloodline.setWeight(rs.getInt("weight"));
                bloodline.setDescription(rs.getString("description"));

                return bloodline;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

}