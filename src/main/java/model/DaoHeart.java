package model;

import util.Weighted;

public class DaoHeart implements Weighted {

    private int daoHeartId;
    private String code;
    private String name;
    private int rarityId;
    private int weight;
    private String belief;
    private String description;

    public int getDaoHeartId() {
        return daoHeartId;
    }

    public void setDaoHeartId(int daoHeartId) {
        this.daoHeartId = daoHeartId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRarityId() {
        return rarityId;
    }

    public void setRarityId(int rarityId) {
        this.rarityId = rarityId;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getBelief() {
        return belief;
    }

    public void setBelief(String belief) {
        this.belief = belief;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}