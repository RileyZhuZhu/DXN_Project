package com.hsfw.dbmodule.entity.base;

public class IconsetinfoDO {
    private Integer id;
    private String iconType;
    private String type;
    private byte[] image;
    private String iconExplain;
    private  Integer isRotative;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIconType() {
        return iconType;
    }

    public void setIconType(String iconType) {
        this.iconType = iconType;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getIconExplain() {
        return iconExplain;
    }

    public void setIconExplain(String iconExplain) {
        this.iconExplain = iconExplain;
    }

    public Integer getIsRotative() {
        return isRotative;
    }

    public void setIsRotative(Integer isRotative) {
        this.isRotative = isRotative;
    }
}
