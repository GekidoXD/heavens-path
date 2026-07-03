package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Realm;
import util.DBConnection;

public class RealmDAO {

    public Realm getStartingRealm() {

        String sql = "SELECT * FROM realms WHERE code = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setString(1, "MORTAL_1");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Realm realm = new Realm();

                realm.setRealmId(rs.getInt("realm_id"));
                realm.setCode(rs.getString("code"));
                realm.setRealmName(rs.getString("realm_name"));
                realm.setStage(rs.getInt("stage"));
                realm.setOrderNumber(rs.getInt("order_number"));
                realm.setDescription(rs.getString("description"));

                return realm;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public Realm findById(int realmId) {

        String sql = "SELECT * FROM realms WHERE realm_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, realmId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Realm realm = new Realm();

                realm.setRealmId(rs.getInt("realm_id"));
                realm.setCode(rs.getString("code"));
                realm.setRealmName(rs.getString("realm_name"));
                realm.setStage(rs.getInt("stage"));
                realm.setOrderNumber(rs.getInt("order_number"));
                realm.setDescription(rs.getString("description"));

                return realm;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Find the next realm by order_number (current + 1).
     * Returns null if already at max realm.
     */
    public Realm findNextRealm(int currentOrderNumber) {

        String sql = "SELECT * FROM realms WHERE order_number = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ) {

            ps.setInt(1, currentOrderNumber + 1);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Realm realm = new Realm();

                realm.setRealmId(rs.getInt("realm_id"));
                realm.setCode(rs.getString("code"));
                realm.setRealmName(rs.getString("realm_name"));
                realm.setStage(rs.getInt("stage"));
                realm.setOrderNumber(rs.getInt("order_number"));
                realm.setDescription(rs.getString("description"));

                return realm;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

}