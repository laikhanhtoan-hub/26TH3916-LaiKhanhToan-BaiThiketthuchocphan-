package com.example.kanjin5_4.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;


import com.example.kanjin5_4.model.Kanji;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "KanjiDictionary.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_KANJI = "tbl_kanji";
    private static final String COL_ID = "id";
    private static final String COL_CHARACTER = "character";
    private static final String COL_HAN_VIET = "han_viet";
    private static final String COL_ONYOMI = "onyomi";
    private static final String COL_KUNYOMI = "kunyomi";
    private static final String COL_MEANING = "meaning";
    private static final String COL_STROKE = "stroke_count";
    private static final String COL_LEVEL = "level";
    private static final String COL_EXAMPLE = "example";
    private static final String COL_FAVORITE = "is_favorite";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_KANJI + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_CHARACTER + " TEXT NOT NULL, " +
                COL_HAN_VIET + " TEXT NOT NULL, " +
                COL_ONYOMI + " TEXT, " +
                COL_KUNYOMI + " TEXT, " +
                COL_MEANING + " TEXT NOT NULL, " +
                COL_STROKE + " INTEGER, " +
                COL_LEVEL + " TEXT, " +
                COL_EXAMPLE + " TEXT, " +
                COL_FAVORITE + " INTEGER DEFAULT 0)";
        db.execSQL(createTable);

        // Nạp sẵn dữ liệu mẫu 25 chữ Kanji N5-N4
        seedInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_KANJI);
        onCreate(db);
    }

    // Hàm nạp dữ liệu mẫu ban đầu
    private void seedInitialData(SQLiteDatabase db) {
        List<Kanji> sampleList = new ArrayList<>();
        // Nhóm N5
        sampleList.add(new Kanji("日", "NHẬT", "ニチ, ジツ", "ひ, -び, -か", "Mặt trời, ngày", 4, "N5", "日本 (にほん): Nhật Bản", 1));
        sampleList.add(new Kanji("月", "NGUYỆT", "ゲツ, ガツ", "つき", "Mặt trăng, tháng", 4, "N5", "月曜日 (げつようび): Thứ Hai", 0));
        sampleList.add(new Kanji("火", "HỎA", "カ", "ひ", "Lửa", 4, "N5", "火曜日 (かようび): Thứ Ba", 0));
        sampleList.add(new Kanji("水", "THỦY", "スイ", "みず", "Nước", 4, "N5", "水曜日 (すいようび): Thứ Tư", 1));
        sampleList.add(new Kanji("木", "MỘC", "ボク, モク", "き, こ", "Cây, gỗ", 4, "N5", "木曜日 (もくようび): Thứ Năm", 0));
        sampleList.add(new Kanji("金", "KIM", "キン, コン", "かね", "Vàng, tiền", 8, "N5", "お金 (おかね): Tiền bạc", 0));
        sampleList.add(new Kanji("土", "THỔ", "ド, ト", "つち", "Đất", 3, "N5", "土曜日 (どようび): Thứ Bảy", 0));
        sampleList.add(new Kanji("人", "NHÂN", "ジン, ニン", "ひと", "Người", 2, "N5", "日本人 (にほんじん): Người Nhật", 1));
        sampleList.add(new Kanji("学", "HỌC", "ガク", "まな-ぶ", "Học tập", 8, "N5", "学生 (がくせい): Học sinh, sinh viên", 1));
        sampleList.add(new Kanji("生", "SINH", "セイ, ショウ", "い-きる, う-まれる", "Sống, sinh ra", 5, "N5", "先生 (せんせい): Giáo viên", 0));
        sampleList.add(new Kanji("先", "TIÊN", "セン", "さき", "Trước, phía trước", 6, "N5", "先週 (せんしゅう): Tuần trước", 0));
        sampleList.add(new Kanji("食", "THỰC", "ショク", "た-べる", "Ăn, thực phẩm", 9, "N5", "食べ物 (たべもの): Đồ ăn", 0));
        sampleList.add(new Kanji("飲", "ẨM", "イン", "の-む", "Uống", 12, "N5", "飲み物 (のみもの): Đồ uống", 0));
        sampleList.add(new Kanji("見", "KIẾN", "ケン", "み-る", "Nhìn, xem", 7, "N5", "見学 (けんがく): Tham quan học hỏi", 0));
        sampleList.add(new Kanji("行", "HÀNH", "コウ, ギョウ", "い-く, おこな-う", "Đi, tổ chức", 6, "N5", "銀行 (ぎんこう): Ngân hàng", 0));
        sampleList.add(new Kanji("一", "NHẤT", "イチ, イツ", "ひと-つ", "Số một", 1, "N5", "一つ (ひとつ): Một cái", 0));
        sampleList.add(new Kanji("二", "NHỊ", "ニ", "ふた-つ", "Số hai", 2, "N5", "二人 (ふたり): Hai người", 0));
        sampleList.add(new Kanji("三", "TAM", "サン", "みっ-つ", "Số ba", 3, "N5", "三月 (さんがつ): Tháng Ba", 0));
        sampleList.add(new Kanji("四", "TỨ", "シ", "よん, よっ-つ", "Số bốn", 5, "N5", "四季 (しき): Bốn mùa", 0));
        sampleList.add(new Kanji("五", "NGŨ", "ゴ", "いつ-つ", "Số năm", 4, "N5", "五日 (いつか): Ngày mùng 5", 0));
        sampleList.add(new Kanji("六", "LỤC", "ロク", "むっ-つ", "Số sáu", 4, "N5", "六月 (ろくがつ): Tháng Sáu", 0));
        sampleList.add(new Kanji("七", "THẤT", "シチ", "なな-つ", "Số bảy", 2, "N5", "七時 (しちじ): 7 giờ", 0));
        sampleList.add(new Kanji("八", "BÁT", "ハチ", "やっ-つ", "Số tám", 2, "N5", "八百屋 (やおや): Cửa hàng rau quả", 0));
        sampleList.add(new Kanji("九", "CỬU", "キュウ, ク", "ここの-つ", "Số chín", 2, "N5", "九月 (くがつ): Tháng Chín", 0));
        sampleList.add(new Kanji("十", "THẬP", "ジュウ", "とお", "Số mười", 2, "N5", "十分 (じゅっぷん): 10 phút", 0));
        sampleList.add(new Kanji("百", "BÁCH", "ヒャク", "-", "Một trăm", 6, "N5", "三百 (さんびゃく): 300", 0));
        sampleList.add(new Kanji("千", "THIÊN", "セン", "ち", "Một nghìn", 3, "N5", "千円 (せんえん): 1000 Yên", 0));
        sampleList.add(new Kanji("万", "VẠN", "マン, バン", "-", "Mười nghìn", 3, "N5", "一万円 (いちまんえん): 10.000 Yên", 0));
        sampleList.add(new Kanji("円", "VIÊN", "エン", "まる-い", "Đồng Yên, hình tròn", 4, "N5", "百円 (ひゃくえん): 100 Yên", 1));
        sampleList.add(new Kanji("年", "NIÊN", "ネン", "とし", "Năm", 6, "N5", "今年 (ことし): Năm nay", 0));
        sampleList.add(new Kanji("時", "THỜI", "ジ", "とき", "Thời gian, giờ", 10, "N5", "時間 (じかん): Thời gian", 1));
        sampleList.add(new Kanji("分", "PHÂN", "フン, ブン", "わ-かる", "Phút, hiểu, chia", 4, "N5", "自分 (じぶん): Bản thân", 0));
        sampleList.add(new Kanji("半", "BÁN", "ハン", "なか-ば", "Một nửa", 5, "N5", "半分 (はんぶん): Một nửa", 0));
        sampleList.add(new Kanji("大", "ĐẠI", "ダイ, タイ", "おお-きい", "To lớn", 3, "N5", "大学 (だいがく): Đại học", 1));
        sampleList.add(new Kanji("小", "TIỂU", "ショウ", "ちい-さい, こ", "Nhỏ bé", 3, "N5", "小学校 (しょうがっこう): Trường tiểu học", 0));
        sampleList.add(new Kanji("中", "TRUNG", "チュウ", "なか", "Bên trong, ở giữa", 4, "N5", "中国 (ちゅうごく): Trung Quốc", 0));
        sampleList.add(new Kanji("上", "THƯỢNG", "ジョウ", "うえ, あ-がる", "Bên trên, đi lên", 3, "N5", "上手 (じょうず): Giỏi, khéo", 0));
        sampleList.add(new Kanji("下", "HẠ", "カ, ゲ", "した, さ-がる", "Bên dưới, đi xuống", 3, "N5", "地下鉄 (ちかてつ): Tàu điện ngầm", 0));
        sampleList.add(new Kanji("山", "SƠN", "サン", "やま", "Ngọn núi", 3, "N5", "富士山 (ふじさん): Núi Phú Sĩ", 1));
        sampleList.add(new Kanji("川", "XUYÊN", "セン", "かわ", "Con sông", 3, "N5", "川口 (かわぐち): Cửa sông", 0));
        sampleList.add(new Kanji("雨", "VŨ", "ウ", "あめ", "Cơn mưa", 8, "N5", "大雨 (おおあめ): Mưa lớn", 0));
        sampleList.add(new Kanji("天", "THIÊN", "テン", "あめ, あま", "Bầu trời", 4, "N5", "天気 (てんき): Thời tiết", 0));
        sampleList.add(new Kanji("気", "KHÍ", "キ, ケ", "-", "Tinh thần, không khí", 6, "N5", "元気 (げんき): Khỏe mạnh", 1));
        sampleList.add(new Kanji("書", "THƯ", "ショ", "か-く", "Viết, sách", 10, "N5", "辞書 (じしょ): Từ điển", 0));
        sampleList.add(new Kanji("語", "NGỮ", "ゴ", "かた-る", "Ngôn ngữ, kể", 14, "N5", "日本語 (にほんご): Tiếng Nhật", 1));

        // Nhóm N4
        sampleList.add(new Kanji("電", "ĐIỆN", "デン", "-", "Điện, tia chớp", 13, "N4", "電車 (でんしゃ): Tàu điện", 1));
        sampleList.add(new Kanji("車", "XA", "シャ", "くるま", "Xe cộ, ô tô", 7, "N4", "自動車 (じどうしゃ): Xe ô tô", 0));
        sampleList.add(new Kanji("駅", "DỊCH", "エキ", "-", "Nhà ga", 14, "N4", "駅前 (えきまえ): Trước nhà ga", 0));
        sampleList.add(new Kanji("会", "HỘI", "カイ, エ", "あ-う", "Gặp gỡ, hội họp", 6, "N4", "会社 (かいしゃ): Công ty", 0));
        sampleList.add(new Kanji("社", "XÃ", "シャ", "やしろ", "Xã hội, đền thờ", 7, "N4", "社会 (しゃかい): Xã hội", 0));
        sampleList.add(new Kanji("教", "GIÁO", "キョウ", "おし-える", "Dạy bảo, giáo dục", 11, "N4", "教室 (きょうしつ): Phòng học", 1));
        sampleList.add(new Kanji("室", "THẤT", "シツ", "むろ", "Căn phòng", 9, "N4", "会議室 (かいぎしつ): Phòng họp", 0));
        sampleList.add(new Kanji("病", "BỆNH", "ビョウ", "や-む, やまい", "Ốm đau, bệnh tật", 10, "N4", "病院 (びょういん): Bệnh viện", 0));
        sampleList.add(new Kanji("院", "VIỆN", "イン", "-", "Học viện, bệnh viện", 10, "N4", "大学院 (だいがくいん): Cao học", 0));
        sampleList.add(new Kanji("勉", "MIỄN", "ベン", "つと-める", "Cố gắng, chăm chỉ", 10, "N4", "勉強 (べんきょう): Học tập", 1));
        sampleList.add(new Kanji("思", "TƯ", "シ", "おも-う", "Suy nghĩ", 9, "N4", "思い出す (おもいだす): Nhớ lại", 0));
        sampleList.add(new Kanji("知", "TRI", "チ", "し-る", "Biết, tri thức", 8, "N4", "知り合い (しりあい): Người quen", 0));
        sampleList.add(new Kanji("考", "KHẢO", "コウ", "かんが-える", "Suy ngẫm, cân nhắc", 6, "N4", "考え方 (かんがえかた): Cách suy nghĩ", 0));
        sampleList.add(new Kanji("作", "TÁC", "サク, サ", "つく-る", "Làm, chế tạo", 7, "N4", "作文 (さくぶん): Bài tập làm văn", 0));
        sampleList.add(new Kanji("使", "SỬ", "シ", "つか-う", "Sử dụng", 8, "N4", "大使館 (たいしかん): Đại sứ quán", 0));
        sampleList.add(new Kanji("働", "ĐỘNG", "ドウ", "はたら-く", "Làm việc, lao động", 13, "N4", "労働 (ろうどう): Lao động", 1));
        sampleList.add(new Kanji("始", "THỈ", "シ", "はじ-める", "Bắt đầu", 8, "N4", "開始 (かいし): Khởi đầu", 0));
        sampleList.add(new Kanji("終", "CHUNG", "シュウ", "お-わる", "Kết thúc", 11, "N4", "終電 (しゅうでん): Chuyến tàu cuối", 0));
        sampleList.add(new Kanji("住", "TRÚ", "ジュウ", "す-む", "Cư trú, sinh sống", 7, "N4", "住所 (じゅうしょ): Địa chỉ", 0));
        sampleList.add(new Kanji("所", "SỞ", "ショ", "ところ", "Nơi chốn, địa điểm", 8, "N4", "台所 (だいどころ): Nhà bếp", 0));
        sampleList.add(new Kanji("旅", "LỮ", "リョ", "たび", "Du lịch, chuyến đi", 10, "N4", "旅行 (りょこう): Du lịch", 1));
        sampleList.add(new Kanji("映", "ÁNH", "エイ", "うつ-る", "Chiếu, phản chiếu", 9, "N4", "映画 (えいが): Phim điện ảnh", 1));
        sampleList.add(new Kanji("画", "HỌA", "ガ, カク", "-", "Bức tranh, kế hoạch", 8, "N4", "計画 (けいかく): Kế hoạch", 0));
        sampleList.add(new Kanji("音", "ÂM", "オン, イン", "おと, ね", "Âm thanh", 9, "N4", "音楽 (おんがく): Âm nhạc", 0));
        sampleList.add(new Kanji("楽", "NHẠC, LẠC", "ガク, ラク", "たの-しい", "Vui vẻ, âm nhạc", 13, "N4", "楽しい (たのしい): Vui vẻ", 1));
        sampleList.add(new Kanji("歌", "CA", "カ", "うた, うた-う", "Bài hát, ca hát", 14, "N4", "歌手 (かしゅ): Ca sĩ", 0));
        sampleList.add(new Kanji("薬", "DƯỢC", "ヤク", "くすり", "Thuốc men", 16, "N4", "薬局 (やっきょく): Hiệu thuốc", 0));
        sampleList.add(new Kanji("医", "Y", "イ", "-", "Y học, bác sĩ", 7, "N4", "医者 (いしゃ): Bác sĩ", 0));
        sampleList.add(new Kanji("者", "GIẢ", "シャ", "もの", "Người (chuyên môn)", 8, "N4", "学者 (がくしゃ): Học giả", 0));
        sampleList.add(new Kanji("仕", "SĨ", "シ", "つか-える", "Phục vụ, làm việc", 5, "N4", "仕事 (しごと): Công việc", 1));
        sampleList.add(new Kanji("事", "SỰ", "ジ", "こと", "Sự việc, công việc", 8, "N4", "食事 (しょくじ): Bữa ăn", 0));
        sampleList.add(new Kanji("発", "PHÁT", "ハツ, ホツ", "-", "Phát ra, khởi hành", 9, "N4", "出発 (しゅっぱつ): Xuất phát", 0));
        sampleList.add(new Kanji("着", "TRƯỚC", "チャク", "き-る, つ-く", "Mặc, đến nơi", 12, "N4", "到着 (とうちゃく): Đến nơi", 0));
        sampleList.add(new Kanji("急", "CẤP", "キュウ", "いそ-ぐ", "Vội vàng, khẩn cấp", 9, "N4", "急行 (きゅうこう): Tàu tốc hành", 0));
        sampleList.add(new Kanji("送", "TỐNG", "ソウ", "おく-る", "Gửi đi, tiễn", 9, "N4", "放送 (ほうそう): Phát sóng", 0));

        for (Kanji k : sampleList) {
            ContentValues values = new ContentValues();
            values.put(COL_CHARACTER, k.getCharacter());
            values.put(COL_HAN_VIET, k.getHanViet());
            values.put(COL_ONYOMI, k.getOnyomi());
            values.put(COL_KUNYOMI, k.getKunyomi());
            values.put(COL_MEANING, k.getMeaning());
            values.put(COL_STROKE, k.getStrokeCount());
            values.put(COL_LEVEL, k.getLevel());
            values.put(COL_EXAMPLE, k.getExample());
            values.put(COL_FAVORITE, k.getIsFavorite());
            db.insert(TABLE_KANJI, null, values);
        }
    }

    // 1. Thêm Kanji mới
    public long insertKanji(Kanji k) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_CHARACTER, k.getCharacter());
        values.put(COL_HAN_VIET, k.getHanViet().toUpperCase());
        values.put(COL_ONYOMI, k.getOnyomi());
        values.put(COL_KUNYOMI, k.getKunyomi());
        values.put(COL_MEANING, k.getMeaning());
        values.put(COL_STROKE, k.getStrokeCount());
        values.put(COL_LEVEL, k.getLevel());
        values.put(COL_EXAMPLE, k.getExample());
        values.put(COL_FAVORITE, k.getIsFavorite());
        long result = db.insert(TABLE_KANJI, null, values);
        db.close();
        return result;
    }

    // 2. Cập nhật Kanji
    public int updateKanji(Kanji k) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_CHARACTER, k.getCharacter());
        values.put(COL_HAN_VIET, k.getHanViet().toUpperCase());
        values.put(COL_ONYOMI, k.getOnyomi());
        values.put(COL_KUNYOMI, k.getKunyomi());
        values.put(COL_MEANING, k.getMeaning());
        values.put(COL_STROKE, k.getStrokeCount());
        values.put(COL_LEVEL, k.getLevel());
        values.put(COL_EXAMPLE, k.getExample());
        values.put(COL_FAVORITE, k.getIsFavorite());
        int rows = db.update(TABLE_KANJI, values, COL_ID + " = ?", new String[]{String.valueOf(k.getId())});
        db.close();
        return rows;
    }

    // 3. Cập nhật nhanh trạng thái Yêu thích (khi bấm ngôi sao ngoài danh sách)
    public void updateFavoriteStatus(int id, int isFavorite) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_FAVORITE, isFavorite);
        db.update(TABLE_KANJI, values, COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // 4. Xóa Kanji
    public void deleteKanji(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_KANJI, COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // 5. Lấy danh sách Kanji kết hợp Tìm kiếm & Lọc (ALL, N5, N4, FAVORITE)
    public List<Kanji> getFilteredKanji(String keyword, String filterType) {
        List<Kanji> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        StringBuilder query = new StringBuilder("SELECT * FROM " + TABLE_KANJI + " WHERE 1=1");
        List<String> args = new ArrayList<>();

        // Điều kiện lọc
        if ("N5".equals(filterType)) {
            query.append(" AND ").append(COL_LEVEL).append(" = ?");
            args.add("N5");
        } else if ("N4".equals(filterType)) {
            query.append(" AND ").append(COL_LEVEL).append(" = ?");
            args.add("N4");
        } else if ("FAVORITE".equals(filterType)) {
            query.append(" AND ").append(COL_FAVORITE).append(" = 1");
        }

        // Điều kiện tìm kiếm đa trường (Chữ Hán, Hán Việt, Nghĩa)
        if (keyword != null && !keyword.trim().isEmpty()) {
            String searchPattern = "%" + keyword.trim() + "%";
            query.append(" AND (")
                    .append(COL_CHARACTER).append(" LIKE ? OR ")
                    .append(COL_HAN_VIET).append(" LIKE ? OR ")
                    .append(COL_MEANING).append(" LIKE ?)");
            args.add(searchPattern);
            args.add(searchPattern);
            args.add(searchPattern);
        }

        query.append(" ORDER BY ").append(COL_ID).append(" ASC");

        Cursor cursor = db.rawQuery(query.toString(), args.toArray(new String[0]));
        if (cursor.moveToFirst()) {
            do {
                Kanji k = new Kanji(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_CHARACTER)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_HAN_VIET)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_ONYOMI)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_KUNYOMI)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_MEANING)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_STROKE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_LEVEL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_EXAMPLE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_FAVORITE))
                );
                list.add(k);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }
}