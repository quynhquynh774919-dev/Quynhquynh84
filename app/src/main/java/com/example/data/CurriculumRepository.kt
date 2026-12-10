package com.example.data

import com.example.model.ExamPaper
import com.example.model.ExamSection
import com.example.model.FillBlankItem
import com.example.model.IllustrationKey
import com.example.model.MatchPicturePair
import com.example.model.MatchTextPair
import com.example.model.ReadingContent
import com.example.model.RhymeFamily
import com.example.model.WritingContent

object CurriculumRepository {

  val exams: List<ExamPaper> =
    listOf(
      // ĐỀ 1
      ExamPaper(
        id = 1,
        title = "Đề 1",
        subtitle = "Điền vần theo tranh & nối câu cơ bản",
        focusRhymes = listOf("ăn", "uông", "em"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d1_s1",
              title = "1. Điền vần thích hợp vào ô trống",
              instruction = "Quan sát tranh và chọn vần đúng để hoàn thành từ.",
              items =
                listOf(
                  FillBlankItem(
                    id = "d1_fb1",
                    prefix = "con tr",
                    suffix = "",
                    correctAnswer = "ăn",
                    fullWord = "con trăn",
                    choices = listOf("ăn", "ân", "ang", "anh"),
                    illustration = IllustrationKey.CON_TRAN,
                  ),
                  FillBlankItem(
                    id = "d1_fb2",
                    prefix = "quả ch",
                    suffix = "",
                    correctAnswer = "uông",
                    fullWord = "quả chuông",
                    choices = listOf("uông", "ương", "uôn", "ông"),
                    illustration = IllustrationKey.QUA_CHUONG,
                  ),
                  FillBlankItem(
                    id = "d1_fb3",
                    prefix = "con t",
                    suffix = "",
                    correctAnswer = "em",
                    fullWord = "con tem",
                    choices = listOf("em", "êm", "en", "ơm"),
                    illustration = IllustrationKey.CON_TEM,
                  ),
                ),
            ),
            ExamSection.MatchText(
              id = "d1_s2a",
              title = "2a. Nối ô chữ bên trái với bên phải",
              instruction = "Chạm ô bên trái rồi chạm ô bên phải để ghép thành câu đúng.",
              pairs =
                listOf(
                  MatchTextPair("d1_m1", "Hai chú dê", "đi qua cầu."),
                  MatchTextPair("d1_m2", "Bầu trời", "đầy sao."),
                  MatchTextPair("d1_m3", "Mẹ", "đi thăm bà."),
                  MatchTextPair("d1_m4", "Vườn cam", "chín đỏ ối."),
                ),
            ),
            ExamSection.MatchText(
              id = "d1_s2b",
              title = "2b. Nối cụm từ phù hợp",
              instruction = "Ghép từ ngữ bên trái với cụm từ miêu tả bên phải.",
              pairs =
                listOf(
                  MatchTextPair("d1_mb1", "Bông nhài", "thơm ngát"),
                  MatchTextPair("d1_mb2", "Hồng xiêm", "trĩu quả"),
                  MatchTextPair("d1_mb3", "Viết chữ", "nắn nót"),
                  MatchTextPair("d1_mb4", "Tết đến", "đông vui"),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d1_s3",
              title = "3. Nối chữ với hình cho phù hợp",
              instruction = "Chọn tên con vật ở bên trái và chạm vào hình tương ứng.",
              pairs =
                listOf(
                  MatchPicturePair("d1_p1", "ong", IllustrationKey.ONG),
                  MatchPicturePair("d1_p2", "bướm", IllustrationKey.BUOM),
                  MatchPicturePair("d1_p3", "chim", IllustrationKey.CHIM),
                  MatchPicturePair("d1_p4", "cá cảnh", IllustrationKey.CA_CANH),
                ),
            ),
          ),
      ),

      // ĐỀ 2
      ExamPaper(
        id = 2,
        title = "Đề 2",
        subtitle = "Từ vựng đồ vật, thiên nhiên & máy móc",
        focusRhymes = listOf("ùm", "ẻng", "ông", "ân"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d2_s1",
              title = "1. Điền vần thích hợp vào chỗ trống",
              instruction = "Nhìn hình minh họa và điền vần còn thiếu.",
              items =
                listOf(
                  FillBlankItem(
                    id = "d2_fb1",
                    prefix = "ch",
                    suffix = " nhãn",
                    correctAnswer = "ùm",
                    fullWord = "chùm nhãn",
                    choices = listOf("ùm", "um", "ôm", "ung"),
                    illustration = IllustrationKey.CHUM_NHAN,
                  ),
                  FillBlankItem(
                    id = "d2_fb2",
                    prefix = "cái x",
                    suffix = "",
                    correctAnswer = "ẻng",
                    fullWord = "cái xẻng",
                    choices = listOf("ẻng", "eng", "ênh", "ẻn"),
                    illustration = IllustrationKey.CAI_XENG,
                  ),
                  FillBlankItem(
                    id = "d2_fb3",
                    prefix = "nhà r",
                    suffix = "",
                    correctAnswer = "ông",
                    fullWord = "nhà rông",
                    choices = listOf("ông", "ong", "ung", "âng"),
                    illustration = IllustrationKey.NHA_RONG,
                  ),
                  FillBlankItem(
                    id = "d2_fb4",
                    prefix = "bạn th",
                    suffix = "",
                    correctAnswer = "ân",
                    fullWord = "bạn thân",
                    choices = listOf("ân", "ăn", "an", "ên"),
                    illustration = IllustrationKey.BAN_THAN,
                  ),
                ),
            ),
            ExamSection.MatchText(
              id = "d2_s2a",
              title = "2a. Nối ô chữ thành câu",
              instruction = "Ghép hai vế để tạo thành câu hoàn chỉnh.",
              pairs =
                listOf(
                  MatchTextPair("d2_ma1", "Bầu trời", "xanh ngắt."),
                  MatchTextPair("d2_ma2", "Mẹ pha sữa", "cho bé."),
                  MatchTextPair("d2_ma3", "Em là niềm vui", "của gia đình."),
                  MatchTextPair("d2_ma4", "Bài hát", "rất hay."),
                ),
            ),
            ExamSection.MatchText(
              id = "d2_s2b",
              title = "2b. Nối cụm từ có nghĩa",
              instruction = "Ghép vế trái và vế phải sao cho đúng nghĩa.",
              pairs =
                listOf(
                  MatchTextPair("d2_mb1", "Đại bàng giang cánh", "đôi cánh rộng"),
                  MatchTextPair("d2_mb2", "Mẹ nhìn em", "âu yếm"),
                  MatchTextPair("d2_mb3", "Hồ Gươm", "rộng mênh mông"),
                  MatchTextPair("d2_mb4", "Không bỏ giấy vụn", "bừa bãi"),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d2_s3",
              title = "3. Nối chữ với hình máy móc",
              instruction = "Ghép tên loại máy với hình vẽ tương ứng.",
              pairs =
                listOf(
                  MatchPicturePair("d2_p1", "máy cày", IllustrationKey.MAY_CAY),
                  MatchPicturePair("d2_p2", "máy nổ", IllustrationKey.MAY_NO),
                  MatchPicturePair("d2_p3", "máy khâu", IllustrationKey.MAY_KHAU),
                  MatchPicturePair("d2_p4", "máy tính", IllustrationKey.MAY_TINH),
                ),
            ),
          ),
      ),

      // ĐỀ 3
      ExamPaper(
        id = 3,
        title = "Đề 3",
        subtitle = "Phân biệt vần at, oat, ot, oac & hoạt động",
        focusRhymes = listOf("at", "oat", "ot", "oac"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d3_s1",
              title = "1. Điền vần at, oat, ot, oac vào chỗ trống",
              instruction = "Chọn một trong bốn vần at, oat, ot, oac (kèm thanh điệu phù hợp).",
              items =
                listOf(
                  FillBlankItem("d3_fb1", "đ", " giải", "oạt", "đoạt giải", listOf("oạt", "ạt", "ọt", "oạc")),
                  FillBlankItem("d3_fb2", "h", " hình", "oạt", "hoạt hình", listOf("oạt", "ạt", "ọt", "oạc")),
                  FillBlankItem("d3_fb3", "ca h", "", "át", "ca hát", listOf("át", "oát", "ót", "oác")),
                  FillBlankItem("d3_fb4", "cái b", "", "át", "cái bát", listOf("át", "ót", "oát", "oác")),
                  FillBlankItem("d3_fb5", "trái nh", "", "ót", "trái nhót", listOf("ót", "át", "oát", "oác")),
                  FillBlankItem("d3_fb6", "h", " bát", "oạt", "hoạt bát", listOf("oạt", "ạt", "ọt", "oạc")),
                  FillBlankItem("d3_fb7", "áo kh", "", "oác", "áo khoác", listOf("oác", "oát", "át", "ót")),
                  FillBlankItem("d3_fb8", "bò s", "", "át", "bò sát", listOf("át", "ót", "oát", "oác")),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d3_s2",
              title = "2. Nối chữ với hình hoạt động",
              instruction = "Ghép từ chỉ hoạt động với hình minh họa.",
              pairs =
                listOf(
                  MatchPicturePair("d3_p1", "chạy", IllustrationKey.CHAY),
                  MatchPicturePair("d3_p2", "bay", IllustrationKey.BAY),
                  MatchPicturePair("d3_p3", "đi bộ", IllustrationKey.DI_BO),
                  MatchPicturePair("d3_p4", "đi xe", IllustrationKey.DI_XE),
                ),
            ),
            ExamSection.MatchText(
              id = "d3_s3",
              title = "3. Nối ô chữ thành câu hoàn chỉnh",
              instruction = "Nối chủ ngữ bên trái với hoạt động bên phải.",
              pairs =
                listOf(
                  MatchTextPair("d3_m1", "Chúng em", "chơi bập bênh"),
                  MatchTextPair("d3_m2", "Bà nhóm", "bếp lửa"),
                  MatchTextPair("d3_m3", "Mẹ may", "áo choàng"),
                ),
            ),
          ),
      ),

      // ĐỀ 4
      ExamPaper(
        id = 4,
        title = "Đề 4",
        subtitle = "Vần ip, iêp, êp & thế giới động vật",
        focusRhymes = listOf("ip", "iêp", "êp"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d4_s1",
              title = "1. Điền vần ip, iêp, êp vào chỗ trống",
              instruction = "Chọn vần ip, iêp hoặc êp thích hợp cho mỗi từ.",
              items =
                listOf(
                  FillBlankItem("d4_fb1", "bắt nh", "", "ịp", "bắt nhịp", listOf("ịp", "iệp", "ệp", "íp")),
                  FillBlankItem("d4_fb2", "tấm l", "", "iếp", "tấm liếp", listOf("iếp", "íp", "ếp", "iệp")),
                  FillBlankItem("d4_fb3", "cây đ", "", "iệp", "cây điệp", listOf("iệp", "ịp", "ệp", "ếp")),
                  FillBlankItem("d4_fb4", "t", " sức", "iếp", "tiếp sức", listOf("iếp", "ếp", "íp", "ịp")),
                  FillBlankItem("d4_fb5", "b", " lửa", "ếp", "bếp lửa", listOf("ếp", "iếp", "íp", "iệp")),
                  FillBlankItem("d4_fb6", "x", " hàng", "ếp", "xếp hàng", listOf("ếp", "iếp", "íp", "ịp")),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d4_s2",
              title = "2. Nối tên động vật với hình vẽ",
              instruction = "Chạm tên con vật rồi chạm vào hình tương ứng.",
              pairs =
                listOf(
                  MatchPicturePair("d4_p1", "hổ", IllustrationKey.HO),
                  MatchPicturePair("d4_p2", "báo", IllustrationKey.BAO),
                  MatchPicturePair("d4_p3", "gấu", IllustrationKey.GAU),
                  MatchPicturePair("d4_p4", "hươu", IllustrationKey.HUOU),
                  MatchPicturePair("d4_p5", "nai", IllustrationKey.NAI),
                  MatchPicturePair("d4_p6", "voi", IllustrationKey.VOI),
                ),
            ),
            ExamSection.MatchText(
              id = "d4_s3a",
              title = "3a. Nối câu sinh hoạt",
              instruction = "Ghép hai cột thành câu có nghĩa.",
              pairs =
                listOf(
                  MatchTextPair("d4_ma1", "Tàu đánh cá", "đang cập bến."),
                  MatchTextPair("d4_ma2", "Bạn Hoàng", "bắt nhịp cho cả lớp hát."),
                  MatchTextPair("d4_ma3", "Các bạn", "chơi bóng chuyền."),
                ),
            ),
            ExamSection.MatchText(
              id = "d4_s3b",
              title = "3b. Nối câu miêu tả",
              instruction = "Ghép ô chữ bên trái với ô chữ bên phải.",
              pairs =
                listOf(
                  MatchTextPair("d4_mb1", "Mèo mướp", "nằm cuộn tròn ở bếp"),
                  MatchTextPair("d4_mb2", "Bé luôn", "ngăn nắp."),
                  MatchTextPair("d4_mb3", "Cá mập", "có hàm răng rất sắc."),
                ),
            ),
          ),
      ),

      // ĐỀ 5
      ExamPaper(
        id = 5,
        title = "Đề 5",
        subtitle = "Vần iêu, an, ông, ăn & định vị không gian",
        focusRhymes = listOf("iêu", "an", "ông", "ăn"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d5_s1",
              title = "1. Điền vần thích hợp vào ô trống",
              instruction = "Quan sát tranh và điền vần đúng.",
              items =
                listOf(
                  FillBlankItem(
                    id = "d5_fb1",
                    prefix = "cái d",
                    suffix = "",
                    correctAnswer = "iều",
                    fullWord = "cái diều",
                    choices = listOf("iều", "iêu", "êu", "èo"),
                    illustration = IllustrationKey.CAI_DIEU,
                  ),
                  FillBlankItem(
                    id = "d5_fb2",
                    prefix = "cây đ",
                    suffix = "",
                    correctAnswer = "àn",
                    fullWord = "cây đàn",
                    choices = listOf("àn", "àng", "ăn", "ần"),
                    illustration = IllustrationKey.CAY_DAN,
                  ),
                  FillBlankItem(
                    id = "d5_fb3",
                    prefix = "đ",
                    suffix = " hồ",
                    correctAnswer = "ồng",
                    fullWord = "đồng hồ",
                    choices = listOf("ồng", "ong", "ùng", "âng"),
                    illustration = IllustrationKey.DONG_HO,
                  ),
                  FillBlankItem(
                    id = "d5_fb4",
                    prefix = "ngựa v",
                    suffix = "",
                    correctAnswer = "ằn",
                    fullWord = "ngựa vằn",
                    choices = listOf("ằn", "ần", "àn", "ằng"),
                    illustration = IllustrationKey.NGUA_VAN,
                  ),
                ),
            ),
            ExamSection.MatchText(
              id = "d5_s2",
              title = "2. Nối ô chữ bên trái với bên phải",
              instruction = "Ghép từ ngữ với cụm từ miêu tả phù hợp.",
              pairs =
                listOf(
                  MatchTextPair("d5_m1", "Khăn quàng", "đỏ thắm."),
                  MatchTextPair("d5_m2", "Đàn én", "bay liệng trên bầu trời."),
                  MatchTextPair("d5_m3", "Mây trắng", "trôi bồng bềnh."),
                  MatchTextPair("d5_m4", "Cây hồng xiêm", "trĩu quả."),
                  MatchTextPair("d5_m5", "Ruộng lúa", "chín vàng."),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d5_s3",
              title = "3. Nối vị trí với hình phù hợp",
              instruction = "Quan sát vị trí các đồ vật trong khung (trên/dưới, trái/phải).",
              pairs =
                listOf(
                  MatchPicturePair("d5_p1", "Trên, trái (quả bóng)", IllustrationKey.POS_TOP_LEFT),
                  MatchPicturePair("d5_p2", "Trên, phải (mèo trên bàn)", IllustrationKey.POS_TOP_RIGHT),
                  MatchPicturePair("d5_p3", "Dưới, trái (cái ghế)", IllustrationKey.POS_BOTTOM_LEFT),
                  MatchPicturePair("d5_p4", "Dưới, phải (chú chó)", IllustrationKey.POS_BOTTOM_RIGHT),
                ),
            ),
          ),
      ),

      // ĐỀ 6 (Ôn tập củng cố nhóm Đề 1 + mở rộng từ ngữ)
      ExamPaper(
        id = 6,
        title = "Đề 6",
        subtitle = "Củng cố vần ăn, uông, em & luyện ghép câu",
        focusRhymes = listOf("ăn", "uông", "em", "ong"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d6_s1",
              title = "1. Điền vần thích hợp vào ô trống",
              instruction = "Nhìn hình và hoàn thành tiếng còn thiếu.",
              items =
                listOf(
                  FillBlankItem(
                    id = "d6_fb1",
                    prefix = "con tr",
                    suffix = "",
                    correctAnswer = "ăn",
                    fullWord = "con trăn",
                    choices = listOf("ăn", "ân", "ang", "am"),
                    illustration = IllustrationKey.CON_TRAN,
                  ),
                  FillBlankItem(
                    id = "d6_fb2",
                    prefix = "quả ch",
                    suffix = "",
                    correctAnswer = "uông",
                    fullWord = "quả chuông",
                    choices = listOf("uông", "ương", "ôn", "ông"),
                    illustration = IllustrationKey.QUA_CHUONG,
                  ),
                  FillBlankItem(
                    id = "d6_fb3",
                    prefix = "con t",
                    suffix = "",
                    correctAnswer = "em",
                    fullWord = "con tem",
                    choices = listOf("em", "êm", "im", "om"),
                    illustration = IllustrationKey.CON_TEM,
                  ),
                ),
            ),
            ExamSection.MatchText(
              id = "d6_s2",
              title = "2. Nối ô chữ thích hợp",
              instruction = "Chọn vế trái và vế phải tương ứng.",
              pairs =
                listOf(
                  MatchTextPair("d6_m1", "Hai chú dê", "đi qua cầu."),
                  MatchTextPair("d6_m2", "Bầu trời", "đầy sao."),
                  MatchTextPair("d6_m3", "Mẹ", "đi thăm bà."),
                  MatchTextPair("d6_m4", "Vườn cam", "chín đỏ ối."),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d6_s3",
              title = "3. Nối chữ với hình",
              instruction = "Ghép tên các loài vật với hình ảnh đúng.",
              pairs =
                listOf(
                  MatchPicturePair("d6_p1", "ong", IllustrationKey.ONG),
                  MatchPicturePair("d6_p2", "bướm", IllustrationKey.BUOM),
                  MatchPicturePair("d6_p3", "chim", IllustrationKey.CHIM),
                  MatchPicturePair("d6_p4", "cá cảnh", IllustrationKey.CA_CANH),
                ),
            ),
          ),
      ),

      // ĐỀ 7
      ExamPaper(
        id = 7,
        title = "Đề 7",
        subtitle = "Điền tiếng, từ ghép & hiện tượng thời tiết",
        focusRhymes = listOf("uyên", "ân", "uôt", "oay"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d7_s1",
              title = "1. Điền tiếng thích hợp dưới hình",
              instruction = "Quan sát tranh và chọn tiếng đúng để hoàn thành từ.",
              items =
                listOf(
                  FillBlankItem(
                    id = "d7_fb1",
                    prefix = "đèn ",
                    suffix = "",
                    correctAnswer = "điện",
                    fullWord = "đèn điện",
                    choices = listOf("điện", "diện", "tiện", "luyện"),
                    illustration = IllustrationKey.DEN_DIEN,
                  ),
                  FillBlankItem(
                    id = "d7_fb2",
                    prefix = "chuồn ",
                    suffix = "",
                    correctAnswer = "chuồn",
                    fullWord = "chuồn chuồn",
                    choices = listOf("chuồn", "chuyền", "truyền", "cuộn"),
                    illustration = IllustrationKey.CHUON_CHUON,
                  ),
                  FillBlankItem(
                    id = "d7_fb3",
                    prefix = "con ",
                    suffix = "",
                    correctAnswer = "tôm",
                    fullWord = "con tôm",
                    choices = listOf("tôm", "cua", "cá", "ốc"),
                    illustration = IllustrationKey.CON_TOM,
                  ),
                ),
            ),
            ExamSection.FillBlank(
              id = "d7_s2",
              title = "2. Điền vần thích hợp vào chỗ trống",
              instruction = "Hoàn thành các từ ngữ quen thuộc sau.",
              items =
                listOf(
                  FillBlankItem("d7_v1", "bóng ch", "", "uyền", "bóng chuyền", listOf("uyền", "uồn", "iền", "iên")),
                  FillBlankItem("d7_v2", "kéo đ", "", "àn", "kéo đàn", listOf("àn", "àng", "ăn", "ần")),
                  FillBlankItem("d7_v3", "mùa x", "", "uân", "mùa xuân", listOf("uân", "uôn", "uyên", "oan")),
                  FillBlankItem("d7_v4", "t", " nước", "át", "tát nước", listOf("át", "ác", "oát", "ót")),
                  FillBlankItem("d7_v5", "d", " binh", "uyệt", "duyệt binh", listOf("uyệt", "iệt", "uột", "uất")),
                  FillBlankItem("d7_v6", "gió x", "", "oáy", "gió xoáy", listOf("oáy", "oái", "áy", "uấy")),
                  FillBlankItem("d7_v7", "giàn m", "", "ướp", "giàn mướp", listOf("ướp", "ươp", "iếp", "ốp")),
                  FillBlankItem("d7_v8", "điện th", "", "oại", "điện thoại", listOf("oại", "ại", "oạt", "uội")),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d7_s3",
              title = "3. Nối chữ với hình thời tiết",
              instruction = "Ghép từ chỉ thời tiết với bức tranh phù hợp.",
              pairs =
                listOf(
                  MatchPicturePair("d7_p1", "gió", IllustrationKey.GIO),
                  MatchPicturePair("d7_p2", "mây", IllustrationKey.MAY),
                  MatchPicturePair("d7_p3", "mưa", IllustrationKey.MUA),
                  MatchPicturePair("d7_p4", "bão", IllustrationKey.BAO_TO),
                  MatchPicturePair("d7_p5", "lũ", IllustrationKey.LU_LUT),
                ),
            ),
            ExamSection.MatchText(
              id = "d7_s4",
              title = "4. Nối ô chữ bên trái với bên phải",
              instruction = "Ghép hai vế để tạo câu văn hay.",
              pairs =
                listOf(
                  MatchTextPair("d7_m1", "Giờ kể chuyện", "cô kể rất hay"),
                  MatchTextPair("d7_m2", "Giấy pơ-luya", "rất mỏng"),
                  MatchTextPair("d7_m3", "Em thích", "uống nước khoáng"),
                  MatchTextPair("d7_m4", "Tết đến", "thật đông vui"),
                  MatchTextPair("d7_m5", "Ruộng lúa", "chín vàng ươm"),
                ),
            ),
          ),
      ),

      // ĐỀ 8
      ExamPaper(
        id = 8,
        title = "Đề 8",
        subtitle = "Phân biệt vần ao/au, an/ang & thiên nhiên",
        focusRhymes = listOf("ao", "au", "an", "ang"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d8_s1",
              title = "1. Điền vần thích hợp dưới hình",
              instruction = "Quan sát tranh và điền vần đúng.",
              items =
                listOf(
                  FillBlankItem(
                    id = "d8_fb1",
                    prefix = "lá s",
                    suffix = "",
                    correctAnswer = "en",
                    fullWord = "lá sen",
                    choices = listOf("en", "ên", "an", "em"),
                    illustration = IllustrationKey.LA_SEN,
                  ),
                  FillBlankItem(
                    id = "d8_fb2",
                    prefix = "bánh t",
                    suffix = "",
                    correctAnswer = "ét",
                    fullWord = "bánh tét",
                    choices = listOf("ét", "ết", "át", "ót"),
                    illustration = IllustrationKey.BANH_TET,
                  ),
                  FillBlankItem(
                    id = "d8_fb3",
                    prefix = "s",
                    suffix = " hươu",
                    correctAnswer = "ừng",
                    fullWord = "sừng hươu",
                    choices = listOf("ừng", "ưng", "ùng", "ầng"),
                    illustration = IllustrationKey.SUNG_HUOU,
                  ),
                ),
            ),
            ExamSection.MatchText(
              id = "d8_s2",
              title = "2. Nối ô chữ phù hợp",
              instruction = "Ghép cụm từ bên trái với tính từ phù hợp.",
              pairs =
                listOf(
                  MatchTextPair("d8_m1", "Cánh đồng", "thơm ngát."),
                  MatchTextPair("d8_m2", "Trăng rằm", "sáng tỏ."),
                ),
            ),
            ExamSection.FillBlank(
              id = "d8_s3",
              title = "3. Chọn vần ao/au hoặc an/ang",
              instruction = "Phân biệt cặp vần ao – au và an – ang.",
              items =
                listOf(
                  FillBlankItem("d8_v1", "ngôi s", "", "ao", "ngôi sao", listOf("ao", "au")),
                  FillBlankItem("d8_v2", "vườn r", "", "au", "vườn rau", listOf("au", "ao")),
                  FillBlankItem("d8_v3", "xóm l", "", "àng", "xóm làng", listOf("àng", "àn")),
                  FillBlankItem("d8_v4", "b", " ghế", "àn", "bàn ghế", listOf("àn", "àng")),
                ),
            ),
          ),
      ),

