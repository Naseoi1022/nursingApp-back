package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.R;
import com.example.coderelief.models.DailyRecord;
import com.example.coderelief.api.ApiClient;
import com.google.android.material.textfield.TextInputEditText;

import java.time.LocalDate;
import java.util.Date;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CaregiverMealRecordFragment extends Fragment {
    
    private TextView tvTitle, tvPatientName;
    private TextInputEditText etBreakfast, etLunch, etDinner, etMedication, etHealthStatus, etSpecialNotes;
    private Button btnSave;
    
    private String patientName;
    private Long patientId;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_caregiver_meal_record, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getArgumentsData();
        setupClickListeners();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tvPatientName = view.findViewById(R.id.tv_patient_name);
        etBreakfast = view.findViewById(R.id.et_breakfast);
        etLunch = view.findViewById(R.id.et_lunch);
        etDinner = view.findViewById(R.id.et_dinner);
        etMedication = view.findViewById(R.id.et_medication);
        etHealthStatus = view.findViewById(R.id.et_health_status);
        etSpecialNotes = view.findViewById(R.id.et_special_notes);
        btnSave = view.findViewById(R.id.btn_save);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            patientName = args.getString("patient_name", "환자");
            patientId = args.getLong("patient_id", 0L);
        } else {
            patientName = "환자";
            patientId = 0L;
        }
        
        tvTitle.setText("급여 내역 입력");
        tvPatientName.setText(patientName + " 환자 급여 내역");
    }
    
    private void setupClickListeners() {
        btnSave.setOnClickListener(v -> {
            String breakfast = etBreakfast.getText() != null ? etBreakfast.getText().toString().trim() : "";
            String lunch = etLunch.getText() != null ? etLunch.getText().toString().trim() : "";
            String dinner = etDinner.getText() != null ? etDinner.getText().toString().trim() : "";
            String medication = etMedication.getText() != null ? etMedication.getText().toString().trim() : "";
            String healthStatus = etHealthStatus.getText() != null ? etHealthStatus.getText().toString().trim() : "";
            String specialNotes = etSpecialNotes.getText() != null ? etSpecialNotes.getText().toString().trim() : "";
            
            // Validate required fields
            if (breakfast.isEmpty() || lunch.isEmpty() || dinner.isEmpty()) {
                Toast.makeText(getContext(), "식사 현황을 모두 입력해주세요", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Save meal record (TODO: implement actual saving)
            saveMealRecord(breakfast, lunch, dinner, medication, healthStatus, specialNotes);
        });
    }
    
    private void saveMealRecord(String breakfast, String lunch, String dinner, 
                              String medication, String healthStatus, String specialNotes) {
        if (patientId == null || patientId == 0L) {
            Toast.makeText(getContext(), "환자 정보를 찾을 수 없습니다", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // API를 통해 데일리 기록 저장
        saveDailyRecordToApi(breakfast, lunch, dinner, medication, healthStatus, specialNotes);
    }
    
    private void saveDailyRecordToApi(String breakfast, String lunch, String dinner, 
                                    String medication, String healthStatus, String specialNotes) {
        // TODO: 실제 구현에서는 요양보호사 ID를 로그인 정보에서 가져와야 함
        Long caregiverId = 1L; // 임시 값
        
        // 아침 식사 기록 저장
        DailyRecord breakfastRecord = new DailyRecord();
        breakfastRecord.setPatientId(patientId);
        breakfastRecord.setCaregiverId(caregiverId);
        breakfastRecord.setRecordDate(new Date());
        breakfastRecord.setTimeSlot("BREAKFAST");
        breakfastRecord.setMeal(convertMealStatus(breakfast));
        breakfastRecord.setHealthCondition(convertHealthStatus(healthStatus));
        breakfastRecord.setMedicationTaken("복용".equals(medication));
        breakfastRecord.setNotes(specialNotes);
        
        // API 호출하여 저장
        ApiClient.getApiService().saveDailyRecord(breakfastRecord)
                .enqueue(new Callback<DailyRecord>() {
                    @Override
                    public void onResponse(Call<DailyRecord> call, Response<DailyRecord> response) {
                        if (response.isSuccessful()) {
                            // 점심 식사 기록 저장
                            saveLunchRecord(lunch, medication, healthStatus, specialNotes);
                        } else {
                            Toast.makeText(getContext(), "저장에 실패했습니다", Toast.LENGTH_SHORT).show();
                        }
                    }
                    
                    @Override
                    public void onFailure(Call<DailyRecord> call, Throwable t) {
                        Toast.makeText(getContext(), "네트워크 오류가 발생했습니다", Toast.LENGTH_SHORT).show();
                    }
                });
    }
    
    private void saveLunchRecord(String lunch, String medication, String healthStatus, String specialNotes) {
        Long caregiverId = 1L;
        
        DailyRecord lunchRecord = new DailyRecord();
        lunchRecord.setPatientId(patientId);
        lunchRecord.setCaregiverId(caregiverId);
        lunchRecord.setRecordDate(new Date());
        lunchRecord.setTimeSlot("LUNCH");
        lunchRecord.setMeal(convertMealStatus(lunch));
        lunchRecord.setHealthCondition(convertHealthStatus(healthStatus));
        lunchRecord.setMedicationTaken("복용".equals(medication));
        lunchRecord.setNotes(specialNotes);
        
        ApiClient.getApiService().saveDailyRecord(lunchRecord)
                .enqueue(new Callback<DailyRecord>() {
                    @Override
                    public void onResponse(Call<DailyRecord> call, Response<DailyRecord> response) {
                        if (response.isSuccessful()) {
                            // 저녁 식사 기록 저장
                            saveDinnerRecord(medication, healthStatus, specialNotes);
                        } else {
                            Toast.makeText(getContext(), "점심 기록 저장에 실패했습니다", Toast.LENGTH_SHORT).show();
                        }
                    }
                    
                    @Override
                    public void onFailure(Call<DailyRecord> call, Throwable t) {
                        Toast.makeText(getContext(), "네트워크 오류가 발생했습니다", Toast.LENGTH_SHORT).show();
                    }
                });
    }
    
    private void saveDinnerRecord(String medication, String healthStatus, String specialNotes) {
        Long caregiverId = 1L;
        
        DailyRecord dinnerRecord = new DailyRecord();
        dinnerRecord.setPatientId(patientId);
        dinnerRecord.setCaregiverId(caregiverId);
        dinnerRecord.setRecordDate(new Date());
        dinnerRecord.setTimeSlot("DINNER");
        dinnerRecord.setMeal(convertMealStatus("저녁")); // 기본값
        dinnerRecord.setHealthCondition(convertHealthStatus(healthStatus));
        dinnerRecord.setMedicationTaken("복용".equals(medication));
        dinnerRecord.setNotes(specialNotes);
        
        ApiClient.getApiService().saveDailyRecord(dinnerRecord)
                .enqueue(new Callback<DailyRecord>() {
                    @Override
                    public void onResponse(Call<DailyRecord> call, Response<DailyRecord> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(getContext(), patientName + " 환자의 급여 내역이 저장되었습니다", Toast.LENGTH_SHORT).show();
                            
                            // 이전 화면으로 돌아가기
                            if (getActivity() != null) {
                                getActivity().getSupportFragmentManager().popBackStack();
                            }
                        } else {
                            Toast.makeText(getContext(), "저녁 기록 저장에 실패했습니다", Toast.LENGTH_SHORT).show();
                        }
                    }
                    
                    @Override
                    public void onFailure(Call<DailyRecord> call, Throwable t) {
                        Toast.makeText(getContext(), "네트워크 오류가 발생했습니다", Toast.LENGTH_SHORT).show();
                    }
                });
    }
    
    private String convertMealStatus(String mealInput) {
        if (mealInput.contains("좋음") || mealInput.contains("많이")) {
            return "GOOD";
        } else if (mealInput.contains("보통") || mealInput.contains("적당히")) {
            return "NORMAL";
        } else {
            return "BAD";
        }
    }
    
    private String convertHealthStatus(String healthInput) {
        if (healthInput.contains("좋음") || healthInput.contains("양호")) {
            return "GOOD";
        } else if (healthInput.contains("보통") || healthInput.contains("양호")) {
            return "NORMAL";
        } else {
            return "BAD";
        }
    }
}