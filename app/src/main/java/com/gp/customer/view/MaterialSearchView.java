package com.gp.customer.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;

import androidx.databinding.DataBindingUtil;

import android.os.Build;
import android.speech.RecognizerIntent;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import com.gp.customer.R;
import com.gp.customer.activity.CategoryActivity;
import com.gp.customer.activity.MainActivity;
import com.gp.customer.adapters.SearchSuggestionTagAdapter;
import com.gp.customer.connection.CustomSubscriber;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.MaterialSearchViewBinding;
import com.gp.customer.handler.MaterialSearchViewHandler;
import com.gp.customer.helper.AnimationHelper;
import com.gp.customer.model.SearchSuggestionModel;
import com.gp.customer.utility.BindingAdapterUtils;
import com.gp.customer.utility.Utils;

import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class MaterialSearchView extends FrameLayout {

    public static final int RC_CODE = 42;
    @SuppressWarnings("unused")
    private static final String TAG = "MaterialSearchView";
    private static final int MAX_VOICE_RESULTS = 1;
    public MaterialSearchViewBinding mBinding;
    private Context mContext;
    private boolean mOpen;
    private CharSequence mCurrentQuery;
    private SearchSuggestionTagAdapter mSearchSuggestionTagAdapter;
    private RecyclerView.OnScrollListener listener = new RecyclerView.OnScrollListener() {
        @Override
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
        }

        @Override
        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            int lastCompletelyVisibleItemPosition = 0;
            lastCompletelyVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findLastVisibleItemPosition();

            if (lastCompletelyVisibleItemPosition == mSearchSuggestionTagAdapter.maxLoadedProduct - 1
                    && mSearchSuggestionTagAdapter.maxLoadedProduct < mSearchSuggestionTagAdapter.getAllSearchData().size()) {
                if (mSearchSuggestionTagAdapter.maxLoadedProduct + 10 < mSearchSuggestionTagAdapter.getAllSearchData().size()) {
                    mSearchSuggestionTagAdapter.maxLoadedProduct += 10;
                } else {
                    mSearchSuggestionTagAdapter.maxLoadedProduct += mSearchSuggestionTagAdapter.getAllSearchData().size();
                }
                mSearchSuggestionTagAdapter.notifyDataSetChanged();
            }
        }
    };

    public MaterialSearchView(Context context) {
        this(context, null);
    }

    public MaterialSearchView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MaterialSearchView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mContext = context;
        initializeView();
    }


    private void initializeView() {
        mBinding = DataBindingUtil.inflate(LayoutInflater.from(mContext), R.layout.material_search_view, this, true);
        mBinding.setHandler(new MaterialSearchViewHandler(this));
        initSearchView();
    }


    private void initSearchView() {
        mBinding.etSearch.setOnEditorActionListener((v, actionId, event) -> {
            onSubmitQuery();
            return true;
        });


        mBinding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
                try {
                    if (!charSequence.toString().isEmpty() && charSequence.length() >= /*(mContext instanceof MainActivity ? ((MainActivity) mContext).mHomePageResponseDataObject.getMinQueryLength() :*/ 1) {
                        RetrofitCalls.getSearchSuggestionRX(mContext, charSequence.toString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new CustomSubscriber<SearchSuggestionModel>(mContext) {
                            @Override
                            public void onNext(SearchSuggestionModel searchSuggestionResponse) {
                                super.onNext(searchSuggestionResponse);
//                                mBinding.setData(searchSuggestionResponse);
                                if (mBinding.suggestionTagsRv.getAdapter() == null) {
                                    Log.d(TAG, "onNext: " + searchSuggestionResponse.getSearchData().size());
                                    mBinding.suggestionTagsRv.addItemDecoration(new DividerItemDecoration(mContext, LinearLayout.VERTICAL));
                                    mSearchSuggestionTagAdapter = new SearchSuggestionTagAdapter(mContext, searchSuggestionResponse.getSearchData());
                                    mBinding.suggestionTagsRv.setNestedScrollingEnabled(false);
                                    mBinding.suggestionTagsRv.setAdapter(mSearchSuggestionTagAdapter);
                                    mBinding.suggestionTagsRv.addOnScrollListener(listener);
                                } else {
                                    mSearchSuggestionTagAdapter.maxLoadedProduct = 25;
                                    ((SearchSuggestionTagAdapter) mBinding.suggestionTagsRv.getAdapter()).updateData(searchSuggestionResponse.getSearchData());
                                }
                            }

                            @Override
                            public void onError(Throwable t) {
                                t.printStackTrace();
                            }
                        });
                    }
                    MaterialSearchView.this.onTextChanged(charSequence);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        mBinding.etSearch.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                Utils.showKeyboard(mBinding.etSearch);
                showSuggestions();
            }
        });
    }

    private void onTextChanged(@SuppressWarnings("UnusedParameters") CharSequence newText) {
        mCurrentQuery = mBinding.etSearch.getText();
        if (TextUtils.isEmpty(mCurrentQuery)) {
            displayVoiceButton(true);
            displayClearButton(false);
        } else {
            displayVoiceButton(false);
            displayClearButton(true);
        }
    }

    private void onSubmitQuery() {
        CharSequence query = mBinding.etSearch.getText();
        if (query != null && TextUtils.getTrimmedLength(query) > 0) {
            Intent intent = new Intent(mContext, CategoryActivity.class);
            intent.setAction(Intent.ACTION_SEARCH);
            intent.putExtra(SearchManager.QUERY, query.toString());
            mContext.startActivity(intent);
            closeSearch();
            mBinding.etSearch.setText("");
        }
    }

    public void setQuery(CharSequence query, boolean submit) {
        if (query != null) {
            BindingAdapterUtils.setLoadHtmlText(mBinding.etSearch, query.toString());
            mBinding.etSearch.setSelection(mBinding.etSearch.length());
            mCurrentQuery = query;
        }

        if (submit && !TextUtils.isEmpty(query)) {
            onSubmitQuery();
        }
    }

    public void closeSearch() {
        if (!mOpen) {
            return;
        }
        mBinding.etSearch.setText("");
        dismissSuggestions();
        clearFocus();
        AnimatorListenerAdapter listenerAdapter = new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                mBinding.searchLayout.setVisibility(View.GONE);
            }
        };

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            AnimationHelper.circleHideView(mBinding.searchBar, listenerAdapter);
        } else {
            AnimationHelper.fadeOutView(mBinding.searchLayout);
        }
        mOpen = false;

        if (mContext instanceof MainActivity) {
            ((MainActivity) mContext).onSearchClosed();
        }


    }

    public void onVoiceClicked() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, getContext().getString(R.string.speak_for_an_item));
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, MAX_VOICE_RESULTS); // Quantity of results we want to receive

        if (mContext instanceof MainActivity) {
            ((MainActivity) mContext).startActivityForResult(intent, RC_CODE);
        }
    }

    public void openSearch() {
        if (mOpen) {
            return;
        }
        mBinding.etSearch.setText("");
        mBinding.etSearch.requestFocus();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            mBinding.searchLayout.setVisibility(View.VISIBLE);
            AnimationHelper.circleRevealView(mBinding.searchBar);
        } else {
            AnimationHelper.fadeInView(mBinding.searchLayout);
        }

        if (mContext instanceof MainActivity) {
            ((MainActivity) mContext).onSearchOpened();
        }
        mOpen = true;
    }

    public boolean isOpen() {
        return mOpen;
    }

    private void displayVoiceButton(boolean display) {
        if (display && Utils.isVoiceAvailable(mContext)) {
            mBinding.actionVoice.setVisibility(View.VISIBLE);
        } else {
            mBinding.actionVoice.setVisibility(View.GONE);
        }
    }

    private void displayClearButton(boolean display) {
        mBinding.actionClear.setVisibility(display ? View.VISIBLE : View.GONE);
    }

    private void showSuggestions() {
        mBinding.suggestionTagsRv.setVisibility(View.VISIBLE);
    }

    private void dismissSuggestions() {
        mBinding.suggestionTagsRv.setVisibility(View.GONE);
    }

}
