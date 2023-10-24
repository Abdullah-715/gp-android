package com.gp.customer.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MultipleProfileData implements Serializable {

    /**
     * users : [{"user_id":"204","status":"A","user_type":"C","user_login":"user_204","referer":"","is_root":"N","company_id":"0","last_login":"1588133928","timestamp":"1587827437","password":"64208a17c2ca350efba28a3fdc4567f8","salt":"4j/G:m?XU!","firstname":"Admin","lastname":"Admin","company":"","email":"test@gmail.com","phone":"5555555555","fax":"","url":"","tax_exempt":"N","lang_code":"en","birthday":"","purchase_timestamp_from":"","purchase_timestamp_to":"","responsible_email":"","last_passwords":"","password_change_timestamp":"1","api_key":"","janrain_identifier":"","partner_id":"","storefront_id":"","is_approved":"","affiliate_id":"","total_affiliate_commissions":"0.00","total_affiliate_withdrawal":"0.00","total_no_clicks":"","account_details":"","paypal_details":"","usergroups":{"12":{"link_id":"15","usergroup_id":"12","status":"A","type":"C"}},"profile_id":"205","profile_type":"P","b_firstname":"SHAILESH","b_lastname":"AGRAHARI","b_address":"twst","b_address_2":"","b_city":"qtwte","b_county":"","b_state":"West Midlands","b_country":"GB","b_zipcode":"213456","b_phone":"+917906504412","s_firstname":"","s_lastname":"","s_address":"twst","s_address_2":"","s_city":"qtwte","s_county":"","s_state":"West Midlands","s_country":"GB","s_zipcode":"213456","s_phone":"","s_address_type":"","profile_name":"Main","profile_update_timestamp":"1588120557","fields":{"59":"7575724800","60":"3"},"b_country_descr":"United Kingdom (Great Britain)","s_country_descr":"United Kingdom (Great Britain)","b_state_descr":"West Midlands","s_state_descr":"West Midlands"},{"user_id":"204","status":"A","user_type":"C","user_login":"user_204","referer":"","is_root":"N","company_id":"0","last_login":"1588133928","timestamp":"1587827437","password":"64208a17c2ca350efba28a3fdc4567f8","salt":"4j/G:m?XU!","firstname":"Admin","lastname":"Admin","company":"","email":"test@gmail.com","phone":"5555555555","fax":"","url":"","tax_exempt":"N","lang_code":"en","birthday":"","purchase_timestamp_from":"","purchase_timestamp_to":"","responsible_email":"","last_passwords":"","password_change_timestamp":"1","api_key":"","janrain_identifier":"","partner_id":"","storefront_id":"","is_approved":"","affiliate_id":"","total_affiliate_commissions":"0.00","total_affiliate_withdrawal":"0.00","total_no_clicks":"","account_details":"","paypal_details":"","usergroups":{"12":{"link_id":"15","usergroup_id":"12","status":"A","type":"C"}},"profile_id":"240","profile_type":"S","b_firstname":"","b_lastname":"","b_address":"44 Main street","b_address_2":"Test","b_city":"dherh","b_county":"","b_state":"Aberdeenshire","b_country":"GB","b_zipcode":"2323623","b_phone":"","s_firstname":"","s_lastname":"","s_address":"44 Main street","s_address_2":"Test","s_city":"dherh","s_county":"","s_state":"Aberdeenshire","s_country":"GB","s_zipcode":"2323623","s_phone":"","s_address_type":"","profile_name":"New","profile_update_timestamp":"1588133905","fields":{"59":"7575724800","60":"3"},"b_country_descr":"United Kingdom (Great Britain)","s_country_descr":"United Kingdom (Great Britain)","b_state_descr":"Aberdeenshire","s_state_descr":"Aberdeenshire"}]
     * params : {"user_id":"204","lang_code":"en","currency_code":"GBP"}
     */

    private ParamsBean params;
    private boolean incomplete_profile;
    private ArrayList<UsersBean> users;
    private List<CountryListBean> country_list;
    private ArrayList<CitiesBean> cities;

    public boolean isIncomplete_profile() {
        return incomplete_profile;
    }

    public void setIncomplete_profile(boolean incomplete_profile) {
        this.incomplete_profile = incomplete_profile;
    }

    public ParamsBean getParams() {
        return params;
    }

    public void setParams(ParamsBean params) {
        this.params = params;
    }

    public ArrayList<UsersBean> getUsers() {
        return users;
    }

    public void setUsers(ArrayList<UsersBean> users) {
        this.users = users;
    }

    public List<CountryListBean> getCountry_list() {
        return country_list;
    }

    public void setCountry_list(List<CountryListBean> country_list) {
        this.country_list = country_list;
    }

    public ArrayList<CitiesBean> getCities() {
        return cities;
    }

    public void setCities(ArrayList<CitiesBean> cities) {
        this.cities = cities;
    }

    public static class ParamsBean implements Serializable {
        /**
         * user_id : 204
         * lang_code : en
         * currency_code : GBP
         */

        private String user_id;
        private String lang_code;
        private String currency_code;

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getLang_code() {
            return lang_code;
        }

        public void setLang_code(String lang_code) {
            this.lang_code = lang_code;
        }

        public String getCurrency_code() {
            return currency_code;
        }

        public void setCurrency_code(String currency_code) {
            this.currency_code = currency_code;
        }
    }

    public static class UsersBean implements Serializable {
        /**
         * user_id : 204
         * status : A
         * user_type : C
         * user_login : user_204
         * referer :
         * is_root : N
         * company_id : 0
         * last_login : 1588133928
         * timestamp : 1587827437
         * password : 64208a17c2ca350efba28a3fdc4567f8
         * salt : 4j/G:m?XU!
         * firstname : Admin
         * lastname : Admin
         * company :
         * email : test@gmail.com
         * phone : 5555555555
         * fax :
         * url :
         * tax_exempt : N
         * lang_code : en
         * birthday :
         * purchase_timestamp_from :
         * purchase_timestamp_to :
         * responsible_email :
         * last_passwords :
         * password_change_timestamp : 1
         * api_key :
         * janrain_identifier :
         * partner_id :
         * storefront_id :
         * is_approved :
         * affiliate_id :
         * total_affiliate_commissions : 0.00
         * total_affiliate_withdrawal : 0.00
         * total_no_clicks :
         * account_details :
         * paypal_details :
         * usergroups : {"12":{"link_id":"15","usergroup_id":"12","status":"A","type":"C"}}
         * profile_id : 205
         * profile_type : P
         * b_firstname : SHAILESH
         * b_lastname : AGRAHARI
         * b_address : twst
         * b_address_2 :
         * b_city : qtwte
         * b_county :
         * b_state : West Midlands
         * b_country : GB
         * b_zipcode : 213456
         * b_phone : +917906504412
         * s_firstname :
         * s_lastname :
         * s_address : twst
         * s_address_2 :
         * s_city : qtwte
         * s_county :
         * s_state : West Midlands
         * s_country : GB
         * s_zipcode : 213456
         * s_phone :
         * s_address_type :
         * profile_name : Main
         * profile_update_timestamp : 1588120557
         * fields : {"59":"7575724800","60":"3"}
         * b_country_descr : United Kingdom (Great Britain)
         * s_country_descr : United Kingdom (Great Britain)
         * b_state_descr : West Midlands
         * s_state_descr : West Midlands
         */

        private String user_id;
        private String status;
        private String user_type;
        private String user_login;
        private String referer;
        private String is_root;
        private String company_id;
        private String last_login;
        private String timestamp;
        private String password;
        private String salt;
        private String firstname;
        private String lastname;
        private String company;
        private String email;
        private String phone;
        private String fax;
        private String url;
        private String tax_exempt;
        private String lang_code;
        private String birthday;
        private String purchase_timestamp_from;
        private String purchase_timestamp_to;
        private String responsible_email;
        private String last_passwords;
        private String password_change_timestamp;
        private String api_key;
        private String janrain_identifier;
        private String partner_id;
        private String storefront_id;
        private String is_approved;
        private String affiliate_id;
        private String total_affiliate_commissions;
        private String total_affiliate_withdrawal;
        private String total_no_clicks;
        private String account_details;
        private String paypal_details;
        private UsergroupsBean usergroups;
        private String profile_id;
        private String profile_type;
        private String b_firstname;
        private String b_lastname;
        private String b_address;
        private String b_address_2;
        private String b_city;
        private String b_county;
        private String b_state;
        private String b_country;
        private String b_zipcode;
        private String b_phone;
        private String s_firstname;
        private String s_lastname;
        private String s_address;
        private String s_address_2;
        private String s_city;
        private String s_county;
        private String s_state;
        private String s_country;
        private String s_zipcode;
        private String s_phone;
        private String s_address_type;
        private String profile_name;
        private String profile_update_timestamp;
        //        private FieldsBean fields;
        private String b_country_descr;
        private String s_country_descr;
        private String b_state_descr;
        private String s_state_descr;
        private int ship_to_another = 0;
        private boolean isSelect;

        public int getShip_to_another() {
            return ship_to_another;
        }

        public void setShip_to_another(int ship_to_another) {
            this.ship_to_another = ship_to_another;
        }

        public boolean isSelect() {
            return isSelect;
        }

        public void setSelect(boolean select) {
            isSelect = select;
        }

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getUser_type() {
            return user_type;
        }

        public void setUser_type(String user_type) {
            this.user_type = user_type;
        }

        public String getUser_login() {
            return user_login;
        }

        public void setUser_login(String user_login) {
            this.user_login = user_login;
        }

        public String getReferer() {
            return referer;
        }

        public void setReferer(String referer) {
            this.referer = referer;
        }

        public String getIs_root() {
            return is_root;
        }

        public void setIs_root(String is_root) {
            this.is_root = is_root;
        }

        public String getCompany_id() {
            return company_id;
        }

        public void setCompany_id(String company_id) {
            this.company_id = company_id;
        }

        public String getLast_login() {
            return last_login;
        }

        public void setLast_login(String last_login) {
            this.last_login = last_login;
        }

        public String getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(String timestamp) {
            this.timestamp = timestamp;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getSalt() {
            return salt;
        }

        public void setSalt(String salt) {
            this.salt = salt;
        }

        public String getFirstname() {
            return firstname;
        }

        public void setFirstname(String firstname) {
            this.firstname = firstname;
        }

        public String getLastname() {
            return lastname;
        }

        public void setLastname(String lastname) {
            this.lastname = lastname;
        }

        public String getCompany() {
            return company;
        }

        public void setCompany(String company) {
            this.company = company;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getFax() {
            return fax;
        }

        public void setFax(String fax) {
            this.fax = fax;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getTax_exempt() {
            return tax_exempt;
        }

        public void setTax_exempt(String tax_exempt) {
            this.tax_exempt = tax_exempt;
        }

        public String getLang_code() {
            return lang_code;
        }

        public void setLang_code(String lang_code) {
            this.lang_code = lang_code;
        }

        public String getBirthday() {
            return birthday;
        }

        public void setBirthday(String birthday) {
            this.birthday = birthday;
        }

        public String getPurchase_timestamp_from() {
            return purchase_timestamp_from;
        }

        public void setPurchase_timestamp_from(String purchase_timestamp_from) {
            this.purchase_timestamp_from = purchase_timestamp_from;
        }

        public String getPurchase_timestamp_to() {
            return purchase_timestamp_to;
        }

        public void setPurchase_timestamp_to(String purchase_timestamp_to) {
            this.purchase_timestamp_to = purchase_timestamp_to;
        }

        public String getResponsible_email() {
            return responsible_email;
        }

        public void setResponsible_email(String responsible_email) {
            this.responsible_email = responsible_email;
        }

        public String getLast_passwords() {
            return last_passwords;
        }

        public void setLast_passwords(String last_passwords) {
            this.last_passwords = last_passwords;
        }

        public String getPassword_change_timestamp() {
            return password_change_timestamp;
        }

        public void setPassword_change_timestamp(String password_change_timestamp) {
            this.password_change_timestamp = password_change_timestamp;
        }

        public String getApi_key() {
            return api_key;
        }

        public void setApi_key(String api_key) {
            this.api_key = api_key;
        }

        public String getJanrain_identifier() {
            return janrain_identifier;
        }

        public void setJanrain_identifier(String janrain_identifier) {
            this.janrain_identifier = janrain_identifier;
        }

        public String getPartner_id() {
            return partner_id;
        }

        public void setPartner_id(String partner_id) {
            this.partner_id = partner_id;
        }

        public String getStorefront_id() {
            return storefront_id;
        }

        public void setStorefront_id(String storefront_id) {
            this.storefront_id = storefront_id;
        }

        public String getIs_approved() {
            return is_approved;
        }

        public void setIs_approved(String is_approved) {
            this.is_approved = is_approved;
        }

        public String getAffiliate_id() {
            return affiliate_id;
        }

        public void setAffiliate_id(String affiliate_id) {
            this.affiliate_id = affiliate_id;
        }

        public String getTotal_affiliate_commissions() {
            return total_affiliate_commissions;
        }

        public void setTotal_affiliate_commissions(String total_affiliate_commissions) {
            this.total_affiliate_commissions = total_affiliate_commissions;
        }

        public String getTotal_affiliate_withdrawal() {
            return total_affiliate_withdrawal;
        }

        public void setTotal_affiliate_withdrawal(String total_affiliate_withdrawal) {
            this.total_affiliate_withdrawal = total_affiliate_withdrawal;
        }

        public String getTotal_no_clicks() {
            return total_no_clicks;
        }

        public void setTotal_no_clicks(String total_no_clicks) {
            this.total_no_clicks = total_no_clicks;
        }

        public String getAccount_details() {
            return account_details;
        }

        public void setAccount_details(String account_details) {
            this.account_details = account_details;
        }

        public String getPaypal_details() {
            return paypal_details;
        }

        public void setPaypal_details(String paypal_details) {
            this.paypal_details = paypal_details;
        }

        public UsergroupsBean getUsergroups() {
            return usergroups;
        }

        public void setUsergroups(UsergroupsBean usergroups) {
            this.usergroups = usergroups;
        }

        public String getProfile_id() {
            return profile_id;
        }

        public void setProfile_id(String profile_id) {
            this.profile_id = profile_id;
        }

        public String getProfile_type() {
            return profile_type;
        }

        public void setProfile_type(String profile_type) {
            this.profile_type = profile_type;
        }

        public String getB_firstname() {
            return b_firstname;
        }

        public void setB_firstname(String b_firstname) {
            this.b_firstname = b_firstname;
        }

        public String getB_lastname() {
            return b_lastname;
        }

        public void setB_lastname(String b_lastname) {
            this.b_lastname = b_lastname;
        }

        public String getB_address() {
            return b_address;
        }

        public void setB_address(String b_address) {
            this.b_address = b_address;
        }

        public String getB_address_2() {
            return b_address_2;
        }

        public void setB_address_2(String b_address_2) {
            this.b_address_2 = b_address_2;
        }

        public String getB_city() {
            return b_city;
        }

        public void setB_city(String b_city) {
            this.b_city = b_city;
        }

        public String getB_county() {
            return b_county;
        }

        public void setB_county(String b_county) {
            this.b_county = b_county;
        }

        public String getB_state() {
            return b_state;
        }

        public void setB_state(String b_state) {
            this.b_state = b_state;
        }

        public String getB_country() {
            return b_country;
        }

        public void setB_country(String b_country) {
            this.b_country = b_country;
        }

        public String getB_zipcode() {
            return b_zipcode;
        }

        public void setB_zipcode(String b_zipcode) {
            this.b_zipcode = b_zipcode;
        }

        public String getB_phone() {
            return b_phone;
        }

        public void setB_phone(String b_phone) {
            this.b_phone = b_phone;
        }

        public String getS_firstname() {
            return s_firstname;
        }

        public void setS_firstname(String s_firstname) {
            this.s_firstname = s_firstname;
        }

        public String getS_lastname() {
            return s_lastname;
        }

        public void setS_lastname(String s_lastname) {
            this.s_lastname = s_lastname;
        }

        public String getS_address() {
            return s_address;
        }

        public void setS_address(String s_address) {
            this.s_address = s_address;
        }

        public String getS_address_2() {
            return s_address_2;
        }

        public void setS_address_2(String s_address_2) {
            this.s_address_2 = s_address_2;
        }

        public String getS_city() {
            return s_city;
        }

        public void setS_city(String s_city) {
            this.s_city = s_city;
        }

        public String getS_county() {
            return s_county;
        }

        public void setS_county(String s_county) {
            this.s_county = s_county;
        }

        public String getS_state() {
            return s_state;
        }

        public void setS_state(String s_state) {
            this.s_state = s_state;
        }

        public String getS_country() {
            return s_country;
        }

        public void setS_country(String s_country) {
            this.s_country = s_country;
        }

        public String getS_zipcode() {
            return s_zipcode;
        }

        public void setS_zipcode(String s_zipcode) {
            this.s_zipcode = s_zipcode;
        }

        public String getS_phone() {
            return s_phone;
        }

        public void setS_phone(String s_phone) {
            this.s_phone = s_phone;
        }

        public String getS_address_type() {
            return s_address_type;
        }

        public void setS_address_type(String s_address_type) {
            this.s_address_type = s_address_type;
        }

        public String getProfile_name() {
            return profile_name;
        }

        public void setProfile_name(String profile_name) {
            this.profile_name = profile_name;
        }

        public String getProfile_update_timestamp() {
            return profile_update_timestamp;
        }

        public void setProfile_update_timestamp(String profile_update_timestamp) {
            this.profile_update_timestamp = profile_update_timestamp;
        }

//        public FieldsBean getFields() {
//            return fields;
//        }
//
//        public void setFields(FieldsBean fields) {
//            this.fields = fields;
//        }

        public String getB_country_descr() {
            return b_country_descr;
        }

        public void setB_country_descr(String b_country_descr) {
            this.b_country_descr = b_country_descr;
        }

        public String getS_country_descr() {
            return s_country_descr;
        }

        public void setS_country_descr(String s_country_descr) {
            this.s_country_descr = s_country_descr;
        }

        public String getB_state_descr() {
            return b_state_descr;
        }

        public void setB_state_descr(String b_state_descr) {
            this.b_state_descr = b_state_descr;
        }

        public String getS_state_descr() {
            return s_state_descr;
        }

        public void setS_state_descr(String s_state_descr) {
            this.s_state_descr = s_state_descr;
        }

        public static class UsergroupsBean implements Serializable {
            /**
             * 12 : {"link_id":"15","usergroup_id":"12","status":"A","type":"C"}
             */

            @SerializedName("12")
            private _$12Bean _$12;

            public _$12Bean get_$12() {
                return _$12;
            }

            public void set_$12(_$12Bean _$12) {
                this._$12 = _$12;
            }

            public static class _$12Bean implements Serializable {
                /**
                 * link_id : 15
                 * usergroup_id : 12
                 * status : A
                 * type : C
                 */

                private String link_id;
                private String usergroup_id;
                private String status;
                private String type;

                public String getLink_id() {
                    return link_id;
                }

                public void setLink_id(String link_id) {
                    this.link_id = link_id;
                }

                public String getUsergroup_id() {
                    return usergroup_id;
                }

                public void setUsergroup_id(String usergroup_id) {
                    this.usergroup_id = usergroup_id;
                }

                public String getStatus() {
                    return status;
                }

                public void setStatus(String status) {
                    this.status = status;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }
            }
        }

        public static class FieldsBean implements Serializable {
            /**
             * 59 : 7575724800
             * 60 : 3
             */

            @SerializedName("59")
            private String _$59;
            @SerializedName("60")
            private String _$60;

            public String get_$59() {
                return _$59;
            }

            public void set_$59(String _$59) {
                this._$59 = _$59;
            }

            public String get_$60() {
                return _$60;
            }

            public void set_$60(String _$60) {
                this._$60 = _$60;
            }
        }
    }

    public static class CountryListBean {
        /**
         * country_code : QA
         * country_name : Qatar
         * state_list : [{"state_code":"QA-BY","state_name":"Baaya"},{"state_code":"QA-DA","state_name":"Doha"}]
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
             * state_code : QA-BY
             * state_name : Baaya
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


}
