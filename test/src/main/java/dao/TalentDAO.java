package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Talent;
import util.DBConnection;
import util.WeightedRandom;

public class TalentDAO {

    public List<Talent> findAll() {

        List<Talent> list = new ArrayList<>();

        String sql = "SELECT * FROM talents";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Talent talent = new Talent();

                talent.setTalentId(rs.getInt("talents_id"));
                talent.setCode(rs.getString("code"));
                talent.setName(rs.getString("name"));
                talent.setRarityId(rs.getInt("rarity_id"));
                talent.setWeight(rs.getInt("weight"));
                talent.setDescription(rs.getString("description"));

                list.add(talent);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Talent findById(int talentId) {

        String sql = "SELECT * FROM talents WHERE talents_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, talentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Talent talent = new Talent();

                talent.setTalentId(rs.getInt("talents_id"));
                talent.setCode(rs.getString("code"));
                talent.setName(rs.getString("name"));
                talent.setRarityId(rs.getInt("rarity_id"));
                talent.setWeight(rs.getInt("weight"));
                talent.setDescription(rs.getString("description"));

                return talent;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public Talent getRandomTalent() {

        List<Talent> allTalents = findAll();

        return WeightedRandom.pick(allTalents);
    }

}