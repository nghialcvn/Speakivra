package com.nghialcvn.speakivra

/** Installed-version notes are bundled with that APK, independent of a newer online release. */
internal object InstalledReleaseNotes {
    private val notes = mapOf(
        "1.3.9" to listOf(
            "speaker" to "Sửa điều kiện chuyển câu ở Tiếng Anh nói thế nào: đúng 4/6 từ được tiếp tục",
            "check" to "Thống nhất nút chuyển câu và lưu tiến độ: chỉ chặn khi sai trên 60% số từ",
            "chat" to "Bổ sung toàn câu vào ngữ cảnh nhận dạng tên riêng và địa danh",
            "info" to "Từ nhận sai tiếp tục hiển thị đỏ dù đã đủ ngưỡng chuyển câu"),
        "1.3.8" to listOf(
            "speaker" to "Thanh mic gọn cho Tiếng Anh nói thế nào? và Việt → Trung. Sau khi trả lời, nghe lại giọng vừa thu trong thẻ kết quả.",
            "book" to "Danh sách câu Việt → Trung có gợi ý, nghe đáp án và nhập chữ Hán."),
        "1.3.7" to listOf(
            "book" to "Đọc đoạn tiếng Anh theo nguyên văn, phiên âm và bản dịch. Có thể ẩn phiên âm và chọn giọng đọc.",
            "layers" to "Khung luyện đọc tiếng Trung theo câu hoặc đoạn. A1, A2 và B1 mở sẵn ba bài đầu, các bài sau mở theo thứ tự."),
        "1.3.6" to listOf(
            "speaker" to "Nút loa phát câu đang chọn ở chế độ Câu hoặc phát toàn bộ đoạn ở chế độ Đoạn",
            "layers" to "Thanh mic gọn, nút A/M và Câu/Đoạn cạnh nút dịch, mở rộng mẹo và từ vựng khi cần"),
        "1.3.5" to listOf(
            "speaker" to "Bổ sung gợi ý tên riêng, đối chiếu tên có dấu, không dấu và địa danh viết liền",
            "layers" to "Cuộn phần câu hỏi riêng với micro và kết quả ở bài luyện tiếng Anh và tiếng Trung"),
        "1.3.4" to listOf(
            "book" to "Sửa chuyển tab Bài học và Luyện nói tiếng Trung",
            "speaker" to "Micro chuyển động nhẹ khi ghi âm",
            "layers" to "Nút điểm danh có viền và bóng nổi nhẹ"),
        "1.3.3" to listOf(
            "speaker" to "Micro minh họa 3D cho màn luyện nói tiếng Anh và tiếng Trung",
            "layers" to "Năm biểu tượng điều hướng phóng lớn và sáng lên khi chọn"),
        "1.3.2" to listOf(
            "speaker" to "Phần luyện nói tiếng Trung hiển thị chữ nhận dạng, tỷ lệ khớp và mẹo khi cần nói lại",
            "layers" to "Màn chào giữ slogan ít nhất 5 giây trước khi chuyển trang"),
        "1.3.1" to listOf(
            "speaker" to "Cải thiện chọn giọng tiếng Trung ngoại tuyến và tự chọn lại khi giọng đã lưu không còn khả dụng",
            "layers" to "Màn luyện nói tiếng Trung dùng cùng bố cục Tự động / Thủ công và cụm nút nghe mẫu với tiếng Anh",
            "bell" to "Kiểm tra cập nhật nền theo chu kỳ 15 phút khi có mạng; thời điểm thông báo phụ thuộc Android",
            "info" to "Mở phần cài dữ liệu giọng đọc khi thiết bị chưa có giọng tiếng Trung"),
        "1.3.0" to listOf(
            "profile" to "Chọn hồ sơ trước, ghi nhớ ngôn ngữ học riêng của từng người",
            "globe" to "Đổi tiếng Anh hoặc tiếng Trung ngay trong hồ sơ và trang chủ",
            "layers" to "Màn khởi động với slogan song ngữ, chữ Speakivra nổi 3D và ánh sáng thương hiệu",
            "info" to "Thông báo ngôn ngữ mới sắp ra mắt khi nhấn dấu cộng"),
        "1.2.9" to listOf(
            "layers" to "Chữ Speakivra nghiêng đậm, ánh sáng cyan–tím chạy trong nét chữ",
            "book" to "Tiêu đề Tiếng Anh và Tiếng Trung nổi 3D theo mẫu đã duyệt"),
        "1.2.8" to listOf(
            "layers" to "Chọn tiếng Anh hoặc tiếng Trung khi mở ứng dụng; mỗi ngôn ngữ có khu học riêng",
            "book" to "Mở rộng tiếng Trung A1–C2, Lễ tân và Buồng phòng theo cấu trúc tiếng Anh",
            "chat" to "Danh mục bài đọc, từ vựng, hội thoại và bài dịch Việt → Trung riêng",
            "profile" to "Tiến độ và điểm tiếp tục học tách riêng; hồ sơ và điểm danh dùng chung"),
        "1.2.7" to listOf(
            "book" to "Thêm tiếng Trung A1/A2 trong Bài học, chữ giản thể, Pinyin và nghĩa tiếng Việt",
            "chat" to "Nghe, luyện nói, hội thoại, bài đọc ngắn và bài dịch Việt → Trung",
            "layers" to "Tiến độ và kim cương tiếng Trung lưu riêng theo hồ sơ, đồng bộ khi liên kết",
            "speaker" to "Hỗ trợ nhận dạng tiếng Trung và giọng đọc phổ thông Trung Quốc ngoại tuyến đã cài trên máy"),
        "1.2.6" to listOf(
            "bell" to "Khung điểm danh một hàng gọn theo mẫu đã duyệt",
            "profile" to "Đốm lửa, chuỗi ngày và nút điểm danh thẳng hàng, logo chìm chính thức"),
        "1.2.5" to listOf(
            "profile" to "Đầu trang hồ sơ có logo–chữ theo tỷ lệ 2:1",
            "sparkle" to "Ánh sáng cyan–xanh dương–tím chạy trong chữ Speakivra",
            "bell" to "Khung điểm danh xám, avatar bám hai tay và logo chìm rõ hơn"),
        "1.2.4" to listOf(
            "layers" to "Diện mạo Sáng–Tối mới theo tông navy–tím–cyan",
            "book" to "Logo Speakivra mới: chữ S, mũ tốt nghiệp và sóng âm",
            "profile" to "Trang chủ, điểm danh và luyện nói đồng bộ theo mẫu đã duyệt"),
        "1.2.3" to listOf(
            "speaker" to "Sửa câu giới thiệu tên đạt 75% nhưng vẫn bị chặn",
            "profile" to "Gợi ý tên có dấu và không dấu; ưu tiên phương án nhận dạng có đúng tên hồ sơ",
            "check" to "Giữ xanh–đỏ theo chữ nhận dạng và thống nhất điều kiện chuyển câu"),
        "1.2.2" to listOf(
            "bell" to "Điểm danh mỗi ngày, theo dõi chuỗi ngày riêng từng hồ sơ",
            "profile" to "Khung chào và điểm danh theo demo, avatar nổi trên logo chìm",
            "cloud-check" to "Đồng bộ ngày điểm danh khi hồ sơ đã liên kết tài khoản",
            "tools" to "Sửa Tiếp tục bài học và giữ trạng thái liên kết trên một hàng"),
        "1.2.1" to listOf(
            "layers" to "Tiến độ thu gọn từng mục; Khách sạn có nhãn Bài học riêng",
            "book" to "B2, C1 và C2 • Chuyên nghiệp: 20 chủ đề, 700 câu và 300 lượt hội thoại mỗi cấp",
            "lock" to "Hoàn thành B1 mở B2, hoàn thành B2 mở C1, hoàn thành C1 mở C2",
            "bell" to "Nhắc học khoảng 20:00 hằng ngày"),
        "1.2.0" to listOf(
            "cloud-check" to "Nhắc liên kết khi bắt đầu học với hồ sơ chưa liên kết",
            "profile" to "Chọn Liên kết ngay hoặc Tiếp tục học; hồ sơ đã liên kết vào học ngay"),
        "1.1.9" to listOf(
            "profile" to "Sửa luồng đăng nhập Google và thoát chờ khi kết nối quá lâu",
            "layers" to "Đồng bộ hồ sơ chạy riêng, không chặn đăng nhập",
            "info" to "Rút gọn mã hiển thị còn SPK và ba nhóm ký tự; giữ nguyên mã gốc và dữ liệu học"),
        "1.1.8" to listOf(
            "profile" to "Hồ sơ khách có mã riêng, liên kết một lần với tài khoản",
            "layers" to "Đồng bộ hồ sơ, tiến độ và kim cương trên nhiều thiết bị",
            "tools" to "Đăng nhập Google/email, đăng ký và xác minh email",
            "info" to "Microsoft tạm thời chưa khả dụng; bản ghi giọng nói chỉ lưu trên máy"),
        "1.1.3" to listOf("layers" to "Thành tích kim cương, căn giữa và hiển thị trên một hàng"),
        "1.1.4" to listOf("speaker" to "Sửa đối chiếu giờ đọc thành số", "chat" to "Xanh–đỏ theo từng từ trong lời nói và đáp án"),
        "1.1.5" to listOf("reception" to "Tiếng Anh Khách sạn: 15 chủ đề mỗi nghiệp vụ", "chat" to "240 câu mẫu, 180 lượt hội thoại và 240 câu Việt → Anh"),
        "1.1.6" to listOf("speaker" to "Gộp nghiệp vụ trong khung Nghe & nhắc lại", "reception" to "Tab Lễ tân / Buồng phòng trong Học theo tình huống", "chat" to "Chọn chế độ để mở ngay chủ đề tương ứng"),
        "1.1.7" to listOf(
            "book" to "A2/B1: mở rộng bài đọc và Việt → Anh",
            "layers" to "FO/HK: 20 chủ đề, 500 câu mỗi nhánh",
            "speaker" to "Việt → Anh khách sạn: 20 bài, 500 câu mỗi nhánh",
            "tools" to "Sửa đối chiếu tên riêng có dấu",
            "info" to "Nội dung cập nhật đúng từng phiên bản")
    )
    fun forVersion(version: String): List<Pair<String, String>> = notes[version].orEmpty()
}
