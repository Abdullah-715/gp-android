package com.gp.customer.helper;

import com.gp.customer.model.checkout.Profiles;

/**
 * Created by ashwini.gupta on 13/7/18.
 */

public class AddressFormValidation {
    public static boolean isAddressEmpty(Profiles profileData) {
        if (Helper.isStringEmpty(profileData.getBFirstname())) {
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBLastname())) {
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBAddress())) {
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBCity())) {
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBCountry())) {
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBState())) {
            return false;
        }
        if (Helper.isStringEmpty(profileData.getBZipcode())) {
            return false;
        }

        if (Helper.isStringEmpty(profileData.getSFirstname())) {
            return false;
        }
        if (Helper.isStringEmpty(profileData.getSLastname())) {
            return false;
        }
        if (Helper.isStringEmpty(profileData.getSAddress())) {
            return false;
        }
//        if (Helper.isStringEmpty(profileData.getSCity())) {
//            return false;
//        }
        if (Helper.isStringEmpty(profileData.getSCountry())) {
            return false;
        }
        if (Helper.isStringEmpty(profileData.getSState())) {
            return false;
        }
        return !Helper.isStringEmpty(profileData.getSZipcode());
    }
}
