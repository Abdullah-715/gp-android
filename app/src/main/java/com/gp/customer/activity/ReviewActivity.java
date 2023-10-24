package com.gp.customer.activity;

import android.app.ProgressDialog;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;

import androidx.appcompat.app.ActionBar;

import android.text.Html;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.RatingBar.OnRatingBarChangeListener;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.gp.customer.R;
import com.gp.customer.helper.AppSharedPref;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class ReviewActivity extends BaseActivity {
    static String soapUserName, soapPassword, check;
    static int websiteId = 1;
    private static String NAMESPACE, URL;
    protected ProgressDialog saveReviewProgress;
    protected JSONObject userInputResponseJSON;
    Object response = null, mainResponse = null;
    String productId, productURL, productName;
    ArrayList<String> ratingBoxLabels;
    JSONArray ratingData, reviewList;
    TextView[] ratingLabels;
    TextView firstReview;
    RatingBar[] ratePoints;
    LinearLayout ReviewsContainer, reviewLayout;
    TableLayout productRatingContainer;
    TableRow tableLayout;
    String[] userReviewRating;
    String[] userReviewRatingID;
    private ProgressBar spinner;
    //    SharedPreferences configShared;
    private JSONArray ratingFormData;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_review);

        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setIcon(R.drawable.back);

        //getActionBar().setDisplayHomeAsUpEnabled(true);
        productId = getIntent().getStringExtra("productId");
        productURL = getIntent().getStringExtra("productURL");
        productName = getIntent().getStringExtra("productName");
        String productPrice = "";
        productPrice = getIntent().getStringExtra("productPrice");
