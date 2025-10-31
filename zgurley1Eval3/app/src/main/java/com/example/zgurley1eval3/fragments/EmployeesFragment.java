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
import android.widget.ListView;

import java.util.ArrayList;
import java.util.HashSet;

import com.example.zgurley1eval3.R;
import com.example.zgurley1eval3.databinding.FragmentEmployeesBinding;
import com.example.zgurley1eval3.databinding.ListItemEmployeeBinding;
import com.example.zgurley1eval3.databinding.ListItemDepartmentBinding;
import com.example.zgurley1eval3.models.DataService;
import com.example.zgurley1eval3.models.Employee;

public class EmployeesFragment extends Fragment {

    public EmployeesFragment() {
        // Required empty public constructor
    }

    FragmentEmployeesBinding binding;
    EmployeeAdapter adapter;
    DepartmentAdapter departmentAdapter;

    boolean filtered = false;




    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEmployeesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    ArrayList<Employee> mEmployees = DataService.getEmployees();
    ArrayList<Employee> mFiltered;

    ArrayList<String> mDepartments;
    RecyclerView recyclerView;

    RecyclerView recyclerViewFilter;



    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Employees");

        HashSet<String> uniqueDepartmentSet = new HashSet<>();
        for (Employee employee : mEmployees) {
            uniqueDepartmentSet.add(employee.getDepartment());
        }

        mDepartments = new ArrayList<>(uniqueDepartmentSet);
        mDepartments.add(0, "All");

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new EmployeeAdapter();
        recyclerView.setAdapter(adapter);
        adapter.notifyDataSetChanged();

        recyclerViewFilter = binding.recyclerViewFilter;
        recyclerViewFilter.setHasFixedSize(true);
        recyclerViewFilter.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        departmentAdapter = new DepartmentAdapter();
        recyclerViewFilter.setAdapter(departmentAdapter);
        departmentAdapter.notifyDataSetChanged();




    }


    EmployeesListener mListener;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof EmployeesListener) {
            mListener = (EmployeesListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement EmployeesListener");
        }
    }



    public interface EmployeesListener {
        void onEmployeeSelected(Employee employee);
    }

    public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.EmployeeViewHolder> {


        @NonNull
        @Override
        public EmployeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemEmployeeBinding binding = ListItemEmployeeBinding.inflate(getLayoutInflater(), parent, false);
            return new EmployeeViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull EmployeeViewHolder holder, int position) {
            if (!filtered) {
                Employee employee = mEmployees.get(position);
                holder.setupUI(employee);
            } else {
                Employee employee = mFiltered.get(position);
                holder.setupUI(employee);
            }
        }

        @Override
        public int getItemCount() {
            if (!filtered) {
                return mEmployees.size();
            } else {
                return mFiltered.size();
            }

        }

        class EmployeeViewHolder extends RecyclerView.ViewHolder {
            ListItemEmployeeBinding mBinding;
            public EmployeeViewHolder(ListItemEmployeeBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(Employee employee) {
                mBinding.textViewName.setText(employee.getName());
                mBinding.textViewDepartment.setText(employee.getDepartment());

                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.onEmployeeSelected(employee);
                    }
                });
            }
        }
    }



    public class DepartmentAdapter extends RecyclerView.Adapter<DepartmentAdapter.DepartmentViewHolder> {


        @NonNull
        @Override
        public DepartmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemDepartmentBinding binding = ListItemDepartmentBinding.inflate(getLayoutInflater(), parent, false);
            return new DepartmentViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull DepartmentViewHolder holder, int position) {
            String department = mDepartments.get(position);
            holder.setupUI(department);
        }

        @Override
        public int getItemCount() {
            return mDepartments.size();
        }

        class DepartmentViewHolder extends RecyclerView.ViewHolder {
            ListItemDepartmentBinding mBinding;

            public DepartmentViewHolder(ListItemDepartmentBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void setupUI(String department) {
                mBinding.textViewDepartmentName.setText(department);


                ArrayList<Employee> filterList = new ArrayList<>();
                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if(department.equals("All")) {
                            filterList.addAll(mEmployees);
                        }
                        for (Employee e: mEmployees){
                            if (e.getDepartment().equals(department)) {
                                filterList.add(e);
                            }
                        }

                        mFiltered = filterList;
                        filtered = true;
                        recyclerView = binding.recyclerView;

                        adapter = new EmployeeAdapter();
                        recyclerView.setAdapter(adapter);

                    }
                });

            }
        }
    }
}