      // ĐỀ 9
      ExamPaper(
        id = 9,
        title = "Đề 9",
        subtitle = "Điền vần, tập viết vở ô ly & nối câu thơ",
        focusRhymes = listOf("uôt", "ăt", "iêng"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d9_s1",
              title = "1. Điền vần thích hợp vào chỗ trống",
              instruction = "Nhìn hình và điền vần đúng.",
              items =
                listOf(
                  FillBlankItem(
                    id = "d9_fb1",
                    prefix = "ch",
                    suffix = " nhắt",
                    correctAnswer = "uột",
                    fullWord = "chuột nhắt",
                    choices = listOf("uột", "uộc", "ôt", "ươt"),
                    illustration = IllustrationKey.CHUOT_NHAT,
                  ),
                  FillBlankItem(
                    id = "d9_fb2",
                    prefix = "rửa m",
                    suffix = "",
                    correctAnswer = "ặt",
                    fullWord = "rửa mặt",
                    choices = listOf("ặt", "ặc", "ật", "ạt"),
                    illustration = IllustrationKey.RUA_MAT,
                  ),
                  FillBlankItem(
                    id = "d9_fb3",
                    prefix = "tr",
                    suffix = " chiêng",
                    correctAnswer = "ống",
                    fullWord = "trống chiêng",
                    choices = listOf("ống", "ông", "úng", "óng"),
                    illustration = IllustrationKey.TRONG_CHIENG,
                  ),
                ),
            ),
            ExamSection.Writing(
              id = "d9_s2",
              title = "2 & 3. Tập viết từ ngữ và câu thơ",
              instruction = "Luyện viết đúng nét, đều chữ trên dòng kẻ ô ly.",
              content =
                WritingContent(
                  rhymes = listOf("uôt", "ăt", "iêng"),
                  words = listOf("giữ gìn", "màu sắc", "bát ngát", "kết bạn"),
                  lines =
                    listOf(
                      "Hỏi cây bao nhiêu tuổi",
                      "Cây không nhớ tháng năm",
                      "Cây chỉ giang tay lá",
                      "Che tròn một bóng râm.",
                    ),
                ),
            ),
            ExamSection.MatchText(
              id = "d9_s4",
              title = "4. Nối ô chữ phù hợp",
              instruction = "Ghép hai vế tạo thành cụm từ miêu tả đúng.",
              pairs =
                listOf(
                  MatchTextPair("d9_m1", "Bánh cốm", "thơm ngon."),
                  MatchTextPair("d9_m2", "Buổi sáng", "yên tĩnh."),
                  MatchTextPair("d9_m3", "Trăng rằm", "sáng tỏ."),
                  MatchTextPair("d9_m4", "Ao sâu", "nhiều cá."),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d9_s5",
              title = "5. Nối chữ với hình",
              instruction = "Ghép từ chỉ thứ tự với hình minh họa.",
              pairs =
                listOf(
                  MatchPicturePair("d9_p1", "ngón út", IllustrationKey.NGON_UT),
                  MatchPicturePair("d9_p2", "em út", IllustrationKey.EM_UT),
                  MatchPicturePair("d9_p3", "sau rốt", IllustrationKey.SAU_ROT),
                ),
            ),
          ),
      ),

