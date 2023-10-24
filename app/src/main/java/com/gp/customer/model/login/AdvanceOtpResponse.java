package com.gp.customer.model.login;

import java.util.List;

public class AdvanceOtpResponse {

    /**
     * user_id : 358
     * company_id : 1
     * user_type : C
     * firstname : Rajat
     * lastname : Agarwal
     * email : testecommerceagain@gmail.com
     * multiple_profile_enable : true
     * phone : +971568562620
     * points : 0
     * is_vendor : false
     * product_total : 0
     * user_data : {"user_id":"358","status":"A","user_type":"C","user_login":"user_358","referer":"","is_root":"N","company_id":"1","last_login":"1607601132","timestamp":"1607599233","password":"8927cde3955bf0ddd6f3f3bc0de10931","salt":"LxXTbXD8=F","firstname":"Rajat","lastname":"Agarwal","company":"","email":"testecommerceagain@gmail.com","phone":"+971568562620","fax":"","url":"","tax_exempt":"N","lang_code":"en","birthday":"","purchase_timestamp_from":"","purchase_timestamp_to":"","responsible_email":"","last_passwords":"","password_change_timestamp":"1","api_key":"","janrain_identifier":"","usergroups":[],"profile_id":"430","profile_type":"P","b_firstname":"","b_lastname":"","b_address":"","b_address_2":"","b_city":"","b_county":"","b_state":"","b_country":"QA","b_zipcode":"","b_phone":"","s_firstname":"","s_lastname":"","s_address":"","s_address_2":"","s_city":"","s_county":"","s_state":"","s_country":"QA","s_zipcode":"","s_phone":"+971568562620","s_address_type":"","profile_name":"Main","profile_update_timestamp":"1607599233","fields":[],"b_country_descr":"Qatar","s_country_descr":"Qatar"}
     */

    private String user_id;
    private String company_id;
    private String user_type;
    private String firstname;
    private String lastname;
    private String email;
    private boolean multiple_profile_enable;
    private String phone;
    private int points;
    private boolean is_vendor;
    private boolean sign_up;
    private String product_total;
    /**
     * user_id : 358
     * status : A
     * user_type : C
     * user_login : user_358
     * referer :
     * is_root : N
     * company_id : 1
     * last_login : 1607601132
     * timestamp : 1607599233
     * password : 8927cde3955bf0ddd6f3f3bc0de10931
     * salt : LxXTbXD8=F
     * firstname : Rajat
     * lastname : Agarwal
     * company :
     * email : testecommerceagain@gmail.com
     * phone : +971568562620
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
     * usergroups : []
     * profile_id : 430
     * profile_type : P
     * b_firstname :
     * b_lastname :
     * b_address :
     * b_address_2 :
     * b_city :
     * b_county :
     * b_state :
     * b_country : QA
     * b_zipcode :
     * b_phone :
     * s_firstname :
     * s_lastname :
     * s_address :
     * s_address_2 :
     * s_city :
     * s_county :
     * s_state :
     * s_country : QA
     * s_zipcode :
     * s_phone : +971568562620
     * s_address_type :
     * profile_name : Main
     * profile_update_timestamp : 1607599233
     * fields : []
     * b_country_descr : Qatar
     * s_country_descr : Qatar
     */

    private UserDataBean user_data;
    /**
     * success : false
     * message : Your entered OTP is wrong
     * error : true
     * msg : Your entered OTP is wrong
     */

    private boolean success;
    private String message;
    private boolean error;
    private String msg;

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getCompany_id() {
        return company_id;
    }

    public void setCompany_id(String company_id) {
        this.company_id = company_id;
    }

    public String getUser_type() {
        return user_type;
    }

    public void setUser_type(String user_type) {
        this.user_type = user_type;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isMultiple_profile_enable() {
        return multiple_profile_enable;
    }

    public void setMultiple_profile_enable(boolean multiple_profile_enable) {
        this.multiple_profile_enable = multiple_profile_enable;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public boolean isIs_vendor() {
        return is_vendor;
    }

    public void setIs_vendor(boolean is_vendor) {
        this.is_vendor = is_vendor;
    }

    public String getProduct_total() {
        return product_total;
    }

    public void setProduct_total(String product_total) {
        this.product_total = product_total;
    }

    public UserDataBean getUser_data() {
        return user_data;
    }

    public void setUser_data(UserDataBean user_data) {
        this.user_data = user_data;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public boolean isSign_up() {
        return sign_up;
    }

    public void setSign_up(boolean sign_up) {
        this.sign_up = sign_up;
    }

    public static class UserDataBean {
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
        private String b_country_descr;
        private String s_country_descr;
        private List<?> usergroups;
        private List<?> fields;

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

        public List<?> getUsergroups() {
            return usergroups;
        }

        public void setUsergroups(List<?> usergroups) {
            this.usergroups = usergroups;
        }

        public List<?> getFields() {
            return fields;
        }

        public void setFields(List<?> fields) {
            this.fields = fields;
        }
    }
}