//		ReviewConnection reviewObject = new ReviewConnection();
//		reviewObject.execute();
        TextView pName = findViewById(R.id.productName);
        pName.setText(productName);
        ImageView img = findViewById(R.id.imageView2);
        Picasso.with(ReviewActivity.this).load(productURL).into(img);
        firstReview = findViewById(R.id.firstReview);
        firstReview.setVisibility(View.GONE);
        ReviewsContainer = findViewById(R.id.allReviewsContainer);
        ReviewsContainer.setVisibility(View.GONE);
        reviewLayout = findViewById(R.id.reviewLayout);
        TextView tv1 = findViewById(R.id.productPrice);
        tv1.setText(getResources().getString(R.string.price_) + productPrice);
    }


    void createRating(int RatingLength) {
        ratingLabels = new TextView[RatingLength];
        ratePoints = new RatingBar[RatingLength];
        productRatingContainer = findViewById(R.id.productRatingContainer);
        try {
            for (int i = 0; i < RatingLength; i++) {
                JSONObject ratingCodeAndValue = ratingData.getJSONObject(i);
                TableRow tableLayout = new TableRow(this);
                tableLayout.setLayoutParams(new TableRow.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));
                ratingLabels[i] = new TextView(this);

                ratePoints[i] = new RatingBar(this, null, android.R.attr.ratingBarStyleSmall);

                ratingLabels[i].setText(ratingCodeAndValue.getString("ratingCode"));
                ratePoints[i].setRating(Float.parseFloat(ratingCodeAndValue.getString("ratingValue")));
                tableLayout.addView(ratingLabels[i]);
                tableLayout.addView(ratePoints[i]);

                LayerDrawable stars = (LayerDrawable) (ratePoints[i]).getProgressDrawable();
                stars.getDrawable(2).setColorFilter(Color.parseColor("#FCAE24"), PorterDuff.Mode.SRC_ATOP);

                productRatingContainer.addView(tableLayout);
            }
        } catch (Exception e) {
            Log.d("ErrorRating", e.toString());
        }

    }

    public View line() {
        View v = new View(ReviewActivity.this);
        v.setLayoutParams(new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, 2));
        v.setBackgroundColor(Color.parseColor("#9B9B9B"));
        return v;
    }

    public void createReview(int reviewLength) {
        try {
            for (int i = 0; i < reviewLength; i++) {
                JSONObject reviewListAttributes = reviewList.getJSONObject(i);
                TextView title = new TextView(ReviewActivity.this);
                TextView details = new TextView(ReviewActivity.this);
                TextView reviewBy = new TextView(ReviewActivity.this);
                TextView reviewOn = new TextView(ReviewActivity.this);
                title.setText(reviewListAttributes.getString("title"));
                title.setTextSize(18);
                title.setTypeface(null, Typeface.BOLD);
                title.setPadding(0, 5, 5, 5);
                title.setPaintFlags(title.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
                details.setText(reviewListAttributes.getString("details"));
                details.setTypeface(null, Typeface.ITALIC);
                reviewBy.setText(reviewListAttributes.getString("reviewBy"));
                reviewBy.setTextSize(14);
                reviewBy.setTypeface(null, Typeface.BOLD_ITALIC);
                reviewOn.setText(reviewListAttributes.getString("reviewOn"));
                reviewOn.setPadding(0, 3, 0, 4);
                JSONArray ratings = reviewListAttributes.getJSONArray("ratings");
                reviewLayout.addView(title);
                reviewLayout.addView(details);

                TableLayout tableLayout = new TableLayout(ReviewActivity.this);
                TableLayout.LayoutParams tableParams = new TableLayout.LayoutParams(TableLayout.LayoutParams.WRAP_CONTENT, TableLayout.LayoutParams.WRAP_CONTENT);
                tableLayout.setLayoutParams(tableParams);
                reviewLayout.addView(tableLayout);
                for (int j = 0; j < ratings.length(); j++) {
                    TableRow tableRow = new TableRow(ReviewActivity.this);
                    JSONObject ratingAttributes = ratings.getJSONObject(j);
                    TextView ratingLabels1 = new TextView(ReviewActivity.this);


                    RatingBar ratePoints1 = new RatingBar(ReviewActivity.this, null, android.R.attr.ratingBarStyleSmall);
                    ratingLabels1.setText(ratingAttributes.getString("label"));

                    LayerDrawable stars = (LayerDrawable) ratePoints1.getProgressDrawable();
                    stars.getDrawable(2).setColorFilter(Color.parseColor("#FCAE24"), PorterDuff.Mode.SRC_ATOP);

                    ratingLabels1.setPadding(0, 0, 10, 0);
                    ratePoints1.setRating(Float.parseFloat(ratingAttributes.getString("value")));
                    tableRow.addView(ratingLabels1);
                    tableRow.addView(ratePoints1);
                    tableLayout.addView(tableRow);
                }

                reviewLayout.addView(reviewBy);
                reviewLayout.addView(reviewOn);
                //reviewLayout.addView(line());
            }
        } catch (Exception e) {
            Log.d("Error1111", e.toString());
        }
    }

    private void createForm(int RatingLength) {
        LinearLayout formLayout = findViewById(R.id.formLayout);
        TextView review_detail = findViewById(R.id.review_detail);
        TextView review_title = findViewById(R.id.review_title);
        TextView review_nickname = findViewById(R.id.review_nickname);

        String text1 = "<B>" + review_detail.getText().toString() + "<B>" + "<font color=#FF2107>*</font>";
        review_detail.setText(Html.fromHtml(text1));

        String text2 = "<B>" + review_title.getText().toString() + "<B>" + "<font color=#FF2107>*</font>";
        review_title.setText(Html.fromHtml(text2));

        String text3 = "<B>" + review_nickname.getText().toString() + "<B>" + "<font color=#FF2107>*</font>";
        review_nickname.setText(Html.fromHtml(text3));

        EditText nicknameField = findViewById(R.id.nicknameField);

        nicknameField.setText(AppSharedPref.getCustomerName(this));

        userReviewRating = new String[RatingLength];
        userReviewRatingID = new String[RatingLength];
        try {
            for (int i = 0; i < RatingLength; i++) {
                userReviewRating[i] = "" + 0; //initialization to preventing null values
                TextView ratingLabels = new TextView(this);
                RatingBar ratePoints = new RatingBar(this);

                LayerDrawable stars = (LayerDrawable) ratePoints.getProgressDrawable();
                stars.getDrawable(2).setColorFilter(Color.parseColor("#FCAE24"), PorterDuff.Mode.SRC_ATOP);


                ratePoints.setTag("RatingBar" + i);

                ratingLabels.setText(ratingBoxLabels.get(i));
                ratingLabels.setTypeface(null, Typeface.BOLD);
                ratingLabels.setTextSize(15);
                ratePoints.setLayoutParams(new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));
                final int temp = i;
                ratePoints.setOnRatingBarChangeListener(new OnRatingBarChangeListener() {
                    public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {

                        for (int x = 0; x < ratingFormData.length(); x++) {
                            try {
                                JSONObject ratingFormDataObj = ratingFormData.getJSONObject(x);
                                if (ratingFormDataObj.getString("name").equals(ratingBoxLabels.get(temp))) {
                                    userReviewRatingID[temp] = ratingFormDataObj.getString("id");
                                    if (rating != 0.0f)
                                        userReviewRating[temp] = ratingFormDataObj.getJSONArray("values").getString((int) rating - 1);
                                    else userReviewRating[temp] = "0";
                                }
                            } catch (JSONException e) {
//                                Log.d("Exception in create form onRatingChanged", e.getMessage());
                                e.printStackTrace();
                                trackException(e, ReviewActivity.this);
                            }


                        }

                    }
                });

                formLayout.addView(ratingLabels);
                formLayout.addView(ratePoints);
            }
            //ReviewsContainer.addView(line());
        } catch (Exception e) {
            Log.d("Error111", e.toString());
        }
    }

