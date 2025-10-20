package edu.charlotte.assignment10.fragments;

import static java.util.Arrays.asList;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import edu.charlotte.assignment10.databinding.FragmentUsersBinding;
import edu.charlotte.assignment10.databinding.ListItemUserBinding;
import edu.charlotte.assignment10.models.Data;
import edu.charlotte.assignment10.models.Mood;
import edu.charlotte.assignment10.models.User;

public class UsersFragment extends Fragment {
    public UsersFragment() {
        // Required empty public constructor
    }

    FragmentUsersBinding binding;
    ArrayList<User> mUsers = new ArrayList<>();

    RecyclerView recyclerView;
    UsersAdapter usersAdapter;

    String sortString;
    String filterString;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentUsersBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (sortString != null) {
            binding.textViewSort.setText(sortString);
        }
        getActivity().setTitle("Users");
        mUsers = mListener.getAllUsers();
        binding.buttonClearAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mListener.clearAll();
            }
        });

        binding.buttonAddNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                mListener.gotoAddNew();
            }
        });

        binding.imageViewSort.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoSortSelection();
            }
        });

        binding.imageViewFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoFilterSelection();
            }
        });

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        usersAdapter = new UsersFragment.UsersAdapter();
        recyclerView.setAdapter(usersAdapter);
        usersAdapter.notifyDataSetChanged();

    }

    UsersListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            mListener = (UsersListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement UsersListener");
        }
    }

    public interface UsersListener{
        void clearAll();
        void gotoAddNew();
        ArrayList<User> getAllUsers();
        void gotoUserProfile(User user);
        void gotoSortSelection();
        void gotoFilterSelection();
    }

    public void applySort(@Nullable String criteria) {

        if (criteria == null) {
            mUsers.clear();
            mUsers = mListener.getAllUsers();
            usersAdapter.notifyDataSetChanged();
            sortString = "No Sort";
            return;
        }

        if (criteria.equals("AgeAsc")) {
            String[] ageOrder = Data.getAgeGroups();
            ArrayList<String> ageList = new ArrayList<>(java.util.Arrays.asList(ageOrder)); // chatGPT method to search for index

            mUsers.sort(new Comparator<User>() {
                @Override
                public int compare(User o1, User o2) {
                    int index1 = ageList.indexOf(o1.getAgeGroup());
                    int index2 = ageList.indexOf(o2.getAgeGroup());
                    return Integer.compare(index1, index2);
                }
            });

            usersAdapter.notifyDataSetChanged();
            sortString = "Age (ASC)";
            return;
        }

        if (criteria.equals("AgeDesc")) {
            String[] ageOrder = Data.getAgeGroups();
            ArrayList<String> ageList = new ArrayList<>(java.util.Arrays.asList(ageOrder)); // chatGPT method to search for index

            mUsers.sort(new Comparator<User>() {
                @Override
                public int compare(User o1, User o2) {
                    int index1 = ageList.indexOf(o1.getAgeGroup());
                    int index2 = ageList.indexOf(o2.getAgeGroup());
                    return Integer.compare(index2, index1);
                }
            });

            usersAdapter.notifyDataSetChanged();
            sortString = "Age (DESC)";
            return;
        }

        if (criteria.equals("FeelingAsc")) {
            Mood[] moodOrder = Data.getMoods();
            ArrayList<Mood> moodList = new ArrayList<>(java.util.Arrays.asList(moodOrder));

            mUsers.sort(new Comparator<User>() {
                @Override
                public int compare(User o1, User o2) {
                    int index1 = moodList.indexOf(o1.getMood());
                    int index2 = moodList.indexOf(o2.getMood());
                    return Integer.compare(index1, index2);
                }
            });

            usersAdapter.notifyDataSetChanged();
            sortString = "Feeling (ASC)";
            return;
        }

        if (criteria.equals("FeelingDesc")) {
            Mood[] moodOrder = Data.getMoods();
            ArrayList<Mood> moodList = new ArrayList<>(java.util.Arrays.asList(moodOrder));

            mUsers.sort(new Comparator<User>() {
                @Override
                public int compare(User o1, User o2) {
                    int index1 = moodList.indexOf(o1.getMood());
                    int index2 = moodList.indexOf(o2.getMood());
                    return Integer.compare(index2, index1);
                }
            });

            usersAdapter.notifyDataSetChanged();
            sortString = "Feeling (DESC)";
            return;
        }

        if (criteria.equals("NameAsc")) {
            mUsers.sort(new Comparator<User>() {
                @Override
                public int compare(User o1, User o2) {
                    return o1.getName().compareTo(o2.getName());
                }
            });
            usersAdapter.notifyDataSetChanged();
            sortString = "Name (ASC)";
            return;

        }

        if (criteria.equals("NameDesc")) {
            mUsers.sort(new Comparator<User>() {
                @Override
                public int compare(User o1, User o2) {
                    return o2.getName().compareTo(o1.getName());
                }
            });
            usersAdapter.notifyDataSetChanged();
            sortString = "Name (DESC)";
            return;
        }
    }

    class UsersAdapter extends RecyclerView.Adapter<UsersAdapter.UsersViewHolder> {

        @NonNull
        @Override
        public UsersViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemUserBinding binding = ListItemUserBinding.inflate(getLayoutInflater(), parent, false);
            return new UsersViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull UsersViewHolder holder, int position) {
            User user = mUsers.get(position);
            holder.SetupUI(user);
        }

        @Override
        public int getItemCount() {
            return mUsers.size();
        }

        class UsersViewHolder extends RecyclerView.ViewHolder {
            ListItemUserBinding mBinding;

            public UsersViewHolder(ListItemUserBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }

            public void SetupUI(User user) {
                mBinding.imageViewUserMood.setImageResource(user.getMood().getImageResourceId());
                mBinding.textViewUserName.setText(user.getName());
                mBinding.textViewUserAgeGroup.setText(user.getAgeGroup());
                mBinding.getRoot().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mListener.gotoUserProfile(user);
                    }
                });
            }
        }


    }

}