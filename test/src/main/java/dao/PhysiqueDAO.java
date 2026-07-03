package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Physique;
import util.DBConnection;
import util.WeightedRandom;

public class PhysiqueDAO {

    public List<Physique> findAll() {

        List<Physique> list = new ArrayList<>();

        String sql = "SELECT * FROM physiques";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Physique physique = new Physique();

                physique.setPhysiqueId(rs.getInt("physique_id"));
                physique.setCode(rs.getString("code"));
                physique.setName(rs.getString("name"));
                physique.setRarityId(rs.getInt("rarity_id"));
                physique.setWeight(rs.getInt("weight"));
                physique.setDescription(rs.getString("description"));

                list.add(physique);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Physique findById(int physiqueId) {

        String sql = "SELECT * FROM physiques WHERE physique_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, physiqueId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Physique physique = new Physique();

                physique.setPhysiqueId(rs.getInt("physique_id"));
                physique.setCode(rs.getString("code"));
                physique.setName(rs.getString("name"));
                physique.setRarityId(rs.getInt("rarity_id"));
                physique.setWeight(rs.getInt("weight"));
                physique.setDescription(rs.getString("description"));

                return physique;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public Physique getRandomPhysique() {

        List<Physique> all = findAll();

        return WeightedRandom.pick(all);
    }

}