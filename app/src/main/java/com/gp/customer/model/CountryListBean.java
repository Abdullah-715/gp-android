package com.gp.customer.model;

import java.util.List;

public class CountryListBean {
    /**
     * country_code : GB
     * country_name : United Kingdom (Great Britain)
     * state_list : [{"state_code":"Aberdeenshire","state_name":"Aberdeenshire"},{"state_code":"Anglesey","state_name":"Anglesey"},{"state_code":"Angus","state_name":"Angus"},{"state_code":"Bedfordshire","state_name":"Bedfordshire"},{"state_code":"Berkshire","state_name":"Berkshire"},{"state_code":"Bristol","state_name":"Bristol"},{"state_code":"Buckinghamshire","state_name":"Buckinghamshire"},{"state_code":"Cambridgeshire","state_name":"Cambridgeshire"},{"state_code":"Carmarthenshire","state_name":"Carmarthenshire"},{"state_code":"Ceredigion","state_name":"Ceredigion"},{"state_code":"Cheshire","state_name":"Cheshire"},{"state_code":"Clackmannanshire","state_name":"Clackmannanshire"},{"state_code":"Conwy","state_name":"Conwy"},{"state_code":"Cornwall","state_name":"Cornwall"},{"state_code":"County Antrim","state_name":"County Antrim"},{"state_code":"County Armagh","state_name":"County Armagh"},{"state_code":"County Down","state_name":"County Down"},{"state_code":"County Durham","state_name":"County Durham"},{"state_code":"County Fermanagh","state_name":"County Fermanagh"},{"state_code":"County Londonderry","state_name":"County Londonderry"},{"state_code":"County Tyrone","state_name":"County Tyrone"},{"state_code":"Cumbria","state_name":"Cumbria"},{"state_code":"Denbighshire","state_name":"Denbighshire"},{"state_code":"Derbyshire","state_name":"Derbyshire"},{"state_code":"Devon","state_name":"Devon"},{"state_code":"Dorset","state_name":"Dorset"},{"state_code":"Dumfries and Galloway","state_name":"Dumfries and Galloway"},{"state_code":"Dundee","state_name":"Dundee"},{"state_code":"East Lothian","state_name":"East Lothian"},{"state_code":"East Riding of Yorkshire","state_name":"East Riding of Yorkshire"},{"state_code":"East Sussex","state_name":"East Sussex"},{"state_code":"Edinburgh?","state_name":"Edinburgh"},{"state_code":"Essex","state_name":"Essex"},{"state_code":"Falkirk","state_name":"Falkirk"},{"state_code":"Fife","state_name":"Fife"},{"state_code":"Flintshire","state_name":"Flintshire"},{"state_code":"Gloucestershire","state_name":"Gloucestershire"},{"state_code":"Greater Manchester","state_name":"Greater Manchester"},{"state_code":"Gwent","state_name":"Gwent"},{"state_code":"Gwynedd","state_name":"Gwynedd"},{"state_code":"Hampshire","state_name":"Hampshire"},{"state_code":"Herefordshire","state_name":"Herefordshire"},{"state_code":"Hertfordshire","state_name":"Hertfordshire"},{"state_code":"Highlands","state_name":"Highlands"},{"state_code":"Isle of Wight","state_name":"Isle of Wight"},{"state_code":"Kent","state_name":"Kent"},{"state_code":"Lancashire","state_name":"Lancashire"},{"state_code":"Leicestershire","state_name":"Leicestershire"},{"state_code":"Lincolnshire","state_name":"Lincolnshire"},{"state_code":"Greater London","state_name":"London"},{"state_code":"Lothian","state_name":"Lothian"},{"state_code":"Merseyside","state_name":"Merseyside"},{"state_code":"Mid Glamorgan","state_name":"Mid Glamorgan"},{"state_code":"Monmouthshire","state_name":"Monmouthshire"},{"state_code":"Moray","state_name":"Moray"},{"state_code":"Norfolk","state_name":"Norfolk"},{"state_code":"North Yorkshire","state_name":"North Yorkshire"},{"state_code":"Northamptonshire","state_name":"Northamptonshire"},{"state_code":"Northumberland","state_name":"Northumberland"},{"state_code":"Nottinghamshire","state_name":"Nottinghamshire"},{"state_code":"Oxfordshire","state_name":"Oxfordshire"},{"state_code":"Pembrokeshire","state_name":"Pembrokeshire"},{"state_code":"Perth and Kinross","state_name":"Perth and Kinross"},{"state_code":"Powys","state_name":"Powys"},{"state_code":"Rutland","state_name":"Rutland"},{"state_code":"Scottish Borders","state_name":"Scottish Borders"},{"state_code":"Shropshire","state_name":"Shropshire"},{"state_code":"Somerset","state_name":"Somerset"},{"state_code":"South Glamorgan","state_name":"South Glamorgan"},{"state_code":"South Yorkshire","state_name":"South Yorkshire"},{"state_code":"Staffordshire","state_name":"Staffordshire"},{"state_code":"Stirlingshire","state_name":"Stirlingshire"},{"state_code":"Strathclyde","state_name":"Strathclyde"},{"state_code":"Suffolk","state_name":"Suffolk"},{"state_code":"Surrey","state_name":"Surrey"},{"state_code":"Tyne and Wear","state_name":"Tyne and Wear"},{"state_code":"Warwickshire","state_name":"Warwickshire"},{"state_code":"West Glamorgan","state_name":"West Glamorgan"},{"state_code":"West Lothian","state_name":"West Lothian"},{"state_code":"West Midlands","state_name":"West Midlands"},{"state_code":"West Sussex","state_name":"West Sussex"},{"state_code":"West Yorkshire","state_name":"West Yorkshire"},{"state_code":"Western Isles","state_name":"Western Isles"},{"state_code":"Wiltshire","state_name":"Wiltshire"},{"state_code":"Worcestershire","state_name":"Worcestershire"},{"state_code":"Wrexham","state_name":"Wrexham"}]
     */

    private String country_code;
    private String country_name;
    private List<StateListBean> state_list;

    public String getCountry_code() {
        return country_code;
    }

    public void setCountry_code(String country_code) {
        this.country_code = country_code;
    }

    public String getCountry_name() {
        return country_name;
    }

    public void setCountry_name(String country_name) {
        this.country_name = country_name;
    }

    public List<StateListBean> getState_list() {
        return state_list;
    }

    public void setState_list(List<StateListBean> state_list) {
        this.state_list = state_list;
    }

    public static class StateListBean {
        /**
         * state_code : Aberdeenshire
         * state_name : Aberdeenshire
         */

        private String state_code;
        private String state_name;

        public String getState_code() {
            return state_code;
        }

        public void setState_code(String state_code) {
            this.state_code = state_code;
        }

        public String getState_name() {
            return state_name;
        }

        public void setState_name(String state_name) {
            this.state_name = state_name;
        }
    }
}