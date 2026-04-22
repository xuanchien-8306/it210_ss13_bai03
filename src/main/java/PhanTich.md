Phần 1 – Phân tích
1. Vì sao thiếu CascadeType.ALL gây TransientObjectException?
   Vì PrescriptionDetail vẫn là transient (chưa lưu) trong khi Prescription đã save.
   Hibernate không thể tạo foreign key tới object chưa tồn tại → lỗi.

cascade = CascadeType.ALL → tự động save/update/delete child theo parent → hết lỗi.

2. Vì sao nên dùng FetchType.LAZY?

EAGER → load luôn toàn bộ child → nặng, dễ N+1
LAZY → chỉ load khi gọi getDetails()

LAZY giúp tối ưu hiệu năng, tránh load dư dữ liệu.

3. Sơ đồ luồng khi session.save(prescription)
[Java Object]
Prescription
├── Detail 1 (transient)
└── Detail 2 (transient)

        |
        | session.save(prescription)
        v

[Hibernate xử lý]

1. INSERT prescription
2. Lấy ID (ví dụ: 10)

3. Cascade xuống details:
    - set prescription_id = 10
    - INSERT detail 1
    - INSERT detail 2

      |
      v

[Database]

prescriptions
┌────┬──────────────┐
│ id │ patientName  │
├────┼──────────────┤
│ 10 │ Nguyen Van A │
└────┴──────────────┘

prescription_details
┌────┬───────────────┬──────────────┐
│ id │ quantity      │ prescription_id │
├────┼───────────────┼──────────────┤
│ 1  │ 2             │ 10           │
│ 2  │ 1             │ 10           │
└────┴───────────────┴──────────────┘