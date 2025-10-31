package com.example.zgurley1eval3.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.zgurley1eval3.databinding.FragmentPurchaseDetailsBinding;
import com.example.zgurley1eval3.databinding.ListItemPurchaseBinding;
import com.example.zgurley1eval3.models.Item;
import com.example.zgurley1eval3.models.Purchase;

import java.util.ArrayList;

public class PurchaseDetailsFragment extends Fragment {
    private static final String ARG_PARAM_PURCHASE = "ARG_PARAM_PURCHASE";
    private Purchase mPurchase;
    ArrayList<Item> mItems = new ArrayList<>();
    RecyclerView recyclerView;
    PurchaseDetailsAdapter adapter;

    double totalPurchaseAmount = 0.0;
    int totalPurchaseQuantity = 0;

    public PurchaseDetailsFragment() {
        // Required empty public constructor
    }

    public static PurchaseDetailsFragment newInstance(Purchase purchase) {
        PurchaseDetailsFragment fragment = new PurchaseDetailsFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_PURCHASE, purchase);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mPurchase = (Purchase) getArguments().getSerializable(ARG_PARAM_PURCHASE);
        }
    }

    FragmentPurchaseDetailsBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPurchaseDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Purchase Details");
        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.onCancelSelected();
            }
        });

        mItems = mPurchase.getItems();

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PurchaseDetailsAdapter();
        recyclerView.setAdapter(adapter);
        adapter.notifyDataSetChanged();



        for (int i = 0; i < mItems.size(); i++) {
            totalPurchaseAmount += (mItems.get(i).getPrice() * mItems.get(i).getQuantity());
            totalPurchaseQuantity += mItems.get(i).getQuantity();
        }
        binding.textViewQuantity.setText("Quantity: " + totalPurchaseQuantity + " items");
        String formattedTotalAmount = String.format("%.2f", totalPurchaseAmount);
        binding.textViewTotal.setText("Total: $" + formattedTotalAmount);
    }

    PurchaseDetailsListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof PurchaseDetailsListener) {
            mListener = (PurchaseDetailsListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement PurchaseDetailsListener");
        }
    }

    public interface PurchaseDetailsListener {
        void onCancelSelected();
    }


    public class PurchaseDetailsAdapter extends RecyclerView.Adapter<PurchaseDetailsAdapter.PurchaseDetailViewHolder> {

        @NonNull
        @Override
        public PurchaseDetailViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemPurchaseBinding binding = ListItemPurchaseBinding.inflate(getLayoutInflater(), parent, false);
            return new PurchaseDetailViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull PurchaseDetailViewHolder holder, int position) {
            Item item = mItems.get(position);
            holder.setupUI(item);

        }

        @Override
        public int getItemCount() {
            return mItems.size();
        }

        class PurchaseDetailViewHolder extends RecyclerView.ViewHolder {

            ListItemPurchaseBinding mBinding;
            public PurchaseDetailViewHolder(ListItemPurchaseBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(Item item) {

                mBinding.textViewDate.setText(item.getItemName());
                mBinding.textViewAmount.setText("$" + item.getPrice() + " x" + item.getQuantity());

                double purchaseAmount = item.getPrice() * item.getQuantity();

                String formattedAmount = String.format("%.2f", purchaseAmount);

                mBinding.textViewCount.setText("$ " + formattedAmount);



            }
        }
    }

}