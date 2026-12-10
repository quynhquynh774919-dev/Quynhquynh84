package com.example.data

import com.example.model.ExamPaper
import com.example.model.ExamSection
import com.example.model.FillBlankItem
import com.example.model.IllustrationKey
import com.example.model.MatchPicturePair
import com.example.model.MatchTextPair
import com.example.model.ReadingContent
import com.example.model.WritingContent

internal object CurriculumExtraExams {
  val exams15To25: List<ExamPaper> =
    listOf(
      // ĐỀ 15
      ExamPaper(
        id = 15,
        title = "Đề 15",
        subtitle = "Phân biệt vần anh, ênh, inh & nối câu sinh hoạt",
        focusRhymes = listOf("anh", "ênh", "inh"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d15_s1",
              title = "1. Điền vần anh, ênh hoặc inh vào chỗ trống",
              instruction = "Chọn vần phù hợp với mỗi từ ngữ.",
              items =
                listOf(
                  FillBlankItem("d15_fb1", "cành ch", "", "anh", "cành chanh", listOf("anh", "ênh", "inh", "ăn")),
                  FillBlankItem("d15_fb2", "bập b", "", "ênh", "bập bênh", listOf("ênh", "anh", "inh", "ên")),
                  FillBlankItem("d15_fb3", "b", " minh", "ình", "bình minh", listOf("ình", "ành", "ềnh", "ìn")),
                  FillBlankItem("d15_fb4", "x", " tươi", "anh", "xanh tươi", listOf("anh", "ênh", "inh", "an")),
                ),
            ),
            ExamSection.MatchText(
              id = "d15_s2",
              title = "2. Nối ô chữ bên trái với bên phải",
              instruction = "Ghép hai vế tạo thành câu văn đúng.",
              pairs =
                listOf(
                  MatchTextPair("d15_m1", "Bình minh", "ló rạng đằng đông."),
                  MatchTextPair("d15_m2", "Chú chim nhỏ", "hót trên cành chanh."),
                  MatchTextPair("d15_m3", "Các bạn", "chơi bập bênh."),
                  MatchTextPair("d15_m4", "Dòng kênh", "uốn lượn quanh làng."),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d15_s3",
              title = "3. Nối chữ với hình minh họa",
              instruction = "Chọn từ bên trái rồi chạm vào hình tương ứng.",
              pairs =
                listOf(
                  MatchPicturePair("d15_p1", "bút chì", IllustrationKey.BUT_CHI),
                  MatchPicturePair("d15_p2", "cuốn sách", IllustrationKey.CUON_SACH),
                  MatchPicturePair("d15_p3", "tờ lịch", IllustrationKey.TO_LICH),
                  MatchPicturePair("d15_p4", "đèn điện", IllustrationKey.DEN_DIEN),
                ),
            ),
          ),
      ),

      // ĐỀ 16
      ExamPaper(
        id = 16,
        title = "Đề 16",
        subtitle = "Luyện vần ach, êch, ich & thế giới côn trùng",
        focusRhymes = listOf("ach", "êch", "ich"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d16_s1",
              title = "1. Điền vần ach, êch hoặc ich vào ô trống",
              instruction = "Chọn vần đúng kèm dấu thanh phù hợp.",
              items =
                listOf(
                  FillBlankItem("d16_fb1", "s", " vở", "ách", "sách vở", listOf("ách", "ếch", "ích", "át")),
                  FillBlankItem("d16_fb2", "ch", " lệch", "ênh", "chênh lệch", listOf("ênh", "ách", "ích", "êch")),
                  FillBlankItem("d16_fb3", "tờ l", "", "ịch", "tờ lịch", listOf("ịch", "ạch", "ệch", "ịt")),
                  FillBlankItem("d16_fb4", "chú ", "", "ếch", "chú ếch", listOf("ếch", "ách", "ích", "ết")),
                ),
            ),
            ExamSection.MatchText(
              id = "d16_s2",
              title = "2. Nối ô chữ tạo thành câu",
              instruction = "Ghép chủ ngữ với hành động thích hợp.",
              pairs =
                listOf(
                  MatchTextPair("d16_m1", "Chú ếch xanh", "ngồi trên lá sen."),
                  MatchTextPair("d16_m2", "Bé xếp sách vở", "gọn gàng, sạch sẽ."),
                  MatchTextPair("d16_m3", "Tờ lịch mới", "treo ngay ngắn trên tường."),
                  MatchTextPair("d16_m4", "Đàn ong vàng", "bay đi tìm mật."),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d16_s3",
              title = "3. Nối chữ với hình con vật",
              instruction = "Ghép tên con vật nhỏ với hình vẽ.",
              pairs =
                listOf(
                  MatchPicturePair("d16_p1", "chuồn chuồn", IllustrationKey.CHUON_CHUON),
                  MatchPicturePair("d16_p2", "bướm", IllustrationKey.BUOM),
                  MatchPicturePair("d16_p3", "ong", IllustrationKey.ONG),
                  MatchPicturePair("d16_p4", "con tôm", IllustrationKey.CON_TOM),
                ),
            ),
          ),
      ),

      // ĐỀ 17
      ExamPaper(
        id = 17,
        title = "Đề 17",
        subtitle = "Vần iên, yên, uôn & luyện đọc – viết",
        focusRhymes = listOf("iên", "yên", "uôn"),
        sections =
          listOf(
            ExamSection.Reading(
              id = "d17_s1",
              title = "1. Kiểm tra đọc thành tiếng",
              instruction = "Bấm nghe đọc mẫu và đánh dấu sau khi bé đọc to rõ ràng.",
              content =
                ReadingContent(
                  rhymes = listOf("iên", "yên", "uôn", "ương"),
                  words = listOf("biển cả", "chim yến", "chuồn chuồn", "con đường"),
                  sentences =
                    listOf(
                      "Đàn chim yến bay lượn trên bầu trời xanh.",
                      "Chuồn chuồn cánh mỏng lướt nhẹ trên mặt hồ yên ả.",
                    ),
                ),
            ),
            ExamSection.FillBlank(
              id = "d17_s2",
              title = "2. Điền vần thích hợp vào chỗ trống",
              instruction = "Chọn vần đúng để hoàn thành từ.",
              items =
                listOf(
                  FillBlankItem("d17_fb1", "c", " tiên", "ô", "cô tiên", listOf("ô", "ơ", "u", "o")),
                  FillBlankItem("d17_fb2", "chim ", "", "yến", "chim yến", listOf("yến", "iến", "uốn", "ến")),
                  FillBlankItem("d17_fb3", "m", " màng", "uộn", "muộn màng", listOf("uộn", "iện", "yện", "uôn")),
                  FillBlankItem("d17_fb4", "b", " lượn", "ay", "bay lượn", listOf("ay", "ai", "ao", "au")),
                ),
            ),
            ExamSection.Writing(
              id = "d17_s3",
              title = "3. Tập viết trên vở ô ly",
              instruction = "Luyện viết các vần, từ ngữ và câu thơ ngắn.",
              content =
                WritingContent(
                  rhymes = listOf("iên", "yên", "uôn"),
                  words = listOf("chim yến", "yên bình", "con đường"),
                  lines =
                    listOf(
                      "Trên bầu trời cao rộng",
                      "Cánh diều bay vi vu",
                      "Mây trắng trôi êm đềm.",
                    ),
                ),
            ),
          ),
      ),

      // ĐỀ 18
      ExamPaper(
        id = 18,
        title = "Đề 18",
        subtitle = "Phân biệt vần ươm, ươp, ươn, ươt & thiên nhiên",
        focusRhymes = listOf("ươm", "ươp", "ươn", "ươt"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d18_s1",
              title = "1. Điền vần ươm, ươp, ươn hoặc ươt",
              instruction = "Chọn vần đúng với nghĩa của từ.",
              items =
                listOf(
                  FillBlankItem("d18_fb1", "cánh b", "", "ướm", "cánh bướm", listOf("ướm", "ướp", "ướn", "ướt")),
                  FillBlankItem("d18_fb2", "giàn m", "", "ướp", "giàn mướp", listOf("ướp", "ướm", "ướn", "ướt")),
                  FillBlankItem("d18_fb3", "v", " hoa", "ườn", "vườn hoa", listOf("ườn", "ườm", "ườp", "ượt")),
                  FillBlankItem("d18_fb4", "l", " sóng", "ướt", "lướt sóng", listOf("ướt", "ươn", "ươp", "ươm")),
                ),
            ),
            ExamSection.MatchText(
              id = "d18_s2",
              title = "2. Nối ô chữ phù hợp",
              instruction = "Ghép hai vế thành câu hoàn chỉnh.",
              pairs =
                listOf(
                  MatchTextPair("d18_m1", "Giàn mướp", "nở hoa vàng rực."),
                  MatchTextPair("d18_m2", "Đàn bướm", "chập chờn bay lượn."),
                  MatchTextPair("d18_m3", "Vườn hoa nhà em", "tỏa hương thơm ngát."),
                  MatchTextPair("d18_m4", "Đoàn thuyền", "lướt sóng ra khơi."),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d18_s3",
              title = "3. Nối chữ với hình thời tiết",
              instruction = "Chọn từ ngữ rồi chạm hình vẽ tương ứng.",
              pairs =
                listOf(
                  MatchPicturePair("d18_p1", "mây", IllustrationKey.MAY),
                  MatchPicturePair("d18_p2", "mưa", IllustrationKey.MUA),
                  MatchPicturePair("d18_p3", "gió", IllustrationKey.GIO),
                  MatchPicturePair("d18_p4", "bão", IllustrationKey.BAO_TO),
                ),
            ),
          ),
      ),

      // ĐỀ 19
      ExamPaper(
        id = 19,
        title = "Đề 19",
        subtitle = "Vần ung, ưng, ông, ong & động vật rừng",
        focusRhymes = listOf("ung", "ưng", "ông", "ong"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d19_s1",
              title = "1. Điền vần ung, ưng, ông hoặc ong",
              instruction = "Hoàn thành các từ chỉ sự vật, con vật.",
              items =
                listOf(
                  FillBlankItem("d19_fb1", "ch", " thành", "ung", "chung thành", listOf("ung", "ưng", "ông", "ong")),
                  FillBlankItem("d19_fb2", "s", " hươu", "ừng", "sừng hươu", listOf("ừng", "ùng", "ồng", "òng")),
                  FillBlankItem("d19_fb3", "đ", " hồ", "ồng", "đồng hồ", listOf("ồng", "òng", "ùng", "ừng")),
                  FillBlankItem("d19_fb4", "c", " ong", "on", "con ong", listOf("on", "ong", "ông", "ung")),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d19_s2",
              title = "2. Nối tên động vật với hình vẽ",
              instruction = "Chạm tên con vật rồi chạm vào hình tương ứng.",
              pairs =
                listOf(
                  MatchPicturePair("d19_p1", "hổ", IllustrationKey.HO),
                  MatchPicturePair("d19_p2", "gấu", IllustrationKey.GAU),
                  MatchPicturePair("d19_p3", "voi", IllustrationKey.VOI),
                  MatchPicturePair("d19_p4", "hươu", IllustrationKey.HUOU),
                ),
            ),
            ExamSection.MatchText(
              id = "d19_s3",
              title = "3. Nối ô chữ cho đúng nghĩa",
              instruction = "Ghép hai vế thành câu hay.",
              pairs =
                listOf(
                  MatchTextPair("d19_m1", "Chú voi con", "huơ vòi chào các bạn."),
                  MatchTextPair("d19_m2", "Đàn nai vàng", "gặm cỏ bên suối."),
                  MatchTextPair("d19_m3", "Bác gấu đen", "tìm mật ong rừng."),
                ),
            ),
          ),
      ),

      // ĐỀ 20
      ExamPaper(
        id = 20,
        title = "Đề 20",
        subtitle = "Vần oanh, oăng, uân, uyên & kiểm tra đọc – viết",
        focusRhymes = listOf("oanh", "oăng", "uân", "uyên"),
        sections =
          listOf(
            ExamSection.Reading(
              id = "d20_s1",
              title = "1. Kiểm tra đọc thành tiếng",
              instruction = "Nghe mẫu và luyện đọc to các vần, từ ngữ, câu văn.",
              content =
                ReadingContent(
                  rhymes = listOf("oanh", "oăng", "uân", "uyên"),
                  words = listOf("doanh trại", "khoảng sân", "mùa xuân", "bóng chuyền"),
                  sentences =
                    listOf(
                      "Mùa xuân về, hoa đào nở thắm khắp sân trường.",
                      "Các bạn nhỏ vui vẻ chơi bóng chuyền ngoài khoảng sân rộng.",
                    ),
                ),
            ),
            ExamSection.FillBlank(
              id = "d20_s2",
              title = "2. Chọn vần thích hợp điền vào chỗ trống",
              instruction = "Phân biệt các vần có âm đệm o, u.",
              items =
                listOf(
                  FillBlankItem("d20_fb1", "mùa x", "", "uân", "mùa xuân", listOf("uân", "uôn", "oan", "uyên")),
                  FillBlankItem("d20_fb2", "chim q", "", "uyên", "chim quyên", listOf("uyên", "uân", "oanh", "iên")),
                  FillBlankItem("d20_fb3", "d", " trại", "oanh", "doanh trại", listOf("oanh", "anh", "uân", "uyên")),
                  FillBlankItem("d20_fb4", "l", " nghe", "ắng", "lắng nghe", listOf("ắng", "oăng", "ăn", "âng")),
                ),
            ),
            ExamSection.Writing(
              id = "d20_s3",
              title = "3. Tập viết trên vở ô ly",
              instruction = "Viết các vần, từ ngữ và hai dòng thơ mùa xuân.",
              content =
                WritingContent(
                  rhymes = listOf("oanh", "uân", "uyên"),
                  words = listOf("mùa xuân", "chim quyên", "bóng chuyền"),
                  lines =
                    listOf(
                      "Mùa xuân hoa nở thắm",
                      "Chim quyên hót trên cành",
                      "Bé vui bước tới lớp.",
                    ),
                ),
            ),
          ),
      ),

      // ĐỀ 21
      ExamPaper(
        id = 21,
        title = "Đề 21",
        subtitle = "Vần uynh, uyêt, uyt & kỹ năng an toàn",
        focusRhymes = listOf("uynh", "uyêt", "uyt"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d21_s1",
              title = "1. Điền vần uynh, uyêt hoặc uyt",
              instruction = "Chọn vần đúng để hoàn chỉnh từ ngữ.",
              items =
                listOf(
                  FillBlankItem("d21_fb1", "phụ h", "", "uynh", "phụ huynh", listOf("uynh", "uyêt", "uyt", "inh")),
                  FillBlankItem("d21_fb2", "t", " trắng", "uyết", "tuyết trắng", listOf("uyết", "uynh", "uýt", "iết")),
                  FillBlankItem("d21_fb3", "xe b", "", "uýt", "xe buýt", listOf("uýt", "uynh", "uyết", "ít")),
                  FillBlankItem("d21_fb4", "d", " binh", "uyệt", "duyệt binh", listOf("uyệt", "uynh", "uýt", "iệt")),
                ),
            ),
            ExamSection.MatchText(
              id = "d21_s2",
              title = "2. Nối ô chữ phù hợp",
              instruction = "Ghép vế trái với vế phải sao cho đúng nghĩa.",
              pairs =
                listOf(
                  MatchTextPair("d21_m1", "Xe buýt", "đón học sinh đúng giờ."),
                  MatchTextPair("d21_m2", "Phụ huynh", "đưa bé đến trường."),
                  MatchTextPair("d21_m3", "Các bạn nhỏ", "xếp hàng ngay ngắn."),
                  MatchTextPair("d21_m4", "Đèn giao thông", "bật sáng ở ngã tư."),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d21_s3",
              title = "3. Nối chữ với hình hoạt động",
              instruction = "Ghép từ chỉ hoạt động với hình vẽ.",
              pairs =
                listOf(
                  MatchPicturePair("d21_p1", "chạy", IllustrationKey.CHAY),
                  MatchPicturePair("d21_p2", "đi bộ", IllustrationKey.DI_BO),
                  MatchPicturePair("d21_p3", "đi xe", IllustrationKey.DI_XE),
                  MatchPicturePair("d21_p4", "bay", IllustrationKey.BAY),
                ),
            ),
          ),
      ),

      // ĐỀ 22
      ExamPaper(
        id = 22,
        title = "Đề 22",
        subtitle = "Ôn tập tr/ch, s/x, r/d/gi & đọc viết",
        focusRhymes = listOf("ăn", "en", "ao", "âu"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d22_s1",
              title = "1. Điền tiếng đúng với tranh minh họa",
              instruction = "Quan sát tranh và chọn tiếng đúng chính tả.",
              items =
                listOf(
                  FillBlankItem("d22_fb1", "con ", "", "trăn", "con trăn", listOf("trăn", "chăn", "trân", "chân"), IllustrationKey.CON_TRAN),
                  FillBlankItem("d22_fb2", "con ", "", "sóc", "con sóc", listOf("sóc", "xóc", "sót", "xót"), IllustrationKey.CON_SOC),
                  FillBlankItem("d22_fb3", "cái ", "", "xẻng", "cái xẻng", listOf("xẻng", "sẻng", "xẻn", "sẻn"), IllustrationKey.CAI_XENG),
                  FillBlankItem("d22_fb4", "lá ", "", "sen", "lá sen", listOf("sen", "xen", "sên", "xên"), IllustrationKey.LA_SEN),
                ),
            ),
            ExamSection.Reading(
              id = "d22_s2",
              title = "2. Luyện đọc câu văn",
              instruction = "Nghe mẫu và đọc lại cho đúng tr/ch, s/x.",
              content =
                ReadingContent(
                  rhymes = listOf("ăn", "óc", "ẻng", "en"),
                  words = listOf("con trăn", "con sóc", "cái xẻng", "lá sen"),
                  sentences =
                    listOf(
                      "Sáng sớm, chú sóc nâu chuyền cành tìm hạt dẻ.",
                      "Hồ sen xanh ngát tỏa hương thơm dịu mát.",
                    ),
                ),
            ),
          ),
      ),