      // ĐỀ 10
      ExamPaper(
        id = 10,
        title = "Đề 10",
        subtitle = "Đồ dùng học tập & nhận biết âm thanh",
        focusRhymes = listOf("oc", "ach", "ich", "ut"),
        sections =
          listOf(
            ExamSection.FillBlank(
              id = "d10_s1",
              title = "1. Điền vần thích hợp vào ô trống",
              instruction = "Quan sát tranh và điền vần đúng.",
              items =
                listOf(
                  FillBlankItem(
                    id = "d10_fb1",
                    prefix = "con s",
                    suffix = "",
                    correctAnswer = "óc",
                    fullWord = "con sóc",
                    choices = listOf("óc", "ót", "ốc", "ác"),
                    illustration = IllustrationKey.CON_SOC,
                  ),
                  FillBlankItem(
                    id = "d10_fb2",
                    prefix = "cuốn s",
                    suffix = "",
                    correctAnswer = "ách",
                    fullWord = "cuốn sách",
                    choices = listOf("ách", "ất", "át", "ạch"),
                    illustration = IllustrationKey.CUON_SACH,
                  ),
                  FillBlankItem(
                    id = "d10_fb3",
                    prefix = "tờ l",
                    suffix = "",
                    correctAnswer = "ịch",
                    fullWord = "tờ lịch",
                    choices = listOf("ịch", "ịt", "ích", "iệc"),
                    illustration = IllustrationKey.TO_LICH,
                  ),
                  FillBlankItem(
                    id = "d10_fb4",
                    prefix = "b",
                    suffix = " chì",
                    correctAnswer = "út",
                    fullWord = "bút chì",
                    choices = listOf("út", "úc", "uốt", "ướt"),
                    illustration = IllustrationKey.BUT_CHI,
                  ),
                ),
            ),
            ExamSection.MatchText(
              id = "d10_s2",
              title = "2. Nối ô chữ bên trái với bên phải",
              instruction = "Ghép hai vế để hoàn thành câu.",
              pairs =
                listOf(
                  MatchTextPair("d10_m1", "Mặt hồ", "phẳng lặng."),
                  MatchTextPair("d10_m2", "Mùa hè", "nóng nực."),
                  MatchTextPair("d10_m3", "Cô giáo", "giảng bài."),
                  MatchTextPair("d10_m4", "Cây cối", "xanh tươi."),
                ),
            ),
            ExamSection.MatchPicture(
              id = "d10_s3",
              title = "3. Nối từ mô phỏng âm thanh với hình",
              instruction = "Ghép âm thanh với sự vật phát ra âm thanh đó.",
              pairs =
                listOf(
                  MatchPicturePair("d10_p1", "ù ù (cối xay)", IllustrationKey.SOUND_U_U),
                  MatchPicturePair("d10_p2", "vo vo (đàn ong)", IllustrationKey.SOUND_VO_VO),
                  MatchPicturePair("d10_p3", "vù vù (gió thổi)", IllustrationKey.SOUND_VU_VU),
                  MatchPicturePair("d10_p4", "ro ro (quay tơ)", IllustrationKey.SOUND_RO_RO),
                  MatchPicturePair("d10_p5", "tu tu (tàu hỏa)", IllustrationKey.SOUND_TU_TU),
                ),
            ),
          ),
      ),

