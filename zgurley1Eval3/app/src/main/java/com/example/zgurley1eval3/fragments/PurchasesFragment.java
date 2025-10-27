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

import com.example.zgurley1eval3.R;
import com.example.zgurley1eval3.databinding.FragmentPurchasesBinding;
import com.example.zgurley1eval3.databinding.ListItemEmployeeBinding;
import com.example.zgurley1eval3.databinding.ListItemPurchaseBinding;
import com.example.zgurley1eval3.models.Employee;
import com.example.zgurley1eval3.models.Item;
import com.example.zgurley1eval3.models.Purchase;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;

public class PurchasesFragment extends Fragment {
    private static final String ARG_PARAM_EMPLOYEE = "ARG_PARAM_EMPLOYEE";
    Employee mEmployee;
    ArrayList<Purchase> mPurchases = new ArrayList<>();
    RecyclerView recyclerView;
    PurchasesAdapter adapter;

    public PurchasesFragment() {
        // Required empty public constructor
    }

    public static PurchasesFragment newInstance(Employee employee) {
        PurchasesFragment fragment = new PurchasesFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_EMPLOYEE, employee);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mEmployee = (Employee) getArguments().getSerializable(ARG_PARAM_EMPLOYEE);
        }
    }

    FragmentPurchasesBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPurchasesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Purchases of " + mEmployee.getName());
        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.onCancelSelected();
            }
        });
        mPurchases = mEmployee.getPurchases();

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PurchasesAdapter();
        recyclerView.setAdapter(adapter);
        adapter.notifyDataSetChanged();


        binding.imageViewAsc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.textViewSortedBy.setText("Sorted BY: Total (ASC)");
                mPurchases.sort(new Comparator<Purchase>() {
                    @Override
                    public int compare(Purchase o1, Purchase o2) {
                        return (int) (o1.getPurchaseAmount()-o2.getPurchaseAmount());
                    }
                });

                adapter.notifyDataSetChanged();

            }
        });

        binding.imageViewDesc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.textViewSortedBy.setText("Sorted BY: Total (DESC)");

                mPurchases.sort(new Comparator<Purchase>() {
                    @Override
                    public int compare(Purchase o1, Purchase o2) {
                        return (int) ((-1)*(o1.getPurchaseAmount()-o2.getPurchaseAmount()));
                    }
                });

                adapter.notifyDataSetChanged();
            }
        });
    }

    PurchasesListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof PurchasesListener) {
            mListener = (PurchasesListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement PurchasesListener");
        }
    }

    public interface PurchasesListener {
        void onPurchaseSelected(Purchase purchase);
        void onCancelSelected();
    }

    public class PurchasesAdapter extends RecyclerView.Adapter<PurchasesAdapter.PurchaseViewHolder> {

        @NonNull
        @Override
        public PurchaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemPurchaseBinding binding = ListItemPurchaseBinding.inflate(getLayoutInflater(), parent, false);
            return  new PurchaseViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull PurchaseViewHolder holder, int position) {
            Purchase purchase = mPurchases.get(position);
            holder.setupUI(purchase);
        }

        @Override
        public int getItemCount() {
            return mPurchases.size();
        }

        class PurchaseViewHolder extends RecyclerView.ViewHolder {
            ListItemPurchaseBinding mBinding;
            public PurchaseViewHolder(ListItemPurchaseBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(Purchase purchase) {
                //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/DD/YYYY");

                mBinding.textViewDate.setText(purchase.getPurchaseDate().toString());
                ArrayList<Item> mItems = new ArrayList<>();
                mItems = purchase.getItems();
                double purchaseAmount = 0.0;

                for (int i = 0; i < mItems.size(); i++) {
                    purchaseAmount += (mItems.get(i).getPrice() * mItems.get(i).getQuantity());
                }
                purchase.setPurchaseAmount(purchaseAmount);
                String formattedAmount = String.format("%.2f", purchaseAmount);

                mBinding.textViewAmount.setText(formattedAmount);
                mBinding.textViewCount.setText(String.valueOf(mItems.size()));



                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.onPurchaseSelected(purchase);
                    }
                });
            }
        }
    }

}