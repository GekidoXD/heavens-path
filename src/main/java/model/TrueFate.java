package model;

import util.Weighted;

public class TrueFate implements Weighted {

    private int trueFateId;
    private String code;
    private String name;
    private int rarityId;
    private int weight;
    private String description;

    public int getTrueFateId() {
        return trueFateId;
    }

    public void setTrueFateId(int trueFateId) {
        this.trueFateId = trueFateId;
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