      // ĐỀ 11
      ExamPaper(
        id = 11,
        title = "Đề 11",
        subtitle = "Kiểm tra Đọc & Viết tổng hợp (Vần om, âm, êt, iêt)",
        focusRhymes = listOf("om", "âm", "êt", "iêt", "iêm", "uôt"),
        sections =
          listOf(
            ExamSection.Reading(
              id = "d11_s1_read",
              title = "1. Kiểm tra đọc thành tiếng",
              instruction = "Bấm vào từng thẻ để nghe đọc mẫu, sau đó tự đọc to và đánh dấu đã đọc.",
              content =
                ReadingContent(
                  rhymes = listOf("om", "âm", "êt", "iêt"),
                  words = listOf("làng xóm", "quả cam", "dệt lụa", "siết tay"),
                  sentences =
                    listOf(
                      "Con suối ven rừng rì rầm chảy.",
                      "Đàn dê mải miết gặm cỏ bên sườn đồi.",
                    ),
                ),
            ),
            ExamSection.MatchText(
              id = "d11_s1d",
              title = "1d. Nối ô chữ cho thích hợp",
              instruction = "Đọc hiểu và ghép các cặp từ ngữ phù hợp.",
              pairs =
                listOf(
                  MatchTextPair("d11_m1", "làng xóm", "đông vui"),
                  MatchTextPair("d11_m2", "thời tiết", "khắc nghiệt"),
                  MatchTextPair("d11_m3", "cây trái", "sum sê"),
                  MatchTextPair("d11_m4", "hương đồng", "thơm mát"),
                ),
            ),
            ExamSection.FillBlank(
              id = "d11_s1e",
              title = "1e. Chọn vần thích hợp điền vào chỗ trống",
              instruction = "Phân biệt vần êt / iêt và om / am.",
              items =
                listOf(
                  FillBlankItem("d11_fb1", "d", " vải", "ệt", "dệt vải", listOf("ệt", "iệt")),
                  FillBlankItem("d11_fb2", "V", " Nam đất nước ta", "iệt", "Việt Nam", listOf("iệt", "ệt")),
                  FillBlankItem("d11_fb3", "quả tr", "", "ám", "quả trám", listOf("ám", "óm")),
                  FillBlankItem("d11_fb4", "nh", " lửa", "óm", "nhóm lửa", listOf("óm", "ám")),
                ),
            ),
            ExamSection.Writing(
              id = "d11_s2_write",
              title = "2. Kiểm tra viết trên vở ô ly",
              instruction = "Tập viết các vần, từ ngữ và khổ thơ vào bảng ô ly.",
              content =
                WritingContent(
                  rhymes = listOf("iêm", "uôt", "ăc", "oăc", "ung"),
                  words = listOf("bay lượn", "cái xắc", "bước ngoặc", "cánh buồm"),
                  lines =
                    listOf(
                      "Trong vòm lá mới chồi non",
                      "Chùm cam bà giữ vẫn còn đung đưa",
                      "Quả ngon dành tận cuối mùa",
                      "Chờ con, phần cháu bà chưa trảy vào.",
                    ),
                ),
            ),
          ),
      ),

