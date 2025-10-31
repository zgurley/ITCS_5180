package com.example.zgurley1eval3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.zgurley1eval3.fragments.EmployeesFragment;
import com.example.zgurley1eval3.fragments.PurchaseDetailsFragment;
import com.example.zgurley1eval3.fragments.PurchasesFragment;
import com.example.zgurley1eval3.models.DataService;
import com.example.zgurley1eval3.models.Employee;
import com.example.zgurley1eval3.models.Purchase;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements EmployeesFragment.EmployeesListener, PurchasesFragment.PurchasesListener, PurchaseDetailsFragment.PurchaseDetailsListener {

    ArrayList<Employee> mEmployees = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        mEmployees = DataService.getEmployees();
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new EmployeesFragment())
                .commit();
    }

    @Override
    public void onEmployeeSelected(Employee employee) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, PurchasesFragment.newInstance(employee))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void onPurchaseSelected(Purchase purchase) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, PurchaseDetailsFragment.newInstance(purchase))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void onCancelSelected() {
        getSupportFragmentManager().popBackStack();
    }
}