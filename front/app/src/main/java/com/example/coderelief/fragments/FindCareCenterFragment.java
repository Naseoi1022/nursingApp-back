package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;
import com.example.coderelief.adapters.CareCenterAdapter;
import com.example.coderelief.models.CareCenter;
import com.example.coderelief.models.Institution;
import com.example.coderelief.api.ApiClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FindCareCenterFragment extends Fragment implements CareCenterAdapter.OnCareCenterActionListener {
    
    private RecyclerView recyclerViewCareCenters;
    private CareCenterAdapter careCenterAdapter;
    private List<CareCenter> careCenters;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_find_care_center, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        setupRecyclerView();
        loadSampleCareCenters();
    }
    
    private void initViews(View view) {
        recyclerViewCareCenters = view.findViewById(R.id.recycler_view_care_centers);
    }
    
    private void setupRecyclerView() {
        careCenterAdapter = new CareCenterAdapter(this);
        recyclerViewCareCenters.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewCareCenters.setAdapter(careCenterAdapter);
    }
    
    private void loadSampleCareCenters() {
        // API에서 실제 데이터 로드
        loadCareCentersFromApi();
    }
    
    private void loadCareCentersFromApi() {
        // Spring Boot 백엔드에서 기관 목록 조회
        ApiClient.getApiService().getInstitutions()
                .enqueue(new Callback<List<Institution>>() {
                    @Override
                    public void onResponse(Call<List<Institution>> call, Response<List<Institution>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            List<Institution> institutions = response.body();
                            careCenters = new ArrayList<>();
                            
                            // Institution을 CareCenter로 변환
                            for (Institution institution : institutions) {
                                CareCenter careCenter = new CareCenter(
                                    institution.getInstitutionId(),
                                    institution.getName(),
                                    institution.getAddress(),
                                    institution.getPhone(),
                                    institution.getRating() != null ? institution.getRating().doubleValue() : 0.0
                                );
                                careCenters.add(careCenter);
                            }
                            
                            careCenterAdapter.updateCareCenters(careCenters);
                        } else {
                            // API 실패 시 하드코딩된 데이터로 폴백
                            loadFallbackData();
                        }
                    }
                    
                    @Override
                    public void onFailure(Call<List<Institution>> call, Throwable t) {
                        // 네트워크 오류 시 하드코딩된 데이터로 폴백
                        loadFallbackData();
                    }
                });
    }
    
    private void loadFallbackData() {
        // API 실패 시 사용할 폴백 데이터
        careCenters = new ArrayList<>();
        careCenters.add(new CareCenter(1L, "서울 요양원", "서울시 강남구 역삼동 123-45", "02-1234-5678", 0.8));
        careCenters.add(new CareCenter(2L, "행복한 요양원", "서울시 서초구 서초동 456-78", "02-2345-6789", 1.2));
        careCenters.add(new CareCenter(3L, "사랑의 요양원", "서울시 송파구 잠실동 789-12", "02-3456-7890", 2.1));
        
        careCenterAdapter.updateCareCenters(careCenters);
    }
    
    // CareCenterAdapter.OnCareCenterActionListener 구현
    @Override
    public void onCareCenterDetailClick(CareCenter careCenter) {
        CareCenterInfoFragment fragment = new CareCenterInfoFragment();
        Bundle args = new Bundle();
        args.putLong("institution_id", careCenter.getInstitutionId());
        args.putString("care_center_name", careCenter.getName());
        fragment.setArguments(args);
        
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
}