      // ĐỀ 12
      ExamPaper(
        id = 12,
        title = "Đề 12",
        subtitle = "Kiểm tra Đọc & Viết (Vần ân, ơn, ăt, uôi)",
        focusRhymes = listOf("ân", "ơn", "ăt", "uôi", "ưc", "êch"),
        sections =
          listOf(
            ExamSection.Reading(
              id = "d12_s1_read",
              title = "1. Kiểm tra đọc thành tiếng",
              instruction = "Nghe đọc mẫu và luyện đọc to, rõ ràng từng vần, từ và câu.",
              content =
                ReadingContent(
                  rhymes = listOf("ân", "ơn", "ăt", "uôi"),
                  words = listOf("cái cân", "nhặt rau", "cây chuối", "bãi biển"),
                  sentences =
                    listOf(
                      "Đàn bò đang thung thăng gặm cỏ trên sườn đồi.",
                      "Những chú bê con đang ngơ ngác nhìn hoàng hôn buông xuống.",
                    ),
                ),
            ),
            ExamSection.MatchText(
              id = "d12_s1d",
              title = "1d. Nối ô chữ cho thích hợp",
              instruction = "Ghép hai vế tạo thành cụm từ có nghĩa.",
              pairs =
                listOf(
                  MatchTextPair("d12_m1", "rau cần", "mơn mởn"),
                  MatchTextPair("d12_m2", "bé Mai", "quét nhà"),
                  MatchTextPair("d12_m3", "chim vành khuyên", "hót vang"),
                  MatchTextPair("d12_m4", "mặt nước", "lặng yên"),
                ),
            ),
            ExamSection.FillBlank(
              id = "d12_s1e",
              title = "1e. Chọn vần thích hợp điền vào chỗ trống",
              instruction = "Phân biệt vần ân / âng và ăc / ăt.",
              items =
                listOf(
                  FillBlankItem("d12_fb1", "khoảnh s", "", "ân", "khoảnh sân", listOf("ân", "âng")),
                  FillBlankItem("d12_fb2", "b", " khuâng", "âng", "bâng khuâng", listOf("âng", "ân")),
                  FillBlankItem("d12_fb3", "th", " mắc", "ắc", "thắc mắc", listOf("ắc", "ắt")),
                  FillBlankItem("d12_fb4", "đôi m", "", "ắt", "đôi mắt", listOf("ắt", "ắc")),
                ),
            ),
            ExamSection.Writing(
              id = "d12_s2_write",
              title = "2. Kiểm tra viết trên vở ô ly",
              instruction = "Viết đúng nét các vần, từ ngữ và bài thơ ngắn.",
              content =
                WritingContent(
                  rhymes = listOf("ưc", "êch", "oan", "iên", "uât"),
                  words = listOf("sực nức", "cây xoan", "mái hiên"),
                  lines =
                    listOf(
                      "Em yêu nhà em",
                      "Hàng xoan trước ngõ",
                      "Hoa xao xuyến nở",
                      "Như mây từng chùm.",
                    ),
                ),
            ),
          ),
      ),

