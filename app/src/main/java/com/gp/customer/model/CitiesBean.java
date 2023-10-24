package com.gp.customer.model;

import java.io.Serializable;
import java.util.ArrayList;

public class CitiesBean implements Serializable {
    /**
     * city : 12233
     * states : [{"code":"QA-DA","state":"Doha"}]
     */

    private String city;
    private ArrayList<StatesBean> states;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public ArrayList<StatesBean> getStates() {
        return states;
    }

    public void setStates(ArrayList<StatesBean> states) {
        this.states = states;
    }

    public static class StatesBean implements Serializable {
        /**
         * code : QA-DA
         * state : Doha
         */

        private String code;
        private String state;
        private boolean isSelected;

        public boolean isSelected() {
            return isSelected;
        }

        public void setSelected(boolean selected) {
            isSelected = selected;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }
    }
}