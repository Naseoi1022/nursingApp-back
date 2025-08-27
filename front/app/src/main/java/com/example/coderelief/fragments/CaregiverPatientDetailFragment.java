package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;
import com.example.coderelief.models.Patient;
import com.example.coderelief.api.ApiClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CaregiverPatientDetailFragment extends Fragment {
    
    private TextView tvTitle, tvPatientName, tvPatientInfo;
    private Button btnMealRecord, btnActivityRecord, btnNewsWrite, btnIndividualNotice;
    
    private String patientName;
    private String userRole;
    private Long patientId; // patientId 필드 추가
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_caregiver_patient_detail, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getArgumentsData();
        loadPatientInfo();
        setupClickListeners();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tvPatientName = view.findViewById(R.id.tv_patient_name);
        tvPatientInfo = view.findViewById(R.id.tv_patient_info);
        btnMealRecord = view.findViewById(R.id.btn_meal_record);
        btnActivityRecord = view.findViewById(R.id.btn_activity_record);
        btnNewsWrite = view.findViewById(R.id.btn_news_write);
        btnIndividualNotice = view.findViewById(R.id.btn_individual_notice);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            patientName = args.getString("patient_name", "환자");
            patientId = args.getLong("patient_id", 0L); // patient_id 추가
            userRole = args.getString("user_role", "caregiver");
        } else {
            patientName = "환자";
            patientId = 0L;
            userRole = "caregiver";
        }
    }
    
    private void loadPatientInfo() {
        tvTitle.setText("환자 상세 정보");
        tvPatientName.setText(patientName);
        
        // API에서 실제 환자 정보 로드
        loadPatientInfoFromApi();
    }
    
    private void loadPatientInfoFromApi() {
        // patientId가 유효한 경우에만 API 호출
        if (patientId != null && patientId > 0L) {
            ApiClient.getApiService().getPatientById(patientId)
                    .enqueue(new Callback<Patient>() {
                        @Override
                        public void onResponse(Call<Patient> call, Response<Patient> response) {
                            if (response.isSuccessful() && response.body() != null) {
                                Patient patient = response.body();
                                displayPatientInfo(patient);
                            } else {
                                // API 실패 시 하드코딩된 데이터로 폴백
                                loadFallbackData();
                            }
                        }
                        
                        @Override
                        public void onFailure(Call<Patient> call, Throwable t) {
                            // 네트워크 오류 시 하드코딩된 데이터로 폴백
                            loadFallbackData();
                        }
                    });
        } else {
            // patientId가 없는 경우 폴백 데이터 사용
            loadFallbackData();
        }
    }
    
    private void displayPatientInfo(Patient patient) {
        String patientInfo = String.format(
            "나이: %d세\n방호실: %s\n요양등급: %s\n입소일: %s\n보호자: %s\n연락처: %s",
            patient.getAge() != null ? patient.getAge() : 0,
            patient.getRoomNumber() != null ? patient.getRoomNumber() : "-",
            patient.getCareLevel() != null ? patient.getCareLevel() : "-",
            patient.getAdmissionDate() != null ? patient.getAdmissionDate().toString() : "-",
            "보호자", // TODO: Guardian 정보 추가
            "-" // TODO: Guardian 연락처 추가
        );
        
        tvPatientInfo.setText(patientInfo);
    }
    
    private Long getPatientIdFromName(String name) {
        // TODO: 실제 구현에서는 이름으로 환자 ID를 찾는 로직 구현
        // 현재는 하드코딩된 매핑 사용
        switch (name) {
            case "김영희": return 1L;
            case "박철수": return 2L;
            case "이미영": return 3L;
            default: return null;
        }
    }
    
    private void loadFallbackData() {
        // 하드코딩된 데이터 제거 - 기본 메시지만 표시
        String patientInfo = "환자 정보를 불러올 수 없습니다.\n관리자에게 문의하세요.";
        tvPatientInfo.setText(patientInfo);
    }
    
    private void setupClickListeners() {
        btnMealRecord.setOnClickListener(v -> {
            CaregiverMealRecordFragment fragment = new CaregiverMealRecordFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putLong("patient_id", patientId); // patient_id 추가
            args.putString("user_role", userRole);
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnActivityRecord.setOnClickListener(v -> {
            CaregiverActivityRecordFragment fragment = new CaregiverActivityRecordFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putLong("patient_id", patientId); // patient_id 추가
            args.putString("user_role", userRole);
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnNewsWrite.setOnClickListener(v -> {
            NewsWriteFragment fragment = new NewsWriteFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putString("user_role", userRole);
            // 추가 환자 정보도 전달 (Bundle에서 가져온 경우)
            Bundle currentArgs = getArguments();
            if (currentArgs != null) {
                args.putLong("patient_id", currentArgs.getLong("patient_id", 0L));
            }
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnIndividualNotice.setOnClickListener(v -> {
            CaregiverIndividualNoticeFragment fragment = new CaregiverIndividualNoticeFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putString("user_role", userRole);
            args.putLong("patient_id", patientId); // patient_id 추가
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
    }
}