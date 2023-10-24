package com.gp.customer.adapters;

import android.content.Context;

import androidx.databinding.DataBindingUtil;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.gp.customer.R;
import com.gp.customer.SweetAlertDialogUtil;
import com.gp.customer.connection.RetrofitCalls;
import com.gp.customer.databinding.ItemMultipleProfileLayoutBinding;
import com.gp.customer.helper.Helper;
import com.gp.customer.model.MultipleProfileData;
import com.gp.customer.model.dashboard.Profiles;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MultipleProfileListAdapter extends RecyclerView.Adapter<MultipleProfileListAdapter.MyViewholder> implements Callback<Profiles> {

    private final SweetAlertDialogUtil dialog;
    private Context mContext;
    private ArrayList<MultipleProfileData.UsersBean> mProfilesArrayList;
    private OnItemClickListner listner;
    private String isFrom;
    private int selectedPosition = -1;

    public MultipleProfileListAdapter(Context context, ArrayList<MultipleProfileData.UsersBean> profilesArrayList, OnItemClickListner listner, String isFrom) {
        mContext = context;
        mProfilesArrayList = profilesArrayList;
        this.listner = listner;
        this.isFrom = isFrom;
        dialog = new SweetAlertDialogUtil(mContext);


    }

    @Override
    public MyViewholder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        ItemMultipleProfileLayoutBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_multiple_profile_layout, parent, false);


        return new MyViewholder(binding);
    }

    @Override
    public void onBindViewHolder(MyViewholder holder, int position) {
        if (isFrom.equalsIgnoreCase("billing")) {
//            holder.mBinding.rbSelect.setVisibility(View.VISIBLE);
            holder.mBinding.edit.setVisibility(View.VISIBLE);
            holder.mBinding.llMain.setBackground(ContextCompat.getDrawable(mContext, mProfilesArrayList.get(position).isSelect() ? R.drawable.multiprofile_select : R.drawable.multiprofile_unselect));

        } else {
//            holder.mBinding.rbSelect.setVisibility(View.INVISIBLE);
            holder.mBinding.delete.setVisibility(View.VISIBLE);
        }
//        holder.mBinding.rbSelect.setChecked(mProfilesArrayList.get(position).isSelect());
        holder.mBinding.profileName.setText(mProfilesArrayList.get(position).getProfile_name());
        StringBuilder sbname = new StringBuilder();
        sbname.append(mProfilesArrayList.get(position).getS_firstname()).append(" ").append(mProfilesArrayList.get(position).getS_lastname());
        holder.mBinding.name.setText(sbname.toString());
        StringBuilder sbAddress = new StringBuilder();
        if (mProfilesArrayList.get(position).getS_address() != null && !mProfilesArrayList.get(position).getS_address().isEmpty())
            holder.mBinding.tvSAddress.setText(mProfilesArrayList.get(position).getS_address());
        sbAddress.append(mProfilesArrayList.get(position).getS_address()).append(", ");

        if (mProfilesArrayList.get(position).getS_address_2() != null && !mProfilesArrayList.get(position).getS_address_2().isEmpty())
            holder.mBinding.tvSAddress2.setText(mProfilesArrayList.get(position).getS_address_2());

        if (mProfilesArrayList.get(position).getS_city() != null && !mProfilesArrayList.get(position).getS_city().isEmpty()) {
            holder.mBinding.tvSCity.setText(mProfilesArrayList.get(position).getS_city());
            sbAddress.append(mProfilesArrayList.get(position).getS_city()).append(", ");
        }

        if (mProfilesArrayList.get(position).getS_state() != null && !mProfilesArrayList.get(position).getS_state().isEmpty()) {
            holder.mBinding.tvSState.setText(mProfilesArrayList.get(position).getS_state_descr());
        }

        if (mProfilesArrayList.get(position).getS_state_descr() != null && !mProfilesArrayList.get(position).getS_state_descr().isEmpty())
            sbAddress.append(mProfilesArrayList.get(position).getS_state_descr()).append(", ");

        if (mProfilesArrayList.get(position).getS_country_descr() != null && !mProfilesArrayList.get(position).getS_country_descr().isEmpty())
            sbAddress.append(mProfilesArrayList.get(position).getS_country_descr()).append(", ");

        if (mProfilesArrayList.get(position).getS_zipcode() != null && !mProfilesArrayList.get(position).getS_zipcode().isEmpty())
            sbAddress.append(mProfilesArrayList.get(position).getS_zipcode());

        holder.mBinding.address.setText(sbAddress.toString());
        holder.mBinding.phone.setText(mProfilesArrayList.get(position).getS_phone());
        holder.mBinding.edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listner.onEditClick(mProfilesArrayList.get(holder.getAdapterPosition()));

            }
        });
        if (mProfilesArrayList.get(position).getProfile_type().equalsIgnoreCase("P")) {
            holder.mBinding.delete.setVisibility(View.GONE);
        } else {
            holder.mBinding.delete.setVisibility(View.VISIBLE);
        }
        holder.mBinding.delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.loading(mContext.getString(R.string.please_wait));
                selectedPosition = holder.getAdapterPosition();
                RetrofitCalls.deleteMultiProfile(mContext, MultipleProfileListAdapter.this, mProfilesArrayList.get(holder.getAdapterPosition()).getProfile_id());
            }
        });

      /*  holder.mBinding.rbSelect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (int i = 0; i < mProfilesArrayList.size(); i++) {
                    mProfilesArrayList.get(i).setSelect(false);
                }
                mProfilesArrayList.get(holder.getAdapterPosition()).setSelect(true);
                notifyDataSetChanged();
            }
        });*/
        holder.mBinding.llMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isFrom.equalsIgnoreCase("billing")) {
                    for (int i = 0; i < mProfilesArrayList.size(); i++) {
                        mProfilesArrayList.get(i).setSelect(false);
                    }
                    mProfilesArrayList.get(holder.getAdapterPosition()).setSelect(true);
                    notifyDataSetChanged();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mProfilesArrayList.size();
    }

    @Override
    public void onResponse(Call<Profiles> call, Response<Profiles> response) {
        if (dialog != null) {
            dialog.dismiss();

        }
        if (response.body() != null) {
            if (selectedPosition != -1) {
                mProfilesArrayList.remove(selectedPosition);
                notifyDataSetChanged();
            }
        } else {
            Helper.showErrorToast(mContext, response.message());
        }
    }

    @Override
    public void onFailure(Call<Profiles> call, Throwable t) {

    }

    public interface OnItemClickListner {
        void onEditClick(MultipleProfileData.UsersBean usersBean);
    }

    public class MyViewholder extends RecyclerView.ViewHolder {
        ItemMultipleProfileLayoutBinding mBinding;

        public MyViewholder(ItemMultipleProfileLayoutBinding binding) {
            super(binding.getRoot());
            this.mBinding = binding;
        }
    }
}
