package service;

import java.util.Random;

import dao.BloodlineDAO;
import dao.ConstitutionDAO;
import dao.DaoHeartDAO;
import dao.FatePalaceDAO;
import dao.PhysiqueDAO;
import dao.RaceDAO;
import dao.RealmDAO;
import dao.SoulDAO;
import dao.TalentDAO;
import dao.TrueFateDAO;
import model.Bloodline;
import model.Character;
import model.Constitution;
import model.DaoHeart;
import model.FatePalace;
import model.Physique;
import model.Race;
import model.Realm;
import model.Soul;
import model.Talent;
import model.TrueFate;
import util.WeightedRandom;
public class CharacterGenerator {
	private Random random = new Random();
    private RaceDAO raceDAO = new RaceDAO();
    private RealmDAO realmDAO = new RealmDAO();
    private DaoHeartDAO daoHeartDAO = new DaoHeartDAO();
    private BloodlineDAO bloodlineDAO = new BloodlineDAO();
    private SoulDAO soulDAO = new SoulDAO();
    private TalentDAO talentDAO = new TalentDAO();
    private ConstitutionDAO constitutionDAO = new ConstitutionDAO();
    private PhysiqueDAO physiqueDAO = new PhysiqueDAO();
    private TrueFateDAO trueFateDAO = new TrueFateDAO();
    private FatePalaceDAO fatePalaceDAO = new FatePalaceDAO();
    public Character generate(int accountId, String name, String gender) {

        Character character = new Character();

        character.setAccountId(accountId);
        character.setName(name);
        character.setGender(gender);

        Race race = raceDAO.getHumanRace();
        character.setRaceId(race.getRaceId());

        Realm realm = realmDAO.getStartingRealm();
        character.setRealmId(realm.getRealmId());

        DaoHeart daoHeart =
                WeightedRandom.pick(
                        daoHeartDAO.getAllDaoHearts());

        if (daoHeart != null) {
            character.setDaoHeartId(daoHeart.getDaoHeartId());
        }

        Bloodline bloodline =
                WeightedRandom.pick(
                        bloodlineDAO.getAllBloodlines());

        if (bloodline != null) {
            character.setBloodlineId(bloodline.getBloodlineId());
        }

        Soul soul = soulDAO.getRandomSoul();
        if (soul != null) {
            character.setSoulId(soul.getSoulId());
        }

        Talent talent = talentDAO.getRandomTalent();
        if (talent != null) {
            character.setTalentId(talent.getTalentId());
        }

        Constitution constitution = constitutionDAO.getRandomConstitution();
        if (constitution != null) {
            character.setConstitutionId(constitution.getConstitutionId());
        }

        Physique physique = physiqueDAO.getRandomPhysique();
        if (physique != null) {
            character.setPhysiqueId(physique.getPhysiqueId());
        }

        TrueFate trueFate = trueFateDAO.getRandomTrueFate();
        if (trueFate != null) {
            character.setTrueFateId(trueFate.getTrueFateId());
        }

        FatePalace fatePalace = fatePalaceDAO.getRandomFatePalace();
        if (fatePalace != null) {
            character.setFatePalaceId(fatePalace.getFatePalaceId());
        }

        character.setDaoComprehension(0);
        character.setLifeWheel(100);
        character.setLongevityBlood(100);
        character.setBloodEnergy(100);
        character.setSpiritualSense(10);
        character.setMeridians(10);
        character.setDestiny(0);
        character.setKarma(0);
        character.setBattleExperience(0);
        character.setCultivationExp(0);

        return character;
    }

}