package model;

import util.Weighted;

public class Physique implements Weighted {

    private int physiqueId;
    private String code;
    private String name;
    private int rarityId;
    private int weight;
    private String description;

    public int getPhysiqueId() {
        return physiqueId;
    }

    public void setPhysiqueId(int physiqueId) {
        this.physiqueId = physiqueId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}