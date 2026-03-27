package com.example.myapplication.db

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.myapplication.db.PostContract.Columns

class DbHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "myfirstapp.db"
        private const val DATABASE_VERSION = 1

        // SQL для создания таблицы
        private  val SQL_CREATE_POSTS =
            "CREATE TABLE ${PostContract.TABLE_NAME} (" +
                    "${Columns._ID} INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "${Columns.AUTHOR} TEXT NOT NULL," +
                    "${Columns.AUTHOR_ID} INTEGER NOT NULL," +
                    "${Columns.CONTENT} TEXT NOT NULL," +
                    "${Columns.PUBLISHED} TEXT NOT NULL," +
                    "${Columns.LIKED_BY_ME} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.LIKES} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.SHARES} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.VIEWS} INTEGER NOT NULL DEFAULT 0," +
                    "${Columns.VIDEO} TEXT" +
                    ")"
    }

    override fun onCreate(db: SQLiteDatabase) {
        // Создаем таблицу при первом запуске
        db.execSQL(SQL_CREATE_POSTS)

        // Здесь можно добавить начальные данные
        insertInitialData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // При обновлении версии удаляем старую таблицу и создаем новую
        // В реальном проекте здесь должна быть миграция данных
        db.execSQL("DROP TABLE IF EXISTS ${PostContract.TABLE_NAME}")
        onCreate(db)
    }

    private fun insertInitialData(db: SQLiteDatabase) {
        // Вставляем начальные посты для демонстрации
        val contentValues = android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Университет автомобильной техники")
            put(Columns.AUTHOR_ID, 2)
            put(Columns.CONTENT, "Стучание двигателя — тревожный сигнал, который может указывать на разные проблемы. Возможные причины стучания двигателя: Низкий уровень масла — недостаток масла может ухудшить смазку деталей и привести к звуку. Износ или повреждение поршневых колец или других деталей двигателя. Проблемы с клапанами — неправильная регулировка или износ. Проблемы с топливной смесью — неправильное зажигание или плохое качество топлива. Наличие посторонних предметов внутри двигателя — например, попавшие в мотор части. Что делать: Проверьте уровень масла и при необходимости долейте. Обратите внимание на то, когда появляется стук — при запуске, движении или на холостом ходу. Если стук сильный, не откладывайте — лучше обратиться в сервис для диагностики. Своевременное вмешательство поможет избежать серьезных повреждений.")
            put(Columns.PUBLISHED, "21 мая в 18:36")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 999)
            put(Columns.SHARES, 25)
            put(Columns.VIEWS, 5700)
            putNull(Columns.VIDEO)
        }
        db.insert(PostContract.TABLE_NAME, null, contentValues)

        // Второй пост с видео
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Замена масла в двигателе. Университет автомобильной техники")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "Масло в двигателе автомобиля меняют по регламенту, установленному производителем. Для большинства автомобилей интервал замены — от 7,5 до 15 тысяч километров в зависимости от условий эксплуатации. Рекомендуется заменять масло не реже одного раза в год. \n" +
            "Сколько моторного масла нужно для замены — информация об этом содержится в руководстве на автомобиль. Как правило, чем больше объём двигателя, тем больше нужно жидкости. \n" +
                    "Инструменты\n" +
                    "Для замены масла могут потребоваться:\n" +
                    "Защитные перчатки (желательно со специальным непромокаемым покрытием).\n" +
                    "Пустая ёмкость объёмом на 5 литров (можно воспользоваться старой канистрой из-под масла).\n" +
                    "Ключ для откручивания сливной пробки (чаще всего диаметр — 16–18 мм).\n" +
                    "Воронка для удобства (можно обойтись обрезанной пластиковой бутылкой).\n" +
                    "Подходящее масло для замены.\n" +
                    "Новый фильтр.\n" +
                    "Фонарик (лучше использовать налобный, чтобы обе руки оставались свободными).")
            put(Columns.PUBLISHED, "22 мая в 10:15")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            put(Columns.VIDEO, "https://yandex.ru/video/preview/403118729583208223")
            db.insert(PostContract.TABLE_NAME, null, this)
        }

        //третий пост с видео
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Балансировка колёс. Университет автомобильной техники")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "Зачем важно правильно балансировать колёса?\n" +
                    "Небалансированные колёса ведут к ускоренному износу шин, повышенной вибрации и ухудшению управляемости автомобиля.\n" +
                    "Признаки, что пора провести балансировку:\n" +
                    "- Вибрация руля на определённых скоростях;\n" +
                    "- Неравномерный износ шин;\n" +
                    "- Увеличение расхода топлива.\n" +
                    "Профессиональная балансировка колёс — простая процедура, которая значительно улучшит комфорт и безопасность вашей езды.\n",)
            put(Columns.PUBLISHED, "23 мая в 09:42")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            put(Columns.VIDEO, "https://yandex.ru/video/preview/16182668797088773298")
            db.insert(PostContract.TABLE_NAME, null, this)
        }

        //четвертый пост с видео
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Установка магнитолы в авто. Университет автомобильной техники")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "Установка магнитолы (автомагнитолы) в автомобиль — процесс монтажа мультимедийного устройства в салон автомобиля. Существуют разные типы магнитол, например, 1DIN (180×50 мм) и 2DIN (180×100 мм).\n" +
                    "Требования\n" +
                    "Перед установкой магнитолы рекомендуется:\n" +
                    "Проверить совместимость магнитолы с автомобилем (по VIN-коду или модели). Если магнитола не подходит, может потребоваться переходная рамка. \n" +
                    "Проверить проводку и разъёмы. Чаще всего в современных автомобилях стоят разъёмы ISO, но бывают и другие варианты. Если новый головной девайс не подходит по разъёмам, понадобится переходник. \n" +
                    "Продумать, как будут проложены провода. Чтобы они не мешали движущимся элементам, замку зажигания и не подвергались механическим повреждениям. \n" +
                    "Отключить аккумулятор перед началом установки — короткое замыкание может вывести из строя предохранители и электронику. \n" +
                    "Важно: в России самостоятельная замена автомагнитолы без официального разрешения ГИБДД приравнивается к изменению конструкции автомобиля и требует регистрации. Многие модели интегрируются в систему управления автомобилем: влияют на питание, электросеть, климат-контроль, камеру заднего вида и даже подушки безопасности.",)
            put(Columns.PUBLISHED, "20 мая в 20:00")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            put(Columns.VIDEO, "https://yandex.ru/video/preview/15196423718614314921")
            db.insert(PostContract.TABLE_NAME, null, this)
        }

        //пятый пост с видео
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Замена карбюратора. Университет автомобильной техники")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "\n" +
            "Замена карбюратора в автомобиле — это процедура, при которой вместо неисправного карбюратора устанавливают новый. Карбюратор — механическое устройство в системе двигателя, которое смешивает топливо и воздух в строго определённой пропорции перед подачей в цилиндры для сгорания.\n" +
                    "Замена карбюратора требуется, когда ремонт не приносит результата или ремонт нерентабельный. Некоторые причины: \n" +
                    "Полное закоксовывание воздушных или топливных каналов.\n" +
                    "Искривление соединительных плоскостей, вызывающих подсос воздуха или течь топлива.\n" +
                    "Серьёзные механические повреждения карбюратора.\n" +
                    "Признаки, указывающие на необходимость замены:\n" +
                    "неравномерная работа двигателя;\n" +
                    "громкие и резкие хлопки в системе глушителя;\n" +
                    "резкий запах бензина.\n" +
                    "Не обязательно менять карбюратор на точно такой же — некоторые фирмы производят более экономичные, мощные и тихие аналоги.",)
            put(Columns.PUBLISHED, "23 мая в 09:42")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            put(Columns.VIDEO, "https://rutube.ru/video/32eaf2c4ceb60f8664bf7511065adc68")
            db.insert(PostContract.TABLE_NAME, null, this)
        }

        //шестой пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Техцентр «АвтоЛюкс»")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "\n" +
            "Обслуживание системы охлаждения предотвращает перегрев двигателя и поломки.\n" +
                    "Причины проверить или заменить охлаждающую жидкость:\n" +
                    "- Перегрев двигателя;\n" +
                    "- Течь из патрубков;\n" +
                    "- Засорение радиатора;\n" +
                    "- Потеря цвета и запах антифриза.\n" +
                    "Периодическая замена жидкости и проверка системы обеспечит стабильную работу вашего авто.\n",)
            put(Columns.PUBLISHED, "26 мая в 11:45")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            put(Columns.VIDEO, "https://yandex.ru/video/preview/5865818603162269746")
            db.insert(PostContract.TABLE_NAME, null, this)
        }

        //седьмой пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Автосервис «МастерПро»")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "\n" +
            "Замена тормозных колодок — важная процедура для вашей безопасности на дороге. " +
                    "Колодки изнашиваются и теряют эффективность, что увеличивает тормозной путь.\n" +
                    "Причины замены:\n" +
                    "- Скрип или визг при торможении;\n" +
                    "- Удлиненный ход педали;\n" +
                    "- Визуально тонкие колодки.\n" +
                    "Используйте только качественные комплектующие, чтобы обеспечить надежное торможение.\n",)
            put(Columns.PUBLISHED, "24 мая в 14:05")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            put(Columns.VIDEO, "https://yandex.ru/video/preview/12799067217578259841")
            db.insert(PostContract.TABLE_NAME, null, this)
        }

        //восьмой пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Алексей Ремонтник")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "\n" +
                    "Правильная замена масла — залог долгой жизни двигателя. " +
                    "Масло смазывает детали, снижает трение и охлаждает узлы.\n" +
                    "Когда менять:\n" +
                    "- Каждые 7-10 тысяч километров;\n" +
                    "- При загрязнении или потере цвета;\n" +
                    "- При длительном использовании (старое масло теряет свойства).\n" +
                    "Особенно важно соблюдать рекомендации производителя по типу масла.\n",)
            put(Columns.PUBLISHED, "25 мая в 09:30")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            put(Columns.VIDEO, "https://yandex.ru/video/preview/3591510800727816611")
            db.insert(PostContract.TABLE_NAME, null, this)
        }

        //девятый пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Автоэксперт Ирина")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "\n" +
            "Проверка и замена свечей зажигания — важный пункт технического обслуживания автомобиля.\n" +
                    "Почему это важно:\n" +
                    "- Свечи изношены — ухудшается запуск двигателя;\n" +
                    "- Возможны перебои в работе мотора;\n" +
                    "- Повышенный расход топлива и выбросы.\n" +
                    "Рекомендуется менять свечи каждые 30-50 тысяч километров или согласно инструкции производителя.\n",)
            put(Columns.PUBLISHED, "27 мая в 10:10")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            put(Columns.VIDEO, "https://yandex.ru/video/preview/5156226656272412621")
            db.insert(PostContract.TABLE_NAME, null, this)
        }

        //десятый пост
        android.content.ContentValues().apply {
            put(Columns.AUTHOR, "Механик Сергей")
            put(Columns.AUTHOR_ID, 3)
            put(Columns.CONTENT, "\n" +
                    "Ремонт и замена ремня ГРМ — ключ к надежной работе двигателя.\n" +
                    "Своевременная замена ремня газораспределительного механизма предотвращает серьёзные поломки и снижает риск капитального ремонта.\n" +
                    "Симптомы износа:\n" +
                    "- Посторонние шумы из мотора;\n" +
                    "- Трудности с запуском;\n" +
                    "- Появление вибраций.\n" +
                    "Рекомендованный срок замены — каждые 60-100 тысяч километров.\n",)
            put(Columns.PUBLISHED, "28 мая в 13:25")
            put(Columns.LIKED_BY_ME, 0)
            put(Columns.LIKES, 342)
            put(Columns.SHARES, 89)
            put(Columns.VIEWS, 2300)
            put(Columns.VIDEO, "https://yandex.ru/video/preview/9859770662315504688")
            db.insert(PostContract.TABLE_NAME, null, this)
        }
    }
}
