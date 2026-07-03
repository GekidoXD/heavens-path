package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Constitution;
import util.DBConnection;
import util.WeightedRandom;

public class ConstitutionDAO {

    public List<Constitution> findAll() {

        List<Constitution> list = new ArrayList<>();

        String sql = "SELECT * FROM constitutions";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Constitution constitution = new Constitution();

                constitution.setConstitutionId(rs.getInt("constitution_id"));
                constitution.setCode(rs.getString("code"));
                constitution.setName(rs.getString("name"));
                constitution.setRarityId(rs.getInt("rarity_id"));
                constitution.setWeight(rs.getInt("weight"));
                constitution.setDescription(rs.getString("description"));

                list.add(constitution);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Constitution findById(int constitutionId) {

        String sql = "SELECT * FROM constitutions WHERE constitution_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, constitutionId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Constitution constitution = new Constitution();

                constitution.setConstitutionId(rs.getInt("constitution_id"));
                constitution.setCode(rs.getString("code"));
                constitution.setName(rs.getString("name"));
                constitution.setRarityId(rs.getInt("rarity_id"));
                constitution.setWeight(rs.getInt("weight"));
                constitution.setDescription(rs.getString("description"));

                return constitution;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public Constitution getRandomConstitution() {

        List<Constitution> all = findAll();

        return WeightedRandom.pick(all);
    }

}