      // ĐỀ 23
      ExamPaper(
        id = 23,
        title = "Đề 23",
        subtitle = "Vần iêc, iêm, iêp, iêt & lễ Tết truyền thống",
        focusRhymes = listOf("iêc", "iêm", "iêp", "iêt"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d23_s1",
              title = "1. Điền vần iêc, iêm, iêp hoặc iêt",
              instruction = "Chọn vần đúng hoàn thành các từ sau.",
              items =
                listOf(
                  FillBlankItem("d23_fb1", "bữa t", "", "iệc", "bữa tiệc", listOf("iệc", "iệm", "iệp", "iệt")),
                  FillBlankItem("d23_fb2", "hồng x", "", "iêm", "hồng xiêm", listOf("iêm", "iệc", "iêp", "iêt")),
                  FillBlankItem("d23_fb3", "t", " nối", "iếp", "tiếp nối", listOf("iếp", "iếc", "iếm", "iệt")),
                  FillBlankItem("d23_fb4", "v", " chữ", "iết", "viết chữ", listOf("iết", "iếc", "iếm", "iếp")),
                ),
            ),
            ExamSection.MatchText(
              id = "d23_s2",
              title = "2. Nối ô chữ ngày Tết quê em",
              instruction = "Ghép hai vế tạo thành câu văn hay.",
              pairs =
                listOf(
                  MatchTextPair("d23_m1", "Bánh tét xanh", "thơm mùi nếp mới."),
                  MatchTextPair("d23_m2", "Bánh cốm", "dẻo thơm ngọt ngào."),
                  MatchTextPair("d23_m3", "Tết đến", "nhà nhà đông vui."),
                  MatchTextPair("d23_m4", "Bé nắn nót", "viết chữ đẹp."),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d23_s3",
              title = "3. Nối chữ với hình lễ Tết & nhạc cụ",
              instruction = "Ghép tên đồ vật với hình vẽ tương ứng.",
              pairs =
                listOf(
                  MatchPicturePair("d23_p1", "bánh tét", IllustrationKey.BANH_TET),
                  MatchPicturePair("d23_p2", "trống chiêng", IllustrationKey.TRONG_CHIENG),
                  MatchPicturePair("d23_p3", "quả chuông", IllustrationKey.QUA_CHUONG),
                  MatchPicturePair("d23_p4", "cây đàn", IllustrationKey.CAY_DAN),
                ),
            ),
          ),
      ),

