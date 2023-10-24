/**
 * Copyright 2015 Google Inc. All Rights Reserved.
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.gp.customer.gcm;

import android.util.Log;
//
import androidx.annotation.NonNull;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.gp.customer.ApplicationConstant;
import com.gp.customer.helper.AppSharedPref;


public class MyInstanceIDListenerService extends FirebaseMessagingService {

    private void subscribeTopics() {
        FirebaseMessaging pubSub = FirebaseMessaging.getInstance();
        pubSub.subscribeToTopic(ApplicationConstant.DEFAULT_FCM_TOPICS);
        Log.w(ApplicationConstant.TAG, "subscribeTopic: " + ApplicationConstant.DEFAULT_FCM_TOPICS);
    }

    @Override
    public void onNewToken(@NonNull String refreshedToken) {
        super.onNewToken(refreshedToken);
        Log.w(ApplicationConstant.TAG, "onTokenRefresh: " + refreshedToken);
//        sendRegistrationToServer(refreshedToken);
        AppSharedPref.setFCMToken(this, refreshedToken);
        subscribeTopics();
    }

}
