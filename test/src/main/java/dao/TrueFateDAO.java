package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.TrueFate;
import util.DBConnection;
import util.WeightedRandom;

public class TrueFateDAO {

    public List<TrueFate> findAll() {

        List<TrueFate> list = new ArrayList<>();

        String sql = "SELECT * FROM true_fates";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                TrueFate trueFate = new TrueFate();

                trueFate.setTrueFateId(rs.getInt("true_fate_id"));
                trueFate.setCode(rs.getString("code"));
                trueFate.setName(rs.getString("name"));
                trueFate.setRarityId(rs.getInt("rarity_id"));
                trueFate.setWeight(rs.getInt("weight"));
                trueFate.setDescription(rs.getString("description"));

                list.add(trueFate);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public TrueFate findById(int trueFateId) {

        String sql = "SELECT * FROM true_fates WHERE true_fate_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, trueFateId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                TrueFate trueFate = new TrueFate();

                trueFate.setTrueFateId(rs.getInt("true_fate_id"));
                trueFate.setCode(rs.getString("code"));
                trueFate.setName(rs.getString("name"));
                trueFate.setRarityId(rs.getInt("rarity_id"));
                trueFate.setWeight(rs.getInt("weight"));
                trueFate.setDescription(rs.getString("description"));

                return trueFate;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public TrueFate getRandomTrueFate() {

        List<TrueFate> all = findAll();

        return WeightedRandom.pick(all);
    }

}