      // ĐỀ 24
      ExamPaper(
        id = 24,
        title = "Đề 24",
        subtitle = "Âm thanh cuộc sống & ghép câu miêu tả",
        focusRhymes = listOf("ù", "vo", "vù", "ro", "tu"),
        sections =
          listOf(
            ExamSection.MatchPicture(
              id = "d24_s1",
              title = "1. Nối từ mô phỏng âm thanh với hình",
              instruction = "Chạm từ âm thanh rồi chạm hình tương ứng.",
              pairs =
                listOf(
                  MatchPicturePair("d24_p1", "tu tu (tàu hỏa)", IllustrationKey.SOUND_TU_TU),
                  MatchPicturePair("d24_p2", "vù vù (gió thổi)", IllustrationKey.SOUND_VU_VU),
                  MatchPicturePair("d24_p3", "vo vo (đàn ong)", IllustrationKey.SOUND_VO_VO),
                  MatchPicturePair("d24_p4", "ù ù (cối xay)", IllustrationKey.SOUND_U_U),
                ),
            ),
            ExamSection.MatchText(
              id = "d24_s2",
              title = "2. Nối ô chữ miêu tả",
              instruction = "Ghép từ ngữ bên trái với cụm từ bên phải.",
              pairs =
                listOf(
                  MatchTextPair("d24_m1", "Đoàn tàu hỏa", "chạy xình xịch tu tu."),
                  MatchTextPair("d24_m2", "Gió ngoài đồng", "thổi vù vù mát rượi."),
                  MatchTextPair("d24_m3", "Đàn ong mật", "bay vo vo quanh vườn hoa."),
                  MatchTextPair("d24_m4", "Cối xay lúa", "quay đều phát tiếng ù ù."),
                ),
            ),
            ExamSection.Writing(
              id = "d24_s3",
              title = "3. Tập viết từ ngữ & câu ngắn",
              instruction = "Tập viết các từ láy mô phỏng âm thanh trên vở ô ly.",
              content =
                WritingContent(
                  rhymes = listOf("u", "o", "âu", "iêu"),
                  words = listOf("tàu hỏa", "gió thổi", "đàn ong", "cối xay"),
                  lines =
                    listOf(
                      "Đoàn tàu chạy băng băng",
                      "Tiếng còi vang tu tu",
                      "Qua cánh đồng xanh ngát.",
                    ),
                ),
            ),
          ),
      ),

