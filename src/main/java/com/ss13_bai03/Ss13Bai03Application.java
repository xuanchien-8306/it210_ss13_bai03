package com.ss13_bai03;

import com.ss13_bai03.model.entity.Prescription;
import com.ss13_bai03.model.entity.PrescriptionDetail;
import com.ss13_bai03.repository.PrescriptionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Ss13Bai03Application {

    public static void main(String[] args) {
        SpringApplication.run(Ss13Bai03Application.class, args);
    }

    @Bean
    public CommandLineRunner testCascade(PrescriptionRepository prescriptionRepository) {
        return args -> {
            System.out.println("====== BẮT ĐẦU CHẠY THỬ NGHIỆP VỤ LƯU ĐƠN THUỐC ======");

            Prescription prescription = new Prescription();
            prescription.setPatientName("Bệnh nhân Demo Cascade");

            PrescriptionDetail detail1 = new PrescriptionDetail();
            detail1.setQuantity(2);
            detail1.setUsageInstruction("Sáng 1 viên, tối 1 viên");
            detail1.setPrescription(prescription); // Gắn cha cho con

            PrescriptionDetail detail2 = new PrescriptionDetail();
            detail2.setQuantity(1);
            detail2.setUsageInstruction("Uống sau khi ăn trưa");
            detail2.setPrescription(prescription); // Gắn cha cho con

            List<PrescriptionDetail> details = new ArrayList<>();
            details.add(detail1);
            details.add(detail2);
            prescription.setDetails(details);

            Prescription saved = prescriptionRepository.save(prescription);

            System.out.println("LƯU THÀNH CÔNG! Đơn thuốc ID: " + saved.getId());
            System.out.println("Số lượng chi tiết thuốc đã được tự động lưu: " + saved.getDetails().size());
            System.out.println("======================================================");
        };
    }
}