      // ĐỀ 13
      ExamPaper(
        id = 13,
        title = "Đề 13",
        subtitle = "Kiểm tra Đọc & Viết (Vần an, ia, ua, ưa)",
        focusRhymes = listOf("an", "ia", "ua", "ưa", "ai", "ao"),
        sections =
          listOf(
            ExamSection.Reading(
              id = "d13_s1_read",
              title = "1. Kiểm tra đọc thành tiếng",
              instruction = "Luyện đọc to, trôi chảy các vần, từ ngữ và câu văn.",
              content =
                ReadingContent(
                  rhymes = listOf("an", "ia", "ua", "ưa"),
                  words = listOf("cái bàn", "lá mía", "trỉa ngô", "ca múa", "cửa sổ"),
                  sentences =
                    listOf(
                      "Mặt trời vừa lên cao, bản làng đã thức giấc.",
                      "Mọi người lên nương trỉa ngô.",
                    ),
                ),
            ),
            ExamSection.MatchText(
              id = "d13_s1d",
              title = "1d. Nối ô chữ cho thích hợp",
              instruction = "Ghép ô chữ bên trái với ô chữ bên phải.",
              pairs =
                listOf(
                  MatchTextPair("d13_m1", "Nhà Bè", "nước chảy"),
                  MatchTextPair("d13_m2", "con vẹt", "đậu cành đa"),
                  MatchTextPair("d13_m3", "tàu thuyền", "ngược xuôi"),
                  MatchTextPair("d13_m4", "cây thốt nốt", "xanh rờn"),
                ),
            ),
            ExamSection.FillBlank(
              id = "d13_s1e",
              title = "1e. Chọn vần thích hợp điền vào chỗ trống",
              instruction = "Phân biệt vần ua / ưa và ia / ai.",
              items =
                listOf(
                  FillBlankItem("d13_fb1", "cơn m", "", "ưa", "cơn mưa", listOf("ưa", "ua")),
                  FillBlankItem("d13_fb2", "gặt l", "", "úa", "gặt lúa", listOf("úa", "ứa")),
                  FillBlankItem("d13_fb3", "m", " mai", "ỉa", "mỉa mai", listOf("ỉa", "ải")),
                  FillBlankItem("d13_fb4", "gà r", " cánh", "ỉa", "gà rỉa cánh", listOf("ỉa", "ải")),
                ),
            ),
            ExamSection.Writing(
              id = "d13_s2_write",
              title = "2. Kiểm tra viết trên vở ô ly",
              instruction = "Luyện viết vần, từ ngữ và câu văn trên bảng ô ly.",
              content =
                WritingContent(
                  rhymes = listOf("ia", "ai", "ao", "ôi", "iêu"),
                  words = listOf("ngôi sao", "bia đá", "đu quay", "cánh diều"),
                  lines =
                    listOf(
                      "Nắng chiều buông xuống",
                      "Cánh diều bay lên",
                      "Bay cao cao vút",
                      "Trên nền trời xanh.",
                    ),
                ),
            ),
          ),
      ),

