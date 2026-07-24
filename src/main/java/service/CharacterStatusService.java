package service;

import dao.BloodlineDAO;
import dao.CharacterDAO;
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

public class CharacterStatusService {

    private CharacterDAO characterDAO = new CharacterDAO();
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

    public CharacterStatus loadCharacterStatus(int accountId) {

        Character character = characterDAO.findByAccountId(accountId);

        if (character == null) {
            return null;
        }

        CharacterStatus status = new CharacterStatus();
        status.setCharacter(character);

        // Race
        Race race = raceDAO.findById(character.getRaceId());
        status.setRaceName(race != null ? race.getName() : "Unknown");

        // Realm
        Realm realm = realmDAO.findById(character.getRealmId());
        status.setRealmName(realm != null ? realm.getRealmName() : "Unknown");

        // Dao Heart
        if (character.getDaoHeartId() != null) {
            DaoHeart daoHeart = daoHeartDAO.findById(character.getDaoHeartId());
            status.setDaoHeartName(daoHeart != null ? daoHeart.getName() : "Unknown");
        } else {
            status.setDaoHeartName("None");
        }

        // Bloodline
        if (character.getBloodlineId() != null) {
            Bloodline bloodline = bloodlineDAO.findById(character.getBloodlineId());
            status.setBloodlineName(bloodline != null ? bloodline.getName() : "Unknown");
        } else {
            status.setBloodlineName("None");
        }

        // Soul
        if (character.getSoulId() != null) {
            Soul soul = soulDAO.findById(character.getSoulId());
            status.setSoulName(soul != null ? soul.getName() : "Unknown");
        } else {
            status.setSoulName("None");
        }

        // Talent
        if (character.getTalentId() != null) {
            Talent talent = talentDAO.findById(character.getTalentId());
            status.setTalentName(talent != null ? talent.getName() : "Unknown");
        } else {
            status.setTalentName("None");
        }

        // Constitution
        if (character.getConstitutionId() != null) {
            Constitution constitution = constitutionDAO.findById(character.getConstitutionId());
            status.setConstitutionName(constitution != null ? constitution.getName() : "Unknown");
        } else {
            status.setConstitutionName("None");
        }

        // Physique
        if (character.getPhysiqueId() != null) {
            Physique physique = physiqueDAO.findById(character.getPhysiqueId());
            status.setPhysiqueName(physique != null ? physique.getName() : "Unknown");
        } else {
            status.setPhysiqueName("None");
        }

        // True Fate
        if (character.getTrueFateId() != null) {
            TrueFate trueFate = trueFateDAO.findById(character.getTrueFateId());
            status.setTrueFateName(trueFate != null ? trueFate.getName() : "Unknown");
        } else {
            status.setTrueFateName("None");
        }

        // Fate Palace
        if (character.getFatePalaceId() != null) {
            FatePalace fatePalace = fatePalaceDAO.findById(character.getFatePalaceId());
            status.setFatePalaceName(fatePalace != null ? fatePalace.getName() : "Unknown");
        } else {
            status.setFatePalaceName("None");
        }

        return status;
    }
}