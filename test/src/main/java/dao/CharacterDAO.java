package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Character;
import util.DBConnection;

public class CharacterDAO {

    public void insert(Character character) {

        String sql =
            "INSERT INTO characters " +
            "(account_id,\n"
            + " name,\n"
            + " gender,\n"
            + " race_id,\n"
            + " realm_id,\n"
            + " dao_heart_id,\n"
            + " bloodline_id,\n"
            + " soul_id,\n"
            + " talent_id,\n"
            + " constitution_id,\n"
            + " physique_id,\n"
            + " true_fate_id,\n"
            + " fate_palace_id,\n"
            + " dao_comprehension,\n"
            + " life_wheel,\n"
            + " longevity_blood,\n"
            + " blood_energy,\n"
            + " spiritual_sense,\n"
            + " meridians,\n"
            + " destiny,\n"
            + " karma,\n"
            + " battle_experience,\n"
            + " cultivation_exp) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

        	ps.setInt(1, character.getAccountId());
        	ps.setString(2, character.getName());
        	ps.setString(3, character.getGender());

        	ps.setInt(4, character.getRaceId());
        	ps.setInt(5, character.getRealmId());

        	if (character.getDaoHeartId() == null) {
        	    ps.setNull(6, java.sql.Types.INTEGER);
        	} else {
        	    ps.setInt(6, character.getDaoHeartId());
        	}

        	if (character.getBloodlineId() == null) {
        	    ps.setNull(7, java.sql.Types.INTEGER);
        	} else {
        	    ps.setInt(7, character.getBloodlineId());
        	}

        	if (character.getSoulId() == null) {
        	    ps.setNull(8, java.sql.Types.INTEGER);
        	} else {
        	    ps.setInt(8, character.getSoulId());
        	}

        	if (character.getTalentId() == null) {
        	    ps.setNull(9, java.sql.Types.INTEGER);
        	} else {
        	    ps.setInt(9, character.getTalentId());
        	}

        	if (character.getConstitutionId() == null) {
        	    ps.setNull(10, java.sql.Types.INTEGER);
        	} else {
        	    ps.setInt(10, character.getConstitutionId());
        	}

        	if (character.getPhysiqueId() == null) {
        	    ps.setNull(11, java.sql.Types.INTEGER);
        	} else {
        	    ps.setInt(11, character.getPhysiqueId());
        	}

        	if (character.getTrueFateId() == null) {
        	    ps.setNull(12, java.sql.Types.INTEGER);
        	} else {
        	    ps.setInt(12, character.getTrueFateId());
        	}

        	if (character.getFatePalaceId() == null) {
        	    ps.setNull(13, java.sql.Types.INTEGER);
        	} else {
        	    ps.setInt(13, character.getFatePalaceId());
        	}

        	ps.setInt(14, character.getDaoComprehension());
        	ps.setInt(15, character.getLifeWheel());
        	ps.setInt(16, character.getLongevityBlood());
        	ps.setInt(17, character.getBloodEnergy());
        	ps.setInt(18, character.getSpiritualSense());
        	ps.setInt(19, character.getMeridians());
        	ps.setInt(20, character.getDestiny());
        	ps.setInt(21, character.getKarma());
        	ps.setLong(22, character.getBattleExperience());
        	ps.setLong(23, character.getCultivationExp());

            int rows = ps.executeUpdate();

            System.out.println("Rows inserted = " + rows);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean hasCharacter(int accountId) {

        String sql = "SELECT COUNT(*) FROM characters WHERE account_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public Character findByAccountId(int accountId) {

        String sql = "SELECT * FROM characters WHERE account_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Character character = new Character();

                character.setCharacterId(rs.getInt("character_id"));
                character.setAccountId(rs.getInt("account_id"));
                character.setName(rs.getString("name"));
                character.setGender(rs.getString("gender"));

                character.setRaceId(rs.getInt("race_id"));
                character.setRealmId(rs.getInt("realm_id"));

                // nullable fields
                int daoHeartId = rs.getInt("dao_heart_id");
                if (!rs.wasNull()) {
                    character.setDaoHeartId(daoHeartId);
                }
                int bloodlineId = rs.getInt("bloodline_id");
                if (!rs.wasNull()) {
                    character.setBloodlineId(bloodlineId);
                }
                int cultivationTechniqueId = rs.getInt("cultivation_technique_id");
                if (!rs.wasNull()) {
                    character.setCultivationTechniqueId(cultivationTechniqueId);
                }
                int trueFateId = rs.getInt("true_fate_id");
                if (!rs.wasNull()) {
                    character.setTrueFateId(trueFateId);
                }
                int fatePalaceId = rs.getInt("fate_palace_id");
                if (!rs.wasNull()) {
                    character.setFatePalaceId(fatePalaceId);
                }
                int constitutionId = rs.getInt("constitution_id");
                if (!rs.wasNull()) {
                    character.setConstitutionId(constitutionId);
                }
                int physiqueId = rs.getInt("physique_id");
                if (!rs.wasNull()) {
                    character.setPhysiqueId(physiqueId);
                }
                int soulId = rs.getInt("soul_id");
                if (!rs.wasNull()) {
                    character.setSoulId(soulId);
                }
                int talentId = rs.getInt("talent_id");
                if (!rs.wasNull()) {
                    character.setTalentId(talentId);
                }

                character.setDaoComprehension(rs.getInt("dao_comprehension"));
                character.setLifeWheel(rs.getInt("life_wheel"));
                character.setLongevityBlood(rs.getInt("longevity_blood"));
                character.setBloodEnergy(rs.getInt("blood_energy"));
                character.setSpiritualSense(rs.getInt("spiritual_sense"));
                character.setMeridians(rs.getInt("meridians"));
                character.setDestiny(rs.getInt("destiny"));
                character.setKarma(rs.getInt("karma"));
                character.setBattleExperience(rs.getLong("battle_experience"));
                character.setCultivationExp(rs.getLong("cultivation_exp"));

                return character;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Persist cultivation_exp and realm_id for a character.
     */
    public void updateCultivation(int characterId, long cultivationExp, int realmId) {

        String sql = "UPDATE characters SET cultivation_exp = ?, realm_id = ? WHERE character_id = ?";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setLong(1, cultivationExp);
            ps.setInt(2, realmId);
            ps.setInt(3, characterId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}