      // ĐỀ 14
      ExamPaper(
        id = 14,
        title = "Đề 14",
        subtitle = "Kiểm tra Đọc & Viết (Vần uôi, ươi, uyên, uya)",
        focusRhymes = listOf("uôi", "ươi", "ang", "ât", "uyên", "uya"),
        sections =
          listOf(
            ExamSection.Reading(
              id = "d14_s1_read",
              title = "1. Kiểm tra đọc thành tiếng",
              instruction = "Luyện đọc vần, từ ngữ và đoạn văn ngắn.",
              content =
                ReadingContent(
                  rhymes = listOf("uôi", "ươi", "ang", "ât"),
                  words = listOf("rong ruổi", "sưởi nắng", "ngượng nghịu", "con vật"),
                  sentences =
                    listOf(
                      "Gió thổi mạnh. Cây thông, cây tùng vi vu khúc hát.",
                      "Những cánh diều bay vút đến tầng mây.",
                    ),
                ),
            ),
            ExamSection.MatchText(
              id = "d14_s1d",
              title = "1d. Nối ô chữ cho thích hợp",
              instruction = "Ghép hai vế để tạo thành cụm từ sinh động.",
              pairs =
                listOf(
                  MatchTextPair("d14_m1", "đàn cá", "tũng toẵng"),
                  MatchTextPair("d14_m2", "đoàn thuyền", "ngược xuôi"),
                  MatchTextPair("d14_m3", "cánh cò", "bay lượn"),
                  MatchTextPair("d14_m4", "mây trắng", "bồng bềnh"),
                ),
            ),
            ExamSection.FillBlank(
              id = "d14_s1e",
              title = "1e. Chọn vần thích hợp điền vào chỗ trống",
              instruction = "Phân biệt vần ui / uôi và ua / uya.",
              items =
                listOf(
                  FillBlankItem("d14_fb1", "cây ch", "", "uối", "cây chuối", listOf("uối", "úi")),
                  FillBlankItem("d14_fb2", "m", " thuyền", "ũi", "mũi thuyền", listOf("ũi", "uỗi")),
                  FillBlankItem("d14_fb3", "đêm kh", "", "uya", "đêm khuya", listOf("uya", "ua")),
                  FillBlankItem("d14_fb4", "tấm l", "", "ụa", "tấm lụa", listOf("ụa", "uya")),
                ),
            ),
            ExamSection.Writing(
              id = "d14_s2_write",
              title = "2. Kiểm tra viết trên vở ô ly",
              instruction = "Luyện viết các vần, từ ngữ và đoạn thơ Bê Vàng – Dê Trắng.",
              content =
                WritingContent(
                  rhymes = listOf("uyên", "uya", "ich", "êch", "ong"),
                  words = listOf("tờ lịch", "chênh lệch", "chạy nhảy", "chim quyên"),
                  lines =
                    listOf(
                      "Tự xa xưa thuở nào",
                      "Trong rừng xanh sâu thẳm",
                      "Đôi bạn sống bên nhau",
                      "Bê Vàng và Dê Trắng.",
                    ),
                ),
            ),
          ),
      ),
    ) + CurriculumExtraExams.exams15To25

  val rhymeFamilies: List<RhymeFamily> =
    listOf(
      RhymeFamily("at / oat / ot / oac", "Nhóm vần kết thúc bằng âm t, c", listOf("ca hát", "cái bát", "đoạt giải", "hoạt hình", "trái nhót", "áo khoác")),
      RhymeFamily("ip / iêp / êp", "Nhóm vần kết thúc bằng âm p", listOf("bắt nhịp", "tấm liếp", "cây điệp", "tiếp sức", "bếp lửa", "xếp hàng")),
      RhymeFamily("om / am", "Nhóm vần kết thúc bằng âm m", listOf("làng xóm", "nhóm lửa", "quả cam", "quả trám", "con tem")),
      RhymeFamily("ân / âng / an / ang", "Nhóm vần phân biệt n và ng", listOf("bạn thân", "khoảnh sân", "bâng khuâng", "cây đàn", "xóm làng", "bàn ghế")),
      RhymeFamily("ao / au / ăc / ăt", "Nhóm vần dễ nhầm", listOf("ngôi sao", "vườn rau", "thắc mắc", "đôi mắt", "nhặt rau", "rửa mặt")),
      RhymeFamily("êt / iêt / uôt / ươp", "Nhóm vần đôi kết thúc bằng t, p", listOf("dệt lụa", "siết tay", "Việt Nam", "chuột nhắt", "giàn mướp")),
      RhymeFamily("ia / ai / ua / ưa / uya", "Nhóm vần nguyên âm đôi", listOf("lá mía", "mỉa mai", "gặt lúa", "cơn mưa", "đêm khuya", "tấm lụa")),
      RhymeFamily("uôi / ươi / iêu / uyên", "Nhóm vần ba chữ cái", listOf("cây chuối", "bóng chuyền", "cánh diều", "chim quyên", "sưởi nắng")),
    )

  val allFillBlankItems: List<FillBlankItem> by lazy {
    exams.flatMap { exam ->
      exam.sections.filterIsInstance<ExamSection.FillBlank>().flatMap { it.items }
    }.distinctBy { it.fullWord }
  }

  val allPictureMatchSections: List<ExamSection.MatchPicture> by lazy {
    exams.flatMap { exam ->
      exam.sections.filterIsInstance<ExamSection.MatchPicture>()
    }
  }

  val allTextMatchSections: List<ExamSection.MatchText> by lazy {
    exams.flatMap { exam ->
      exam.sections.filterIsInstance<ExamSection.MatchText>()
    }
  }

  val allReadingSections: List<Pair<String, ReadingContent>> by lazy {
    exams.flatMap { exam ->
      exam.sections.filterIsInstance<ExamSection.Reading>().map { exam.title to it.content }
    }
  }

  val allWritingSections: List<Pair<String, WritingContent>> by lazy {
    exams.flatMap { exam ->
      exam.sections.filterIsInstance<ExamSection.Writing>().map { exam.title to it.content }
    }
  }

  fun getExamById(id: Int): ExamPaper? = exams.firstOrNull { it.id == id }
}
