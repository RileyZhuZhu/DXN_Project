package com.hsfw.dbmodule.entity.base;

import java.io.Serializable;

public class SearchModel implements Serializable {
    private String searchTxt;
    private Integer searchCountry;
    private String ids;


    public SearchModel() {
        super();
    }

    public String getSearchtxt() {
        return this.searchTxt;
    }

    public void setSearchtxt(String searchTxt) {
        this.searchTxt = searchTxt;
    }

    public Integer getSearchcountry() {
        return searchCountry;
    }

    public void setSearchcountry(Integer searchCountry) {
        this.searchCountry = searchCountry;
    }

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    public void setSearchCountry(Integer searchCountry) {
        this.searchCountry = searchCountry;
    }

    public void setSearchTxt(String searchTxt) {
        this.searchTxt = searchTxt;
    }

    public Integer getSearchCountry() {
        return searchCountry;
    }

    public String getSearchTxt() {
        return searchTxt;
    }
}