//	class ReviewConnection extends AsyncTask < String, String, Object > {
//
//		@Override
//		protected String doInBackground(String...arguments) {
//			try {
////				//soap login to get session id
////				HttpTransportSE ht = getHttpTransportSE();
////				if (configShared.getString("SESSION_ID", "5").equalsIgnoreCase("Session_Not_Loggin")) {
////					String session_id = SplashScreen.sessionObj.getSessionId(ht, configShared);
////					Singleton.getInstance().setSessionId(session_id);
////					editor.putString("SESSION_ID", "noSessionId");
////					editor.commit();
////				}
////
////				//request for Review data
////				SoapObject mainRequest = new SoapObject(NAMESPACE, "mobikulCatalogGetproductratingDetails");
////				SoapSerializationEnvelope requestEnvelop = getSoapSerializationEnvelope(mainRequest);
////				mainRequest.addProperty("sessionId", Singleton.sessionId);
////				JSONObject jo = new JSONObject();
////				jo.put("storeId", configShared.getString("storeId", "1"));
////				jo.put("productId", productId);
////				String jsonAsString = jo.toString();
////				PropertyInfo stringArrayPropertyInfo = new PropertyInfo();
////				stringArrayPropertyInfo.setName("attributes");
////				stringArrayPropertyInfo.setValue(jsonAsString);
////				stringArrayPropertyInfo.setType(jsonAsString.getClass());
////				mainRequest.addProperty(stringArrayPropertyInfo);
////				while (true) {
////					try {
////						ht.call(NAMESPACE, requestEnvelop);
////						break;
////					} catch (IOException ex) {
////						Log.d("create account ",
////								"Io exception bufferedIOStream closed" + ex);
////					}
////				}
////				try {
////					mainResponse = (Object) requestEnvelop.getResponse();
////				} catch (SoapFault e) {
////					Log.d("Exception sessionId", e.getMessage());
////					editor = configShared.edit();
////					editor.putString("SESSION_ID", "Session_Not_Loggin");
////					editor.commit();
////					(new ReviewConnection()).execute();
////					this.cancel(true);
////					return "no";
////				}
////				String mainResponseAsString = mainResponse.toString();
////				JSONObject mainjson = new JSONObject(mainResponseAsString);
////				ratingData = mainjson.getJSONArray("ratingData");
////				reviewList = mainjson.getJSONArray("reviewList");
////				ratingFormData = mainjson.getJSONArray("ratingFormData");
////				Log.d("mainResponseAsString" + super.getClass().getName(), mainResponseAsString);
////				Log.d("ratingData" + super.getClass().getName(), ratingData.toString());
////				Log.d("reviewList" + super.getClass().getName(), reviewList.toString());
////
////				return "yes";
//			} catch (Exception e) {
//				Log.d("Exception in Review Connection", e.toString());
//				return "no";
//			}
//		}
//
//		protected void onPostExecute(Object backresult) {
//			super.onPostExecute(backresult);
//			try {
//				createRating(ratingData.length());
//				if (reviewList.length() != 0) createReview(reviewList.length());
//				else {
//					reviewLayout.setVisibility(View.GONE);
//					firstReview.setVisibility(View.VISIBLE);
//					TextView totalReview = (TextView) findViewById(R.id.totalReviews);
//					totalReview.setVisibility(View.GONE);
//					TextView ownReview = (TextView) findViewById(R.id.ownReview);
//					ownReview.setTextSize(13);
//					//firstReview.setTextColor(Color.parseColor("#3399cc"));
//				}
//				ratingBoxLabels = new ArrayList < String > ();
//				for (int noOfRatingoption = 0; noOfRatingoption < ratingFormData.length(); noOfRatingoption++) {
//					ratingBoxLabels.add(ratingFormData.getJSONObject(noOfRatingoption).getString("name"));
//				}
//				createForm(ratingBoxLabels.size());
//				TextView Total = (TextView) findViewById(R.id.totalReviews);
//				Total.setText(getResources().getString(R.string.total)+ reviewList.length() + getResources().getString(R.string._customer_reviews));
//				spinner = (ProgressBar) findViewById(R.id.reviewlistprogress);
//				spinner.setVisibility(View.GONE);
//				ReviewsContainer.setVisibility(View.VISIBLE);
//				Button submitReview = (Button) findViewById(R.id.submitReview);
//				submitReview.setOnClickListener(new OnClickListener() {
//					@Override
//					public void onClick(View v) {
//						Boolean continueToSaveReview = true;
//						EditText reviewField = (EditText) findViewById(R.id.reviewField);
//						reviewField.setSelected(false);
//						EditText sammaryField = (EditText) findViewById(R.id.sammaryField);
//						EditText nicknameField = (EditText) findViewById(R.id.nicknameField);
//						if (reviewField.getText().toString().equals("")) {
//							reviewField.setError(getResources().getString(R.string.this_is_a_required_field_));
//							continueToSaveReview = false;
//						} else reviewField.setError(null);
//						if (sammaryField.getText().toString().equals("")) {
//							sammaryField.setError(getResources().getString(R.string.this_is_a_required_field_));
//							continueToSaveReview = false;
//						} else sammaryField.setError(null);
//						if (nicknameField.getText().toString().equals("")) {
//							nicknameField.setError(getResources().getString(R.string.this_is_a_required_field_));
//							continueToSaveReview = false;
//						} else nicknameField.setError(null);
//
//						LinearLayout formLayout = (LinearLayout) findViewById(R.id.formLayout);
//						for (int noOfRatingBars = 0; noOfRatingBars < userReviewRatingID.length; noOfRatingBars++) {
//							RatingBar ratingBar = (RatingBar) formLayout.findViewWithTag("RatingBar" + noOfRatingBars);
//
//
//							LayerDrawable stars = (LayerDrawable) ratingBar.getProgressDrawable();
//							stars.getDrawable(2).setColorFilter(Color.parseColor("#FCAE24"), PorterDuff.Mode.SRC_ATOP);
//							if (ratingBar.getRating() == 0.0f) {
//								AlertDialog.Builder dlgAlert = new AlertDialog.Builder(ReviewActivity.this);
//								dlgAlert.setMessage(R.string.please_select_one_of_each_of_the_ratings);
//								dlgAlert.setPositiveButton(getResources().getString(android.R.string.ok), null);
//								dlgAlert.setCancelable(true);
//								dlgAlert.create().show();
//								continueToSaveReview = false;
//								break;
//							}
//
//						}
//
//						if (continueToSaveReview) {
//
//							String userReviewData[] = {
//									reviewField.getText().toString(), sammaryField.getText().toString(), nicknameField.getText().toString()
//							};
//							JSONArray userReviewRatingJSON = new JSONArray(Arrays.asList(userReviewRating));
//							JSONArray userReviewDataJSON = new JSONArray(Arrays.asList(userReviewData));
//							JSONArray userReviewRatingIDJSON = new JSONArray(Arrays.asList(userReviewRatingID));
//
//
//							userInputResponseJSON = new JSONObject();
//							JSONObject ratingObject = new JSONObject();
//							for (int noOfRating = 0; noOfRating < userReviewRatingIDJSON.length(); noOfRating++) {
//
//								try {
//									ratingObject.put((userReviewRatingIDJSON.get(noOfRating).toString()),
//											Integer.parseInt(userReviewRatingJSON.get(noOfRating).toString()));
//								} catch (NumberFormatException e) {
//									e.printStackTrace();                                         trackException(e, ReviewActivity.this);
//								} catch (JSONException e) {
//									e.printStackTrace();                                         trackException(e, ReviewActivity.this);
//								}
//							}
//
//							try {
//								userInputResponseJSON.put("id", productId);
//								userInputResponseJSON.put("ratings", ratingObject);
//								userInputResponseJSON.put("detail", userReviewData[0]);
//								userInputResponseJSON.put("title", userReviewData[1]);
//								userInputResponseJSON.put("nickname", userReviewData[2]);
//
//
//								//								userInputResponseJSON.put("userReviewRating", userReviewRatingJSON);
//								//								userInputResponseJSON.put("userReviewData", userReviewDataJSON);
//								//								userInputResponseJSON.put("userReviewRatingIDJSON", userReviewRatingIDJSON);
//								Log.d("response by user", userInputResponseJSON.toString());
//
//
//							} catch (JSONException e) {
//								Log.d("during onClick userInputResponseJSON", e.getMessage());
//								e.printStackTrace();                                         trackException(e, ReviewActivity.this);
//							}
//							new StoreCustomersReviewConnection().execute();
//							saveReviewProgress = ProgressDialog.show(ReviewActivity.this, getResources().getString(R.string.please_wait), getResources().getString(R.string.processing_request_response), true);
//							saveReviewProgress.setCanceledOnTouchOutside(false);
//
//						}
//					}
//				});
//				//ReviewsContainer.addView(line());
//				//ReviewsContainer.addView(line());
//			} catch (Exception e) {
//				Log.d("Error onPostExecute", e.toString());
//			}
//		}
//	}

