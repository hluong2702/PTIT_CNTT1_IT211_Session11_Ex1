Lỗi chính ở logic cũ là:
1.
Phí cân nặng dùng Math.floor(weightKg - 1) nên sai với số lẻ.
Ví dụ 1.5kg: weightKg - 1 = 0.5, floor(0.5) = 0 nên không cộng thêm kg tiếp theo, trong khi nghiệp vụ yêu cầu “mỗi kg tiếp theo (hoặc phân số của kg)” phải làm tròn lên.
Cách đúng: dùng Math.ceil(weightKg - 1).
2.
Case biên khoảng cách 10km và 50km cần rơi đúng nhánh điều kiện:
•
10km phải bắt đầu tính phí 5.000/km
•
50km phải chuyển sang mức 4.000/km
Logic if (<10) ... else if (<50) ... else ... là đúng, nhưng cần test biên để tránh sai lệch khi sửa code hoặc hiểu sai yêu cầu.