      // ĐỀ 25
      ExamPaper(
        id = 25,
        title = "Đề 25",
        subtitle = "Đề tổng hợp cuối Học kì 1 (Đầy đủ 5 kỹ năng)",
        focusRhymes = listOf("uông", "uôi", "iêp", "uyên", "ương"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d25_s1",
              title = "1. Điền vần thích hợp vào ô trống",
              instruction = "Hoàn thành các từ ngữ tổng hợp sau.",
              items =
                listOf(
                  FillBlankItem("d25_fb1", "cái d", "", "iều", "cái diều", listOf("iều", "iêu", "êu", "èo"), IllustrationKey.CAI_DIEU),
                  FillBlankItem("d25_fb2", "đ", " hồ", "ồng", "đồng hồ", listOf("ồng", "ong", "ùng", "âng"), IllustrationKey.DONG_HO),
                  FillBlankItem("d25_fb3", "ch", " nhắt", "uột", "chuột nhắt", listOf("uột", "ột", "ướt", "uộc"), IllustrationKey.CHUOT_NHAT),
                  FillBlankItem("d25_fb4", "ngựa v", "", "ằn", "ngựa vằn", listOf("ằn", "ần", "àn", "ằng"), IllustrationKey.NGUA_VAN),
                ),
            ),
            ExamSection.MatchText(
              id = "d25_s2",
              title = "2. Nối ô chữ tạo thành câu hoàn chỉnh",
              instruction = "Ghép hai vế cho phù hợp nghĩa.",
              pairs =
                listOf(
                  MatchTextPair("d25_m1", "Bạn thân", "cùng nhau học tập vui vẻ."),
                  MatchTextPair("d25_m2", "Nhà rông", "vươn cao giữa buôn làng."),
                  MatchTextPair("d25_m3", "Chùm nhãn", "sai trĩu quả ngọt lịm."),
                  MatchTextPair("d25_m4", "Cô giáo", "dạy em viết từng nét chữ."),
                ),
            ),
            ExamSection.Reading(
              id = "d25_s3",
              title = "3. Kiểm tra đọc tổng hợp HK1",
              instruction = "Nghe mẫu và tự tin đọc to vần, từ, câu văn.",
              content =
                ReadingContent(
                  rhymes = listOf("uông", "uôi", "iêp", "uyên"),
                  words = listOf("quả chuông", "cây chuối", "tiếp sức", "bóng chuyền"),
                  sentences =
                    listOf(
                      "Học kì 1 đã khép lại với bao niềm vui chăm ngoan học giỏi.",
                      "Bé đọc thông viết thạo và biết yêu thương gia đình, thầy cô, bạn bè.",
                    ),
                ),
            ),
            ExamSection.Writing(
              id = "d25_s4",
              title = "4. Kiểm tra viết tổng hợp trên vở ô ly",
              instruction = "Viết đẹp các từ ngữ và câu chúc mừng bé hoàn thành 25 đề!",
              content =
                WritingContent(
                  rhymes = listOf("uông", "uyên", "ương"),
                  words = listOf("chăm ngoan", "học giỏi", "yêu thương"),
                  lines =
                    listOf(
                      "Em chăm ngoan học giỏi",
                      "Nghe lời thầy cô giáo",
                      "Vui bước tới trường.",
                    ),
                ),
            ),
          ),
      ),
    )
}