//	class StoreCustomersReviewConnection extends AsyncTask < String, String, Object > {
//
//		private JSONObject StoreCustomersReviewConnectionResponse;
//
//		@Override
//		protected String doInBackground(String...arguments) {
//			try {
//				//soap login to get session id
//				HttpTransportSE ht = getHttpTransportSE();
//				if (configShared.getString("SESSION_ID", "5").equalsIgnoreCase("Session_Not_Loggin")) {
//					String session_id = SplashScreen.sessionObj.getSessionId(ht, configShared);
//					Singleton.getInstance().setSessionId(session_id);
//					editor.putString("SESSION_ID", "noSessionId");
//					editor.commit();
//				}
//
//
//				//request for Review data
//				SoapObject mainRequest = new SoapObject(NAMESPACE, "mobikulCustomerSaveReview");
//				SoapSerializationEnvelope requestEnvelop = getSoapSerializationEnvelope(mainRequest);
//				mainRequest.addProperty("sessionId", Singleton.sessionId);
//				JSONObject jo = new JSONObject();
//
//				jo.put("storeId", configShared.getString("storeId", "1"));
//				jo.put("id", userInputResponseJSON.getString("id"));
//				jo.put("ratings", userInputResponseJSON.getJSONObject("ratings"));
//				jo.put("detail", userInputResponseJSON.getString("detail"));
//				jo.put("title", userInputResponseJSON.getString("title"));
//				jo.put("nickname", userInputResponseJSON.getString("nickname"));
//
//				SharedPreferences customerDataShared = getSharedPreferences("customerData", MODE_PRIVATE);
//				jo.put("customerId", customerDataShared.getString("customerId", ""));
//				Log.d("StoreCustomersReviewConnection", "data send");
//				String jsonAsString = jo.toString();
//				Log.d("jsonAsString data send is", jsonAsString);
//				Log.d("URL", configShared.getString("URL", ""));
//
//
//
//				PropertyInfo stringArrayPropertyInfo = new PropertyInfo();
//				stringArrayPropertyInfo.setName("attributes");
//				stringArrayPropertyInfo.setValue(jsonAsString);
//				stringArrayPropertyInfo.setType(jsonAsString.getClass());
//				mainRequest.addProperty(stringArrayPropertyInfo);
//				try {
//					while (true) {
//						try {
//							ht.call(NAMESPACE, requestEnvelop);
//							break;
//						} catch (IOException ex) {
//							Log.d("create account ",
//									"Io exception bufferedIOStream closed" + ex);
//						}
//					}
//				} catch (Exception e) {
//					Log.d("Amans Ex", e.getMessage());
//
//				}
//				try {
//					mainResponse = (Object) requestEnvelop.getResponse();
//				} catch (SoapFault e) {
//					Log.d("Exception sessionId", e.getMessage());
//					editor = configShared.edit();
//					editor.putString("SESSION_ID", "Session_Not_Loggin");
//					editor.commit();
//					(new StoreCustomersReviewConnection()).execute();
//					this.cancel(true);
//					return "no";
//				}
//				String mainResponseAsString = mainResponse.toString();
//				StoreCustomersReviewConnectionResponse = new JSONObject(mainResponseAsString);
//				Log.d("mainResponseAsString " + super.getClass().getName(), mainResponseAsString);
//				return "yes";
//			} catch (Exception e) {
//				Log.d("Exception in StoreCustomersReviewConnection", e.toString());
//				return "no";
//			}
//		}
//
//		protected void onPostExecute(Object backresult) {
//			super.onPostExecute(backresult);
//
//
//			if (StoreCustomersReviewConnectionResponse != null) try {
//				Toast.makeText(getApplicationContext(), StoreCustomersReviewConnectionResponse.getString("messsage"), 0).show();
//				/* reset all view for rating */
//
//				LinearLayout formLayout = (LinearLayout) findViewById(R.id.formLayout);
//				for (int noOfRatingBars = 0; noOfRatingBars < userReviewRatingID.length; noOfRatingBars++) {
//					RatingBar ratingBar = (RatingBar) formLayout.findViewWithTag("RatingBar" + noOfRatingBars);
//					LayerDrawable stars = (LayerDrawable) ratingBar.getProgressDrawable();
//					stars.getDrawable(2).setColorFilter(Color.parseColor("#FCAE24"), PorterDuff.Mode.SRC_ATOP);
//					ratingBar.setRating(0.0f);
//				}
//
//				((EditText) findViewById(R.id.reviewField)).setText("");
//				((EditText) findViewById(R.id.sammaryField)).setText("");
//				((EditText) findViewById(R.id.nicknameField)).setText("");
//				saveReviewProgress.dismiss();
//
//			} catch (JSONException e) {
//				Log.d("onPostExecute of " + getClass().getSimpleName(), e.getMessage());
//				// TODO Auto-generated catch block
//				e.printStackTrace();                                         trackException(e, ReviewActivity.this);
//			}
//		}
//	}

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}